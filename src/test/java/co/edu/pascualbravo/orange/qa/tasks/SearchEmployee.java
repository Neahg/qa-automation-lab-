package co.edu.pascualbravo.orange.qa.tasks;

import co.edu.pascualbravo.orange.qa.ui.OrangeHrmDirectoryUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class SearchEmployee implements Task {
    private final String fullName;

    public SearchEmployee(String fullName) {
        this.fullName = fullName;
    }

    public static SearchEmployee byName(String fullName) {
        return Tasks.instrumented(SearchEmployee.class, fullName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try { Thread.sleep(3000); } catch (InterruptedException e) { e.printStackTrace(); }

        actor.attemptsTo(
                WaitUntil.the(OrangeHrmDirectoryUI.DIRECTORY_MENU, isClickable()).forNoMoreThan(15).seconds(),
                JavaScriptClick.on(OrangeHrmDirectoryUI.DIRECTORY_MENU),
                WaitUntil.the(OrangeHrmDirectoryUI.SEARCH_NAME_INPUT, isVisible()).forNoMoreThan(30).seconds()
        );

        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }

        actor.attemptsTo(
                Click.on(OrangeHrmDirectoryUI.SEARCH_NAME_INPUT));
        org.openqa.selenium.WebElement input = OrangeHrmDirectoryUI.SEARCH_NAME_INPUT.resolveFor(actor);
        for (char c : fullName.toCharArray()) {
            input.sendKeys(String.valueOf(c));
            try { Thread.sleep(150); } catch (InterruptedException e) { e.printStackTrace(); }
        }

        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }

        actor.attemptsTo(
                WaitUntil.the(OrangeHrmDirectoryUI.AUTOCOMPLETE_OPTION, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(OrangeHrmDirectoryUI.AUTOCOMPLETE_OPTION),
                Click.on(OrangeHrmDirectoryUI.SEARCH_BUTTON)
        );




        try { Thread.sleep(4000); } catch (InterruptedException e) { e.printStackTrace(); }

        actor.attemptsTo(
                WaitUntil.the(OrangeHrmDirectoryUI.AUTOCOMPLETE_OPTION, isVisible()).forNoMoreThan(20).seconds(),
                JavaScriptClick.on(OrangeHrmDirectoryUI.AUTOCOMPLETE_OPTION),
                Click.on(OrangeHrmDirectoryUI.SEARCH_BUTTON)
        );
    }
}