package Demo_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeAutomation1 {

	public static void main(String[] args) {
		WebDriver wb=new ChromeDriver();
		wb.get("https://practicetestautomation.com/practice-test-login/");
		WebElement username=wb.findElement(By.id("username"));
		username.click();
		username.sendKeys("student");
		//username.clear();
//		WebElement password=wb.findElement(By.id("password"));
//		password.click();
//		password.sendKeys("Password123");
//		WebElement btn=wb.findElement(By.id("submit"));
//		btn.click();
//		WebElement errormsg=wb.findElement(By.id("error"));
//		String s=errormsg.getText();
//		System.out.println(s);
		//String un=username.getAttribute("value");
		//System.out.println(un);
		System.out.println(username.getTagName());
		System.out.println(username.getSize());
		System.out.println(username.isDisplayed());
		System.out.println(username.isEnabled());
		System.out.println(username.isSelected());
	}
}
