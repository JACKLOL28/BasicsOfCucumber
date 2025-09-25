package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {


    @Before
    public  void beforehook(Scenario scenario){
        System.out.println("Calling this before hook before every scenario" +scenario.getName());
        System.out.println("Browser got opened");
        System.out.println("Browser got maximized");
    }

    @After
    public void Afterhook(Scenario scenario){
        System.out.println("Calling this after hook after every scenario" +scenario.getName());
        System.out.println("Browser got closed");
    }
}
