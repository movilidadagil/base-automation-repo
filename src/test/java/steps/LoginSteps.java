package steps;

import config.ConfigReader;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
    LoginPage loginPage;

    @Given("I am a user of {string}")
    public void iAmAUserOf(String url) {
        loginPage = new LoginPage();
        loginPage.navigateTo(url);
        loginPage.continueShopping();
    }

    @When("I log in using valid credentials Then I should be logged in")
    public void iLogInUsingValidCredentialsThenIShouldBeLoggedIn() {
        System.out.println(ConfigReader.props.getProperty("url"));
        System.out.println(ConfigReader.props.getProperty("baseUrl"));
        System.out.println(ConfigReader.props.getProperty("username"));
        String resolvedUserName = ConfigReader.getString("username",ConfigReader.props.getProperty("username"));
        System.out.println(resolvedUserName);
        System.out.println(ConfigReader.props.getProperty("password"));
    }


}
