package tricount.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.annotations.Step;
import tricount.interactions.ClickOnAddTricount;
import tricount.interactions.SelectTricountOption;
import tricount.interactions.StartNewTricount;

public class RegisterTricount implements Task {

    private String title;
    private String firstParticipant;
    private String secondParticipant;

    public RegisterTricount(String title, String firstParticipant, String secondParticipant){
        this.title = title;
        this.firstParticipant = firstParticipant;
        this.secondParticipant = secondParticipant;
    }

    @Step("{0} realiza proceso de registro de Tricount")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                SelectTricountOption.fromMenu(),
                ClickOnAddTricount.fromTricountOptions(),
                StartNewTricount.fromAddOptions(),
                FillNewTricount.with(title,firstParticipant,secondParticipant)
        );
    }

    public static RegisterTricount inForm(String title,String firstParticipant, String secondParticipant){
        return Tasks.instrumented(RegisterTricount.class,title,firstParticipant,secondParticipant);
    }
}
