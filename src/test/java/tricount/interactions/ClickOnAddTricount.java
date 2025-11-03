package tricount.interactions;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.Wait;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import tricount.ui.HomeTricountPage;

public class ClickOnAddTricount implements Task {

    @Step("{0} click sobre la opcion añadir tricount")
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(HomeTricountPage.ADD_TRICOUNT_OPTION, WebElementStateMatchers.isPresent()).forNoMoreThan(10).seconds(),
                Click.on(HomeTricountPage.ADD_TRICOUNT_OPTION)
        );

    }

    public static ClickOnAddTricount fromTricountOptions() {
        return Tasks.instrumented(ClickOnAddTricount.class);
    }
}
