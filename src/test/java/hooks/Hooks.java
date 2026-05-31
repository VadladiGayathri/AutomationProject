package hooks;

import Base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utility.DriverFactory;

public class Hooks extends BaseTest {

    @Before
    public void setup(){
        launchApplication();
    }

    @After
    public void teardown(){
        DriverFactory.quitDriver();
    }


}
