package com.nttdata.steps;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;

public class ConsultarOrder {

    private String URL_BASE;
    Response response;

    public String getURL_BASE() {
        return URL_BASE;
    }

    public void setURL_BASE(String URL_BASE) {
        this.URL_BASE = URL_BASE;
    }

    public void consulta(int id) {
        response = RestAssured
                .given()
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .baseUri(this.URL_BASE)
                .log().all()
                .when()
                .get("/order/" + id)
                .then()
                .log().all()
                .extract().response();

    }

    public void validarStatusCode(int statusCodeEsperado) {
        Assert.assertEquals("Status Code", statusCodeEsperado, response.statusCode());
    }

    public void validarIdOrder(int idOrder) {
        Assert.assertEquals("Comparacion de id", idOrder, response.jsonPath().getInt("id"));
    }
}
