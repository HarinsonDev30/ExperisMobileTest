package tricount.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.annotations.Step;
import tricount.ui.HomeTricountPage;

public class SelectTricountOption implements Task {
    @Step("{0} selecciona opcion tricount desde el menu tab")
    @Override
    public <T extends Actor> void performAs(T actor) {
            actor.attemptsTo(
                   Click.on(HomeTricountPage.TRICOUNT_TAB_OPTION)
                 //   WaitUntil.the(HomeTricountPage.ADD_TRICOUNT_OPTION, WebElementStateMatchers.isPresent()).forNoMoreThan(10).seconds()
            );
    }

    public static SelectTricountOption fromMenu(){
        return Tasks.instrumented(SelectTricountOption.class);
    }
}
