package co.edu.pascualbravo.orange.qa.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OrangeHrmDirectoryUI {

    public static final Target DIRECTORY_MENU = Target.the("Directory Menu")
            .located(By.xpath("//span[text()='Directory']"));

    public static final Target SEARCH_NAME_INPUT = Target.the("Campo de busqueda por nombre de empleado")
            .locatedBy("//label[contains(text(),'Employee Name')]/parent::div/following-sibling::div//input");

    public static final Target AUTOCOMPLETE_OPTION = Target.the("Autocomplete Option")
            .locatedBy("//div[contains(@class,'oxd-autocomplete-option')]");

    public static final Target SEARCH_BUTTON = Target.the("Search Button")
            .located(By.cssSelector("button[type='submit']"));

    public static final Target EMPLOYEE_CARD = Target.the("Employee Card")
            .locatedBy("//p[contains(text(),'{0}')]");
}