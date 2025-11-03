package tricount.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.annotations.Step;
import tricount.ui.FloatingMenuPage;

public class StartNewTricount implements Task {

    @Step("{0} clickea sobre opcion iniciar nuevo tricount")
    @Override
    public <T extends Actor> void performAs(T t) {
        t.attemptsTo(
                WaitUntil.the(FloatingMenuPage.ADD_TRICOUNT_OPTION, WebElementStateMatchers.isPresent()).forNoMoreThan(10).seconds(),
                Click.on(FloatingMenuPage.ADD_TRICOUNT_OPTION
                )
        );
    }

    public static StartNewTricount fromAddOptions(){
        return Tasks.instrumented(StartNewTricount.class);
    }
}
