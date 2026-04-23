package AssertionsDemo;

import org.testng.Assert;
import org.testng.annotations.Test;
public class HardAssert {
    @Test
    public void testLogin(){
        System.out.println("Line1");
        System.out.println("Line2");

        Assert.assertTrue(1==2);
        System.out.println("Line3");
        System.out.println("Line4");
    }
}
