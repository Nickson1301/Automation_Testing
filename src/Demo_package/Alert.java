package Demo_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
	public static void main(String[] args) {
		WebDriver dr=new ChromeDriver();
		dr.get("https://artoftesting.com/samplesiteforselenium#content");
		WebElement link=dr.findElement(By.linkText("This is a link"));
		link.click();
		WebElement link1=dr.findElement(By.partialLinkText("This is"));
		link.click();
		
	}

}