package Demo_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabHandling {
	public static void main(String[] args) throws InterruptedException {

			WebDriver d= new ChromeDriver();
			String pw=d.getWindowHandle();
			d.get("https://www.google.com");
			 
			d.switchTo().newWindow(WindowType.TAB);
			String cw=d.getWindowHandle();
			d.get("https://ess.changepond.com/");
			Thread.sleep(3000);
		    d.switchTo().window(pw);
	}  

}
