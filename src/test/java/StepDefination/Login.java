package StepDefination;


import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Login {

//    @BeforeStep
//    public void ssetu(){
//        System.out.println("This is before step hook ");
//    }
//
//    @AfterStep
//    public void  afterstep(){
//        System.out.println("this is after step hook");
//    }
//
//    @Before(order = 1)
//    public void stepone(){
//        System.out.println("Step one");
//    }
//
//    @Before(order=2)
//    public void steptwo(){
//
//        System.out.println("Step two");
//
//    }
//
//    @Before(order = 3)
//    public void stepthree(){
//        System.out.println("Step three");
//
//    }
//
//    @Before(order=4)
//    public void stepfour(){
//        System.out.println("Step four");
//
//    }
//
//    @After(order = 1)
//    public void afterstepone(){
//        System.out.println("Step one");
//    }
//
//    @After(order=2)
//    public void aftersteptwo(){
//
//        System.out.println("Step two");
//
//    }
//
//    @After(order = 3)
//    public void afterstepthree(){
//        System.out.println("Step three");
//
//    }
//
//    @After(order=4)
//    public void afterstepfour(){
//        System.out.println("Step four");
//
//    }
//


//    @Before -- > Normal hooks
//    @Before("@smoke")     //-- Tagged hooks
//    public void setup(){
//        System.out.println("Browser is opening");
//    }
//
////    @After ----> Normal hooks
//    @After("@smoke")
//    public void teardown(){
//        System.out.println("Browser is closed");
//    }


    @Given("I Launch the URL")
    public void i_launch_the_url() {
        System.out.println("Launched the URL ");

    }
    @Then("I land on the login page")
    public void i_land_on_the_login_page() {
        System.out.println("User reached on login page");
    }

    @Then("^I enter the email as (.+)$")
    public void i_enter_the_email_as(String email) {
        System.out.println("Now the entered mail is" +email);
    }

    @Then("^I enter the password as (.+)$")
    public void i_enter_the_password_as(String password) {
        System.out.println("Now the entered password is " +password);

    }

}
