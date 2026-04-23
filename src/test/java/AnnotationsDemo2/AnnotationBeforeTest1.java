package AnnotationsDemo2;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class AnnotationBeforeTest1 {


    @Test(priority = 1)
    public void testSearch(){
        System.out.println("Searching successful");
    }



    @AfterTest
    public void testLogout(){
        System.out.println("logout successful");
    }
}
