package AnnotationsDemo;

import org.testng.annotations.*;

public class AnnotationsDemoBeforeMethod {
    @BeforeMethod
    public void testLogin(){
        System.out.println("login successful");
    }

    @Test(priority = 1)
    public void testSearch(){
        System.out.println("Searching successful");
    }

    @Test(priority = 2)
    public void testAdvSearch(){
        System.out.println("Advance search successful");
    }
    @AfterMethod
    public void testLogout(){
        System.out.println("logout successful");
    }
}
