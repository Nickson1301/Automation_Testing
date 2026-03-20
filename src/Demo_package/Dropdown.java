package Demo_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.get("https://artoftesting.com/samplesiteforselenium");
	WebElement drop=dr.findElement(By.id("testingDropdown")); 
		Select s=new Select(drop);
		s.deselectByIndex(2);
		
	}

}