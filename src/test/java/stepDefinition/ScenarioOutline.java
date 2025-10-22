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

public class ScenarioOutline {
	WebDriver driver;
	
	@Given("login page loaded")
	public void login_page_loaded() {
	    // Write code here that turns the phrase above into concrete actions
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
	@When("user enters credentials {string} and {string}")
	public void user_enters_username_and_password(String uname, String pwd) {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(pwd);	
	}

	@When("user clicked on Submit button")
	public void click_on_submit_button() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//button[@id='submit']")).click();
	   
	}

	@Then("user should see the result as {string}")
	public void user_should_see_the_result_as(String expectedResult) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    String actualText;

	    if (expectedResult.equalsIgnoreCase("Logged In Successfully")) {
	        // Success case: check header text
	        actualText = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Logged In Successfully')]")))
	                .getText();
	    } else {
	        // Failure case: check error message
	        actualText = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.id("error")))
	                .getText();
	    }

	    if (!actualText.contains(expectedResult)) {
	        throw new AssertionError("Expected: " + expectedResult + " but got: " + actualText);
	    }
	}

	
	@After  // Hooks in cucumber ---> eg: automatic clean up
	public void closeBrowser() {
	    if (driver != null) {
	        driver.quit();
	        driver = null;
	    }
	}

}
