package Testngpack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class OpenBrowser {
  @Test
  public void login() {
	  System.out.println("im in login");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("im in before method");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("im in after method");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("im in before class");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("im in after class");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("im in before test");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("im in after test");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("im in before suite");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("im in after suite");
  }

}
