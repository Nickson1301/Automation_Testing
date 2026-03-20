package Testngpack;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHrm {
  @Test
  public void f() throws IOException, InterruptedException {
	  WebDriver d=new ChromeDriver();
	 // Thread.sleep(3000);
	
	  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	 // Thread.sleep(3000);
	  
	  WebElement username= d.findElement(By.name("username"));
	  Thread.sleep(3000);
	  username.sendKeys("abcd");
	  //Thread.sleep(5000);
	  File f=username.getScreenshotAs(OutputType.FILE);
	  File desfile=new File("C:\\Users\\rojar.nickson\\Documents\\New folder\\img.png");
	  FileUtils.copyFile(f,desfile);
  }
}
