package utilities;

import java.util.List;
import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class IDResolver {
	public static String getRegionId(String stateCode, String token) {
        RestAssured.baseURI = "https://mcstaging.jaipurliving.com/index.php/rest/all/V1";

        Response response = given().header("Authorization", "Bearer " + token)
                .get("/directory/countries/US");

        List<Map<String, Object>> regions = response.jsonPath().getList("available_regions");

        for (Map<String, Object> region : regions) {
            if (region.get("code").equals(stateCode)) {
                return region.get("id").toString();
            }
        }
        return null;
    }

    public static String getGroupId(String groupCode, String token) {
        Response response = given()
                .header("Authorization", "Bearer " + token)
                .queryParam("searchCriteria[filterGroups][0][filters][0][field]", "customer_group_code")
                .queryParam("searchCriteria[filterGroups][0][filters][0][value]", groupCode)
                .get("/customerGroups/search");

        return response.jsonPath().getString("items[0].id");
    }
    
    public static Customerdetails  getCustomerDetails(String contactid,String token) {
    	Response customerDetail=	given().header("Authorization", "Bearer "+token )
    		.queryParam("searchCriteria[filterGroups][0][filters][0][field]", "target_customer_id")
    		.queryParam("searchCriteria[filterGroups][0][filters][0][value]", contactid)
    		.log().all().when()
    		.get("/customers/search").then()
    		.log().all().statusCode(200).extract().response();
    		 
    	JsonPath Customerdata=customerDetail.jsonPath();
    	
    	int MagContactId=Customerdata.get("items[0].id");
    	int MagCompanyId=Customerdata.getInt("items[0].extension_attributes.company_attributes.company_id");
    	
    	System.out.println("Magento Contact Id is : "+MagContactId);
    	System.out.println("Magento company id  : "+MagCompanyId);
    	
    	return new Customerdetails(MagContactId, MagCompanyId);
    	}
}




	


