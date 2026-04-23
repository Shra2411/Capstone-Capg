package api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.base.BaseAPI;
import api.payloads.UserPayload;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserAPITest {

    @BeforeClass
    public void setup() {
        BaseAPI.setup();
    }

    // ===================== GET =====================
    @Test(priority = 1)
    @Epic("API Module")
    @Feature("User API")
    @Story("Get Users")
    @Description("Verify GET Users API")
    @Severity(SeverityLevel.CRITICAL)
    public void getUsers() {

        Response response = RestAssured
                .given()
                .when()
                .get("/api/users?page=2");

        System.out.println("GET RESPONSE:\n" + response.prettyPrint());

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    // ===================== POST =====================
    @Test(priority = 2)
    @Story("Create User")
    @Description("Verify POST Create User API")
    @Severity(SeverityLevel.CRITICAL)
    public void createUser() {

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(UserPayload.createUser("Shradha", "QA"))
                .when()
                .post("/api/users");

        System.out.println("POST RESPONSE:\n" + response.prettyPrint());

        Assert.assertEquals(response.getStatusCode(), 201);
    }

    // ===================== PUT =====================
    @Test(priority = 3)
    @Story("Update User")
    @Description("Verify PUT Update User API")
    @Severity(SeverityLevel.NORMAL)
    public void updateUser() {

        String body = "{ \"name\": \"Shradha\", \"job\": \"Senior QA\" }";

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put("/api/users/2");

        System.out.println("PUT RESPONSE:\n" + response.prettyPrint());

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    // ===================== DELETE =====================
    @Test(priority = 4)
    @Story("Delete User")
    @Description("Verify DELETE User API")
    @Severity(SeverityLevel.MINOR)
    public void deleteUser() {

        Response response = RestAssured
                .given()
                .when()
                .delete("/api/users/2");

        System.out.println("DELETE STATUS: " + response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 204);
    }
}