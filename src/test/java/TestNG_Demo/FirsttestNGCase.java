package TestNG_Demo;

import org.testng.annotations.Test;

public class FirsttestNGCase {
    @Test(priority = 1)
    void openApp(){
        System.out.println("opening application");
    }
    @Test(priority = 2)
    void loginApp(){
        System.out.println("login successful");
    }
    @Test(priority = 3)
    void logoutApp(){
        System.out.println("logout successfull");
    }
}
