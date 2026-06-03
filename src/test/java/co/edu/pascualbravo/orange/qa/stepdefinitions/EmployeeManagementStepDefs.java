package co.edu.pascualbravo.orange.qa.stepdefinitions;

import co.edu.pascualbravo.orange.qa.questions.EmployeeRecord;
import co.edu.pascualbravo.orange.qa.tasks.AddEmployee;
import co.edu.pascualbravo.orange.qa.tasks.Login;
import co.edu.pascualbravo.orange.qa.tasks.SearchEmployee;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.hamcrest.Matchers;

public class EmployeeManagementStepDefs {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que el {string} ha iniciado sesion en OrangeHRM con {string} y {string}")
    public void userIsLogged(String actorName, String username, String password) {
        OnStage.theActorCalled(actorName).attemptsTo(
                Open.url("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"),
                Login.withCredentials(username, password)
        );
    }

    @When("agrega un nuevo empleado llamado {string} {string} subiendo su fotografia de perfil")
    public void addNewEmployee(String firstName, String lastName) {
        String photoPath = "src/test/resources/data/profile.png";
        String fullName = firstName + " " + lastName;
        OnStage.theActorInTheSpotlight().remember("NOMBRE_EMPLEADO", fullName);
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddEmployee.withDetails(firstName, lastName, photoPath)
        );
    }

    @And("busca al empleado {string} por nombre en el modulo de Directory")
    public void searchEmployeeInDirectory(String fullName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SearchEmployee.byName(fullName)
        );
    }

    @Then("debe confirmar que el registro del empleado es visible en los resultados del directorio")
    public void verifyEmployeeInResults() {
        String fullName = OnStage.theActorInTheSpotlight().recall("NOMBRE_EMPLEADO");
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(EmployeeRecord.isVisible(fullName), Matchers.is(true))
        );
    }
}