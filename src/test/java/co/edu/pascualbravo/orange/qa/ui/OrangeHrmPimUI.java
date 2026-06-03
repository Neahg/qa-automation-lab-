package co.edu.pascualbravo.orange.qa.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OrangeHrmPimUI {

    public static final Target PIM_MENU = Target.the("PIM Menu")
            .located(By.xpath("//span[text()='PIM']"));

    public static final Target ADD_EMPLOYEE_TAB = Target.the("Add Employee Tab")
            .located(By.xpath("//a[text()='Add Employee']"));

    public static final Target FIRST_NAME_INPUT = Target.the("First Name")
            .located(By.name("firstName"));

    public static final Target LAST_NAME_INPUT = Target.the("Last Name")
            .located(By.name("lastName"));

    public static final Target PHOTO_UPLOAD_INPUT = Target.the("Photo Upload")
            .located(By.cssSelector("input[type='file']"));

    public static final Target SAVE_BUTTON = Target.the("Save Button")
            .located(By.cssSelector("button[type='submit']"));

    public static final Target SUCCESS_TOAST = Target.the("Success Toast")
            .located(By.cssSelector(".oxd-toast-content--success"));
}