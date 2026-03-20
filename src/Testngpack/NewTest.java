package Testngpack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NewTest {
  @Test
  public void f() throws InterruptedException {
	  WebDriver d= new ChromeDriver();
	  d.get("https://www.google.com");
	  d.manage().window().maximize();
	  System.out.println(d.getTitle());
	  Thread.sleep(3000);
	  System.out.println(d.getCurrentUrl());
	  d.close();
  }
}
