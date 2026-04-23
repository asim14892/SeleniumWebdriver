package AnnotationsDemo;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AnnotationBeforeClass1 {
    @BeforeClass
    public void testLogin(){
        System.out.println("login successful second");
    }

    @Test(priority = 1)
    public void testSearch(){
        System.out.println("Searching successful");
    }

    @Test(priority = 2)
    public void testAdvSearch(){
        System.out.println("Advance search successful");
    }

    @AfterClass
    public void testLogout(){
        System.out.println("logout successful");
    }
}
