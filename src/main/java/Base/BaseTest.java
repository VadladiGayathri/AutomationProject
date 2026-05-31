package Base;

import org.openqa.selenium.WebDriver;
import utility.DriverFactory;

public class BaseTest {

    protected WebDriver driver;

    public void launchApplication(){

        driver = DriverFactory.initDriver();
        driver.get("https://www.naukri.com");

    }

}
