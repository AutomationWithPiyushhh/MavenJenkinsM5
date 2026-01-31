package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleTest {

	@Test
	public void case1() {
		WebDriver driver = new ChromeDriver();
		System.out.println("this is case 1");
	}

	@Test
	public void case11() {
		System.out.println("this is case 11");
	}
}
