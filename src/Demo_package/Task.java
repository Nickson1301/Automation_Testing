package Demo_package;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr=new ChromeDriver();
		dr.get("https://www.github.com");
		dr.manage().window().maximize();
		System.out.println(dr.manage().window().getSize());
		System.out.println(dr.getTitle());
		dr.manage().window().minimize();
		Thread.sleep(3000);
		dr.manage().window().maximize();
		System.out.println(dr.getCurrentUrl());
		Dimension d=new Dimension(700, 800);
		
		dr.manage().window().setSize(d);
		Thread.sleep(3000);
		dr.close();
	}
}
