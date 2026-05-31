package stepdefinitions;

import io.cucumber.java.en.*;
import io.cucumber.java.en_scouse.An;
import pages.LoginPage;
import utility.DriverFactory;

public class LoginTest {

    LoginPage login= new LoginPage(DriverFactory.getDriver());

    @Given("User opens naukri website")
    public void openwebsite(){
        System.out.println("Opens Website");
    }

    @When("User clicks Login link")
    public void clickLoginLink(){
        login.clickloginLink();
    }

    @And("User enters the username {string}")
    public void enteremail(String user){
        login.enteremail(user);
    }

    @And("User enters the password {string}")
    public void enterpassword(String pass){
        login.enterpassword(pass);
    }

    @And("User clicks Login button")
    public void clickLoginButton(){
        login.clickloginButton();
    }
    @Then("User Should login successfully")
    public void verifyLogin(){
        System.out.println("Login Successfully");
    }
}
