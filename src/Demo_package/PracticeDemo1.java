package Demo_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeDemo1 {

	public static void main(String[] args) {
		WebDriver wb=new ChromeDriver();
		wb.get("https://demo.automationtesting.in/Register.html");
	}
}
