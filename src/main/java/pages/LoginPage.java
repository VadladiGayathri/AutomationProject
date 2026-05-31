package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    By loginLink = By.xpath("//a[contains(text(),'Login')]");
    By email = By.xpath("//input[@placeholder='Enter your active Email ID / Username']");
    By password =By.xpath("//input[@type='password']");
    By loginButton = By.xpath("//button[@type='submit']");

    public void clickloginLink(){
        driver.findElement(loginLink).click();
    }
    public void enteremail(String user){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
        username.sendKeys(user);
    }

    public void enterpassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }
    public void clickloginButton(){
        driver.findElement(loginButton).click();
    }



}
