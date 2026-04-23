package AnnotationsDemo.pack;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationBeforeTest2 {

    @BeforeTest
    public void testLogin(){
        System.out.println("login successful");
    }

    @Test()
    public void testAdvSearch(){
        System.out.println("Advance search successful");
    }
}
