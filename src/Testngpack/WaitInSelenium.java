package Testngpack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WaitInSelenium {
  @Test
  public void f() throws InterruptedException {
	  WebDriver d=new ChromeDriver();
	  d.get("https://automationexercise.com/login");
	  //Thread.sleep(3000);
	  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  d.findElement(By.name("email")).sendKeys("abcd");
	  
  }
}
