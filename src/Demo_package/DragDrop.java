package Demo_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {
public static void main(String[] args) {
	WebDriver dr= new ChromeDriver();
	dr.get("https://artoftesting.com/samplesiteforselenium#content");
	WebElement drop=dr.findElement(By.id("myImage"));
	WebElement drop1=dr.findElement(By.id("targetDiv"));
	Actions act= new Actions(dr);
	act.dragAndDrop(drop, drop1).build().perform();
}
}
