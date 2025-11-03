package tricount.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import tricount.ui.AddTricountPage;

public class FillNewTricount implements Task {

    private String title;
    private String firstParticipant;
    private String secondParticipant;

    public FillNewTricount(String title, String firstParticipant, String secondParticipant){
        this.title = title;
        this.firstParticipant = firstParticipant;
        this.secondParticipant = secondParticipant;
    }

    @Override
    public <T extends Actor> void performAs(T t) {
        t.attemptsTo(
                WaitUntil.the(AddTricountPage.INPUT_TITLE, WebElementStateMatchers.isPresent()).forNoMoreThan(10).seconds(),
                Enter.theValue(title).into(AddTricountPage.INPUT_TITLE),
                Enter.theValue(firstParticipant).into(AddTricountPage.INPUT_MAIN_PARTICIPANT),
                Click.on(AddTricountPage.LINK_ADD_PARTICIPANT),
                Enter.theValue(secondParticipant).into(AddTricountPage.INPUT_ALTERNATIVE_PARTICIPANT),
                Click.on(AddTricountPage.LINK_ADD_PARTICIPANT),
                Click.on(AddTricountPage.BUTTON_CREATE_TRICOUNT)
                );
    }

    public static FillNewTricount with(String title,String firstParticipant, String secondParticipant){
        return Tasks.instrumented(FillNewTricount.class,title,firstParticipant,secondParticipant);
    }
}
