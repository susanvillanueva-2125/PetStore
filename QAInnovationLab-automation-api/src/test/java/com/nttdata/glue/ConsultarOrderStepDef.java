package com.nttdata.glue;

import com.nttdata.steps.ConsultarOrder;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class ConsultarOrderStepDef {

    @Steps
    ConsultarOrder order;


    @Given("defino la URL {string}")
    public void defindoLaURL(String url) {
        order.setURL_BASE(url);

    }

    @When("consulto la order de ID {int}")
    public void consultoLaOrderDeID(int id) {
        order.consulta(id);
    }

    @And("valido el codigo de respuesta de la order sea {int}")
    public void validoElCodigoDeRespuestaDeLaOrderSea(int statusCodeEsperado) {
        order.validarStatusCode(statusCodeEsperado);
    }

    @And("valido el id de la order sea {int}")
    public void validoElIdDeLaOrderSea(int arg0) {
        order.validarIdOrder(arg0);
    }
}
