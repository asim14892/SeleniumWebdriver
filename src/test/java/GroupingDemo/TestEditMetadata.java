package GroupingDemo;

import org.testng.annotations.Test;

public class TestEditMetadata {
	@Test(priority=1, groups= {"sanity"})
	void testLogin() {
		System.out.println("Login successfull");
	}
	
	@Test(priority=1, groups= {"regression"})
	void testEditMetadata() {
		System.out.println("Metadata edit successful");
	}
	

	
	@Test(priority=1, groups= {"sanity"})
	void testLogout() {
		System.out.println("Logout successful");
	}

}
