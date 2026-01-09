package TestRun;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;
import java.util.Map;


public class AccessToken {
	String token;
	@Test (priority=1)
	public void bearenToken()
	{
		RestAssured.baseURI="https://mcstaging.jaipurliving.com/index.php/rest/all/V1";
		
	Response resp=given().queryParam("username", "kumar").queryParam("password","Ayush@107").log().all()
		.when().post("/integration/admin/token");
		
token=	resp.asString().replace("\"", "");
		
		
		System.out.println("the access token is : " +token);
		
		
	}
	
	//@Test (dependsOnMethods= {"bearenToken"})
	public void salepersonDetail() {
	Response salesresponse=	given().header("Authorization", "Bearer "+token ).log().all()
		.when().get("/salesperson/TROBERTS")
		.then().log().all().statusCode(200).extract().response();
	
	
	String salesrepId=salesresponse.jsonPath().getString("[0].id");
	System.out.println("salesRepId is : "+salesrepId);
	
		
	}
	
//@Test(dependsOnMethods= {"bearenToken"})
	public void priceGroupID() {
	Response priceGroupIDResp=	given().queryParam("searchCriteria[filterGroups][0][filters][0][field]", "customer_group_code")
		.queryParam("searchCriteria[filterGroups][0][filters][0][value]", "GOLD")
		.header("Authorization", "Bearer "+token ).log().all()
		.when().get("/customerGroups/search")
		.then().log().all().statusCode(200).extract().response();
	
	String id =priceGroupIDResp.jsonPath().getString("items[0].id");
	System.out.println("price group id is : "+id);
	}
	
	
	
	//@Test(dependsOnMethods= {"bearenToken"})
	public void BillingStatesId() {
	Response countryRegIds=	given()
		.header("Authorization", "Bearer "+token ).log().all()
		.when().get("/directory/countries/US")
		.then().log().all().statusCode(200).extract().response();
	
	List<Map<String,Object>> availableRegIDs=countryRegIds.jsonPath().getList("available_regions");
	String bStateCode = "AL";
	
	String bRegionid=null;
	
	for (Map<String,Object>availableRegID:availableRegIDs) {
		if (availableRegID.get("code").equals(bStateCode)) {
			bRegionid=(String) availableRegID.get("id");
			break;
		}
	}
	
	
	System.out.println("Billing Region ID for code " + bStateCode + " is: " + bRegionid);
	}
	
	//@Test(dependsOnMethods= {"bearenToken"})
	public void ShippingStatesId() {
	Response countryRegIds=	given()
		.header("Authorization", "Bearer "+token ).log().all()
		.when().get("/directory/countries/US")
		.then().log().all().statusCode(200).extract().response();
	
	List<Map<String,Object>> availableRegIDs=countryRegIds.jsonPath().getList("available_regions");
	String sStateCode = "CA";
	
	String sRegionid=null;
	
	for (Map<String,Object>availableRegID:availableRegIDs) {
		if (availableRegID.get("code").equals(sStateCode)) {
			sRegionid=(String) availableRegID.get("id");
			break;
		}
	}
	
	
	System.out.println("Shipping Region ID for code " + sStateCode + " is: " + sRegionid);
	}
	
	
	@Test(dependsOnMethods= {"bearenToken"})
	public void getCustomerDetails() {
	Response customerDetail=	given().header("Authorization", "Bearer "+token )
		.queryParam("searchCriteria[filterGroups][0][filters][0][field]", "target_customer_id")
		.queryParam("searchCriteria[filterGroups][0][filters][0][value]", "C30000045")
		.log().all().when()
		.get("/customers/search").then()
		.log().all().statusCode(200).extract().response();
		 
	JsonPath Customerdata=customerDetail.jsonPath();
	
	int MagContactId=Customerdata.get("items[0].id");
	//String navCustomerId=Customerdata.get("items[0].custom_attributes[6].value");
	int MagCompanyId=Customerdata.getInt("items[0].extension_attributes.company_attributes.company_id");
	
	System.out.println("Magento Contact Id is : "+MagContactId);
	System.out.println("Magento company id  : "+MagCompanyId);
	}
	
	//@Test
	public void contacupdate() {
		//Required request 
	}
	

}
