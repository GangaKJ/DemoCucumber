package stepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionClass {
	
	WebDriver driver;
	@Given("user in on login page")
	public void user_is_on_login_page()
	{
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
	@When("user enters username {string} and password {string}")
	public void user_enters_username_and_password(String uname, String pwd) {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(pwd);	
	}

	@When("user clicks on Submit button")
	public void user_clicks_on_submit_button() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//button[@id='submit']")).click();
	}

	@Then("user is navigated to a page")
	public void user_is_navigated_to_a_page() {
	    // Write code here that turns the phrase above into concrete actions
	    String headertxt=driver.findElement(By.tagName("h1")).getText();
	    if(!headertxt.equalsIgnoreCase("Logged In Successfully"))
	    {
	      	throw new AssertionError("Expected header 'Logged in' but found: " + headertxt);
	    }
	}

	@Then("error message is generated {string}")
	public void error_message_is_generated(String expectedmsg) {
	    // Write code here that turns the phrase above into concrete actions
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));
		String errorText = errorElement.getText();
		if(!errorText.contains(expectedmsg))
	    {
			throw new AssertionError("Expected error '" + expectedmsg + "' but found: " + errorText);
	    }
	}

	@After
	public void closeBrowser() {
	    if (driver != null) {
	        driver.quit();
	        driver=null;
	    }
	}

}
