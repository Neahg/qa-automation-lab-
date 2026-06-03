package co.edu.pascualbravo.orange.qa.tasks;

import co.edu.pascualbravo.orange.qa.ui.OrangeHrmPimUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SendKeys;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;

public class AddEmployee implements Task {
    private final String firstName, lastName, photoPath;

    public AddEmployee(String firstName, String lastName, String photoPath) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.photoPath = photoPath;
    }

    public static AddEmployee withDetails(String firstName, String lastName, String photoPath) {
        return Tasks.instrumented(AddEmployee.class, firstName, lastName, photoPath);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        java.io.File file = new java.io.File(photoPath);
        var driver = BrowseTheWeb.as(actor).getDriver();
        boolean isRemote = driver.toString().contains("RemoteWebDriver");

        actor.attemptsTo(
                Click.on(OrangeHrmPimUI.PIM_MENU),
                Click.on(OrangeHrmPimUI.ADD_EMPLOYEE_TAB),
                Enter.theValue(firstName).into(OrangeHrmPimUI.FIRST_NAME_INPUT),
                Enter.theValue(lastName).into(OrangeHrmPimUI.LAST_NAME_INPUT)
        );

        if (!isRemote && file.exists()) {
            actor.attemptsTo(
                    SendKeys.of(file.getAbsolutePath()).into(OrangeHrmPimUI.PHOTO_UPLOAD_INPUT)
            );
        } else if (isRemote) {
            System.out.println("INFO: Ejecución remota detectada. Omitiendo subida de foto.");
        }

        actor.attemptsTo(
                Click.on(OrangeHrmPimUI.SAVE_BUTTON),
                WaitUntil.the(OrangeHrmPimUI.SUCCESS_TOAST, isVisible()).forNoMoreThan(10).seconds(),
                WaitUntil.the(OrangeHrmPimUI.SUCCESS_TOAST, isNotVisible()).forNoMoreThan(10).seconds()
        );
    }
}