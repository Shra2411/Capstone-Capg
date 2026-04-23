package api.base;

import io.restassured.RestAssured;

public class BaseAPI {

    public static void setup() {
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.requestSpecification = RestAssured
                .given()
                .header("x-api-key", "pub_b2d516cacba54c30364f39b25f23ea47b6ef91f5b14893d55f12020028f86939");
    }
}