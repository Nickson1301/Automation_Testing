package Testngpack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowser {
	WebDriver d;
  @Test
  @Parameters("browser")
  public void Browserlanch(String browser) {
	  if(browser.equalsIgnoreCase("chrome")) {
		  d= new ChromeDriver();
	  d.get("https://www.github.com");
  }
  
  else if(browser.equalsIgnoreCase("edge"))
  {
	  d= new EdgeDriver();
	  
}
 
}
  }

