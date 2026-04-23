package AnnotationsDemo2;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationBeforeTest2 {
    @Test(priority = 2)
    public void testAdvSearch(){
        System.out.println("Adv Searching successful");
    }



    @BeforeTest
    public void testlogin(){
        System.out.println("login successful");
    }
}
