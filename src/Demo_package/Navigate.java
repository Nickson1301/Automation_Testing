package Demo_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Navigate {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver wb=new ChromeDriver();
		wb.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		//WebDriver wb1=new EdgeDriver();
		wb.get("https://www.github.com");
		Thread.sleep(5000);
		wb.navigate().back();
		Thread.sleep(2000);
		wb.navigate().forward();
		Thread.sleep(2000);
		wb.navigate().refresh();
		
	}

}
