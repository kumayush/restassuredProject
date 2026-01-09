package com.customerApi.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.customerApi.tests.BaseTests;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import pojo.Address;
import pojo.CompanyAttributes;
import pojo.CustomAttribute;
import pojo.Customer;
import pojo.ExtensionAttributes;
import utilities.CSVReaderutil;
import utilities.Customerdetails;
import utilities.IDResolver;


public class CustomerUpdateTest extends BaseTests {

    @Test
    public void updateAllCustomersFromCSV() throws Exception {
        List<Map<String, String>> allRows = CSVReaderutil.readCsv(
            "C:\\Users\\Ayush\\eclipse-workspace\\RestAssuredProject\\resources\\1.5-FORAMT.csv");

        for (Map<String, String> row : allRows) {
            // Validate CustId
            String custIdStr = row.get("CustId");
            if (custIdStr == null || custIdStr.trim().isEmpty()) {
                System.out.println("Skipping row with missing CustId: " + row);
                continue;
            }

            Customer customer = new Customer();
            //customer.setId(Integer.parseInt(custIdStr));
            Customerdetails details= IDResolver.getCustomerDetails(row.get("ContactId"),token);
            customer.setId(details.getContactId());
            customer.setEmail(row.get("CEmail"));
            customer.setFirstname(row.get("FName"));
            customer.setLastname(row.get("LName"));

            int groupId = Integer.parseInt(IDResolver.getGroupId(row.get("PriceGrp"), token));
            customer.setGroup_id(groupId);

            // Address mapping
            Map<String, String> typeToPrefix = Map.of(
                "Billing", "B",
                "Shipping", "S"
            );

            List<Address> addresses = new ArrayList<>();
            String[] types = {"Billing", "Shipping"};
            for (String type : types) {
                String prefix = typeToPrefix.get(type);

                Address addr = new Address();
                int regionId = Integer.parseInt(IDResolver.getRegionId(row.get(prefix + "State"), token));
                addr.setRegion_id(regionId);
                addr.setCountry_id("US");
                addr.setStreet(Arrays.asList(row.get(prefix + "Street"), row.get(prefix + "Street2")));
                addr.setCity(row.get(prefix + "City"));
                addr.setPostcode(row.get(prefix + "PostCode"));
                addr.setTelephone(row.get("Phone")); // Use the same phone for both or differentiate if needed
                addr.setFirstname(customer.getFirstname());
                addr.setLastname(customer.getLastname());
                addr.setDefault_billing(type.equals("Billing"));
                addr.setDefault_shipping(type.equals("Shipping"));
                addr.setCustom_attributes(List.of(new CustomAttribute("target_address_id", "null")));

                addresses.add(addr);
            }

            customer.setAddresses(addresses);

            // Extension attributes
            ExtensionAttributes ext = new ExtensionAttributes();
            ext.setCompany_attributes(new CompanyAttributes(details.getCompanyId()));
            ext.setNew_website_access(1);
            customer.setExtension_attributes(ext);

            // Custom attributes
            List<CustomAttribute> custAttrs = List.of(
                new CustomAttribute("target_customer_id", row.get("ContactId")),
                new CustomAttribute("net_terms_id", row.get("TargetNTId")),
                new CustomAttribute("shipping_payment_type", row.get("SPaymentType")),
                new CustomAttribute("target_salesperson_id", row.get("SPCode")),
                new CustomAttribute("parent_customer_id", row.get("CustId")),
                new CustomAttribute("customer_discount_group", row.get("DiscGrp"))
            );
            customer.setCustom_attributes(custAttrs);

            // Prepare request
            Map<String, Object> reqBody = Map.of("customer", customer);
            String json = new ObjectMapper().writeValueAsString(reqBody);

            RestAssured.baseURI = "https://mcstaging.jaipurliving.com/index.php/rest/all/V1";

            given().log().all()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(json)
                .when().put("/customers/" + customer.getId())
                .then().log().all().statusCode(200);
        }
    }
}



