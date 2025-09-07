package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GreenKArtStepDefinitions {

	WebDriver driver = null;
	String offerProductName=null;
	String productName=null;
	
	@Given("User is on Greenkart Landing page")
	public void user_is_on_greenkart_landing_page() {
	    System.setProperty("webdriver.chrome.driver", "C:/Users/Deepanjli/Downloads/chromedriver.exe");
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	}
	
	@When("user searched with Shortname {string} and extracted actual name of product")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String string) throws InterruptedException {
	    driver.findElement(By.xpath(".//input[@type='search']")).sendKeys(string);
	    Thread.sleep(2000);
	    productName = driver.findElement(By.xpath(".//h4[@class='product-name']")).getText().split("-")[0].trim();
	    System.out.println(productName+" is extracted from homepage");
	}
	
	@Then("user searched for same shortname {string} in offers page to check if product exist")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String string) {
		driver.findElement(By.xpath(".//a[contains(text(),'Top Deals')]")).click();
		shiftToChildWindow();
	    driver.findElement(By.xpath(".//input[@type='search']")).sendKeys(string);
	    offerProductName = driver.findElement(By.xpath(".//td[1]")).getText();
	    System.out.println(offerProductName+" is extracted from offerpage");
	    if(productName.equalsIgnoreCase(offerProductName)) {
	    	System.out.println("product exists in homepage and offerspage");
	    }
	    driver.quit();
	}
	
	public void shiftToChildWindow(){
		Set<String> sl = driver.getWindowHandles();
		Iterator<String> il = sl.iterator();
		String parentWindow = il.next();
		String childWindow = il.next();
		driver.switchTo().window(childWindow);
	}
	
}
