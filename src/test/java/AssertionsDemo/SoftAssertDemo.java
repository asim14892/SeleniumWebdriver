package AssertionsDemo;

import org.testng.asserts.SoftAssert;
import org.testng.annotations.Test;

public class SoftAssertDemo {

    @Test
    public void testLogin() {
        System.out.println("Line1");
        System.out.println("Line2");

        SoftAssert sa = new SoftAssert();
        sa.assertTrue(1 == 2);
        System.out.println("Line3");
        System.out.println("Line4");
        sa.assertAll();
    }
}
