package co.edu.pascualbravo.orange.qa.ui;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
public class OrangeHrmLoginUI {
    public static final Target USERNAME_INPUT = Target.the("Username field").located(By.name("username"));
    public static final Target PASSWORD_INPUT = Target.the("Password field").located(By.name("password"));
    public static final Target LOGIN_BUTTON = Target.the("Login button").located(By.cssSelector("button[type='submit']"));
}
