package Testngpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Taskk {
	WebDriver wb;
  @Test(priority=1)
  public void f() {
	  wb=new ChromeDriver();
	  wb.get("https://practice.expandtesting.com/login");
  }
  @Test(priority=2)
  public void username() {
	  wb.findElement(By.id("username")).sendKeys("practice");
	  wb.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

  }

  @Test(priority=3)
  public void submit() {
	 wb.findElement(By.id("submit-login"));
	 
  }
}
