package tricount.ui;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.MobileBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.cucumber.java.en_scouse.An;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.targets.Target;
import org.bouncycastle.asn1.x509.Targets;
import org.openqa.selenium.By;


public class HomeTricountPage extends PageObject {

    public static final Target TRICOUNT_TAB_OPTION = Target.the("").located(AppiumBy.xpath("//android.view.View[@content-desc=\"tricounts\"]"));

    public static final Target ADD_TRICOUNT_OPTION = Target.the("").located(AppiumBy.xpath("//android.widget.Button[@content-desc='Añadir un tricount']"));

    public static final Target BOTON_ANADIR_TRICOUNT = Target.the("botón añadir tricount")
            .located(AppiumBy.accessibilityId("Añadir un tricount"));

}
