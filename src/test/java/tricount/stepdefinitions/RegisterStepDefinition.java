package tricount.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;
import tricount.interactions.ClickOnAddTricount;
import tricount.interactions.SelectTricountOption;
import tricount.tasks.FillNewTricount;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegisterStepDefinition {

    @Managed(driver = "Appium")
    public WebDriver hisMobileDevice;

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }


    @Given("la aplicacion esta abierta a")
    public void laAplicacionEstaAbiertaA() {
        OnStage.theActor("Harinson");
    }

    @And("el usuario selecciona Tricounts desde el menu inferior a")
    public void elUsuarioSeleccionaTricountsDesdeElMenuInferiorA() {
        theActorInTheSpotlight().attemptsTo(
                SelectTricountOption.fromMenu()
        );
    }

    @And("el usuario pulsa Adicionar un Tricount a")
    public void elUsuarioPulsaAdicionarUnTricountA() {
        theActorInTheSpotlight().attemptsTo(
                ClickOnAddTricount.fromTricountOptions()
        );
    }

    @When("el usuario llena el formulario de registro con titulo {string}, y participante principal {string} y secundario {string} y pulsa el boton crear tricount a")
    public void elUsuarioLlenaElFormularioDeRegistroConTituloYParticipantePrincipalYSecundarioYPulsaElBotonCrearTricountA(String arg0, String arg1, String arg2) {
        theActorInTheSpotlight().attemptsTo(
                FillNewTricount.with(arg0, arg1, arg2)
        );
    }

    @Then("el sistema muestra el nuevo Tricount a")
    public void elSistemaMuestraElNuevoTricountA() {
    }

    @And("muestra el titulo correctamente a")
    public void muestraElTituloCorrectamenteA() {
    }
}
