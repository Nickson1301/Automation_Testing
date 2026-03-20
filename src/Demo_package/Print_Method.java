package Demo_package;


import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Print_Method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver pr=new EdgeDriver();
		pr.get("https://www.gmail.com");
		//String s=pr.getTitle();
		System.out.println(pr.getTitle());
		//System.out.println(pr.getCurrentUrl());
		//System.out.println(pr.getPageSource());
		//pr.manage().window().maximize();
     	pr.manage().window().minimize();
	System.out.println(pr.manage().window().getSize());
	Dimension d=new Dimension(500, 700);
	
	pr.manage().window().setSize(d);
	
	Thread.sleep(3000);
	pr.close();
	
	}
	
	
	
}
