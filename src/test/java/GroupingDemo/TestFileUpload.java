package GroupingDemo;

import org.testng.annotations.Test;

public class TestFileUpload {
	@Test(priority=1, groups= {"sanity"})
	void testLogin() {
		System.out.println("Login successfull");
	}
	
	@Test(priority=1, groups= {"sanity"})
	void testFileUpload() {
		System.out.println("File upload successful");
	}
	
	@Test(priority=1, groups= {"regression"})
	void testSearch() {
		System.out.println("Search successful");
	}
	
	@Test(priority=1, groups= {"sanity"})
	void testLogout() {
		System.out.println("Logout successful");
	}

}
