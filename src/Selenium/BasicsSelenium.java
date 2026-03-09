package Selenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class BasicsSelenium {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev");
		String title=driver.getTitle();
		System.out.println("Title of the page: " + title);
		if(title.equals("Selenium")) {
			System.out.println("Title is matching");
			
		}
		else {
			System.out.println("Title not matched");
		}
		}

}
