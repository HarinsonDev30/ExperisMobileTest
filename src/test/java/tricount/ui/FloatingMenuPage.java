package tricount.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class FloatingMenuPage extends PageObject {

    public static final Target ADD_TRICOUNT_OPTION = Target.the("").located(AppiumBy.androidUIAutomator("Inicia un nuevo tricount"));

}
