package co.edu.pascualbravo.orange.qa.questions;

import co.edu.pascualbravo.orange.qa.ui.OrangeHrmDirectoryUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class EmployeeRecord implements Question<Boolean> {
    private final String fullName;

    public EmployeeRecord(String fullName) {
        this.fullName = fullName;
    }

    public static EmployeeRecord isVisible(String fullName) {
        return new EmployeeRecord(fullName);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return OrangeHrmDirectoryUI.EMPLOYEE_CARD.resolveAllFor(actor).size() > 0;
    }
}