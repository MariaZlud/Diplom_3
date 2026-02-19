package base;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

import static base.ApiUrl.*;
import static io.restassured.RestAssured.given;

public class StepUser extends DataTestUser {

    @Step ("Creating a user")
    public Response createUser(String name, String email, String password) {
        Map<String, String> map = Map.of("name", name,
                "email", email,
                "password", password);
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .body(map)
                .when()
                .post(USER);
    }

    @Step("Deleting a user")
    public void deleteUser(String accessToken) {
        given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .header("Authorization", accessToken)
                .delete(DELETE_USER)
                .then()
                .statusCode(202);
    }
}
