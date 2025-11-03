package tricount.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class AddTricountPage extends PageObject {

    public static final Target INPUT_TITLE = Target.the("").located(AppiumBy.xpath("//android.view.View[@content-desc=\"introduce el título del tricount\"]"));

    public static final Target INPUT_MAIN_PARTICIPANT = Target.the("").located(AppiumBy.androidUIAutomator("Tu Nombre"));

    public static final Target INPUT_ALTERNATIVE_PARTICIPANT = Target.the("").located(AppiumBy.androidUIAutomator("Nombre del Participante"));

    public static final Target LINK_ADD_PARTICIPANT = Target.the("").located(AppiumBy.id("com.tribab.tricount.android:id/TextPrimary"));
    public static final Target BUTTON_CREATE_TRICOUNT = Target.the("").located(AppiumBy.androidUIAutomator("Crear tricount"));



}
