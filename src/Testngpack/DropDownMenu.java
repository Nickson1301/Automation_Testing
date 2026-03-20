package Testngpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DropDownMenu {
  @Test
  public void f() {
	  WebDriver dr= new ChromeDriver();
	  dr.get("https://practice.expandtesting.com/dropdown");
	  WebElement county=dr.findElement(By.id("country"));
	  System.out.println(county.getText());
  }
}
