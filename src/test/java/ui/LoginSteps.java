package ui;
import org.jbehave.core.annotations.Given;
import org.jbehave.core.annotations.When;
import org.jbehave.core.annotations.Then;
import org.junit.jupiter.api.BeforeEach;
import pages.WebSocketPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginSteps {


    @Given("I open a site")
    public void openSite() {
        open("https://ruslayni.github.io/uni/");
    }

    @When("I enter valid login and password")
public void enterCredentials(){
        $("#login-username").setValue("1");
        $("#login-password").setValue("1");
        $(".btn-ghost").click();
        $("#btn-login").click();
    }


    @Then("I am redirected to the Main Page")
    public void redirectMainPage(){
        $(byText("Monthly Balance")).shouldBe(visible);

    }
}
