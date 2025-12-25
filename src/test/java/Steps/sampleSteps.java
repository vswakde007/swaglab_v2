package Steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class sampleSteps {
    @Given("user is on login page")
    public void user_is_on_login_page() {
        System.out.println("user is on login page");

    }
    @When("user enter username")
    public void user_enter_username() {
        System.out.println("user enter username");

    }
    @When("user enter password")
    public void user_enter_password() {
        System.out.println("user enter password");
    }
    @When("user click on login btn")
    public void user_click_on_login_btn() {
        System.out.println("user click on login btn");
    }
    @Then("Homepage should be visible")
    public void homepage_should_be_visible() {
        System.out.println("Homepage should be visible");

    }

    @When("user enters invalid username")
    public void user_enters_invalid_username() {
        System.out.println("user enters invalid username");

    }

    @When("user enters invalid password")
    public void user_enters_invalid_password() {
        System.out.println("user enters invalid password");
    }

    @When("user enter username as {string}")
    public void userEnterUsernameAs(String un) {
        System.out.println("user enter username as " + un);

    }

    @And("user enter password as {string}")
    public void userEnterPasswordAs(String psw) {
        System.out.println("user enter password as " + psw);

    }

    @Then("home should be visible with {string} logo text")
    public void homeShouldBeVisibleWithLogoText(String string) {
        System.out.println("home should be visible with " + string);
    }

    @And("user enter a pin {int}")
    public void userEnterAPin(int pin) {
        System.out.println("user enter a pin " + pin);

    }
}
