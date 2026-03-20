package Testngpack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class NewTest2 {
	WebDriver dr;
  @Test
  public void f() throws InterruptedException {
	  Thread.sleep(3000);
	  dr.findElement(By.name("q")).sendKeys("welcome");
  }
  @BeforeTest
  public void beforeTest() {
	  dr=new ChromeDriver();
	  dr.get("https://www.google.com");
  }

  @AfterTest
  public void afterTest() {
	  dr.close();
  }

}
