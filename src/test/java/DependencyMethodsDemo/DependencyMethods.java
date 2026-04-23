package DependencyMethodsDemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {
	
	@Test(priority=1)
	public void testOpenApp() {
		Assert.assertTrue(true);
	}
	
	@Test(priority=2, dependsOnMethods={"testOpenApp"})
	public void testLogin() {
		Assert.assertTrue(false);
	}
	
	@Test(priority=3, dependsOnMethods={"testOpenApp","testLogin"})
	public void testSearch() {
		Assert.assertTrue(true);
	}
	
	@Test(priority=4, dependsOnMethods={"testOpenApp","testLogin"})
	public void testAdvSearch() {
		Assert.assertTrue(true);
	}
	
	@Test(priority=5, dependsOnMethods={"testOpenApp","testLogin"})
	public void testLogout() {
		Assert.assertTrue(true);
	}

}
