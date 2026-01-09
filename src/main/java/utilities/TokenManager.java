package utilities;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class TokenManager {
public static String fetchToken() {

    RestAssured.baseURI = "https://mcstaging.jaipurliving.com/index.php/rest/all/V1";
    Response response = given()
            .queryParam("username", "kumar")
            .queryParam("password", "Ayush@105")
            .post("/integration/admin/token");

    return response.asString().replace("\"", "");
}
}
