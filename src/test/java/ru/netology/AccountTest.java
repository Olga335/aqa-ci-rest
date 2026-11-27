package ru.netology;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AccountTest {

    @Test
    void testGetAccounts() {
        given()
                .baseUri("http://localhost:9999")
                .header("Content-Type", "application/json")
                .when()
                .get("/api/v1/accounts")
                .then()
                .statusCode(200)
                .body("$", hasSize(greaterThan(0))); // Проверяем, что массив не пустой
    }
}