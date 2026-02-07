package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DemoDriverFactory;

public class DemoHooks {

    @Before
    public void setUp() {
        DemoDriverFactory.getDriver();
    }

//    @After
//    public void tearDown() {
//        DemoDriverFactory.quitDriver();
 //   }
}