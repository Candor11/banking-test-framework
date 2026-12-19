package com.candor.banking.api;

import static io.restassured.RestAssured.given;

import java.math.BigDecimal;

import com.candor.banking.Config;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.config.JsonConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.path.json.config.JsonPathConfig.NumberReturnType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/** The bank's API calls in one place, like a page object for the API. */
public class BankApi {

    private RequestSpecification request() {
        return given()
                .config(RestAssuredConfig.config().jsonConfig(
                        JsonConfig.jsonConfig().numberReturnType(NumberReturnType.BIG_DECIMAL)))
                .baseUri(Config.get("api.url"))
                .accept(ContentType.JSON)
                .filter(new AllureRestAssured());
    }

    public Response login(String user, String password) {
        return request().get("/login/{user}/{password}", user, password);
    }

    public Response accountsOf(int customerId) {
        return request().get("/customers/{id}/accounts", customerId);
    }

    public Response account(int accountId) {
        return request().get("/accounts/{id}", accountId);
    }

    public Response openSavingsAccount(int customerId, int fromAccountId) {
        return request()
                .queryParam("customerId", customerId)
                .queryParam("newAccountType", 1)
                .queryParam("fromAccountId", fromAccountId)
                .post("/createAccount");
    }

    public Response transfer(int fromAccountId, int toAccountId, BigDecimal amount) {
        return request()
                .queryParam("fromAccountId", fromAccountId)
                .queryParam("toAccountId", toAccountId)
                .queryParam("amount", amount)
                .post("/transfer");
    }
}
