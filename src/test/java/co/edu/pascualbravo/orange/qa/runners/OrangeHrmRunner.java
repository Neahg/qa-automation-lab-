package co.edu.pascualbravo.orange.qa.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/gestion_empleados.feature",
        glue = "co.edu.pascualbravo.orange.qa.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class OrangeHrmRunner {
}