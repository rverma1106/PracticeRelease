package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllGoogleLinks {
//Assignment 234 - Write a script  to fetch all linktext of webpage.use url:-https://www.google.in
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.in");
		
		Thread.sleep(3000);
		
		List <WebElement> list = driver.findElements(By.tagName("a"));
		int count = list.size();
		System.out.println(count);
		for(int i=0; i<count-1;i++)
		{
			WebElement e1 = list.get(i);
			String text = e1.getText();
			String url=e1.getDomAttribute("href");
			System.out.println(text);
			System.out.println(url);
		}
	}

}
