package com.nttdata.glue;

import com.nttdata.steps.CrearOrder;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class CrearOrderStepsDefs {

    @Steps
    CrearOrder crearOrder;

    @When("creo el order con id {int}, petId {int}, quantity {int}, shipDate {string}, status {string}, complete {string}")
    public void crearOrder(int id, int petId, int quantity, String shipDate, String status, String complete){
        boolean completeBool = Boolean.parseBoolean(complete);
        crearOrder.crearOrder(id, petId, quantity, shipDate, status, completeBool);
    }

    @Then("el codigo de respuesta de order es {int}")
    public void elCodigoDeRespuestaDeOrderEs(int statusCode) {
        crearOrder.validarCodigoRespuesta(statusCode);
    }

    @And("el id es {int}")
    public void elIdEs(int id) {
        crearOrder.validarId(id);
    }
}
