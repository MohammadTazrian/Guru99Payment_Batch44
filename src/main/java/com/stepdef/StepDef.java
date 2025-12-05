package com.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDef {

	WebDriver driver;
	Select sc;

	@Given("Open the browser")
	public void open_the_browser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@Given("Pass the Guru99 website URL {string}")
	public void pass_the_guru99_website_url(String URL) {
		driver.navigate().to(URL);
	}

	@When("Click on Quantity and Select Quantity")
	public void click_on_quantity_and_select_quantity() {
		sc = new Select(driver.findElement(By.xpath("//select[@name='quantity']")));
		sc.selectByValue("4");

	}

	@When("Click on cross on the Pop-Up window")
	public void click_on_cross_on_the_pop_up_window() {
		driver.findElement(By.xpath("//*[@class='cb-close']")).click();
	}

	@When("Click on BUY NOW button")
	public void click_on_buy_now_button() {
		driver.findElement(By.xpath("//input[@value='Buy Now']")).click();

	}

	@When("Pass on Card Number {string}")
	public void pass_on_card_number(String CardNo) {
		driver.findElement(By.xpath("//*[@id='card_nmuber']")).sendKeys(CardNo);
	}

	@When("Select the Expiration Month")
	public void select_the_expiration_month() {
		sc = new Select(driver.findElement(By.xpath("//*[@id='month']")));
		sc.selectByValue("8");
	}

	@When("Select the Expiration Year")
	public void select_the_expiration_year() {
		sc = new Select(driver.findElement(By.xpath("//*[@id='year']")));	
		sc.selectByValue("2028");
	}

	@When("Pass CVV code {string}")
	public void pass_cvv_code(String CVV) {
		driver.findElement(By.xpath("//*[@id='cvv_code']")).sendKeys(CVV);
	}

	@When("Click on Pay button")
	public void click_on_pay_button() {
		driver.findElement(By.xpath("//*[@name='submit']")).click();
	}

	@Then("Validate Payment is Successfull")
	public void validate_payment_is_successfull() {
		if(driver.findElement(By.xpath("//*[text() = 'Payment successfull!']")).isDisplayed()) {
			System.out.println("Payment was Successfull");
		} else {
		    System.out.println("Payment was not Successfull");
		}
	}

	@Then("Validate Order ID is Visible")
	public void validate_order_id_is_visible() {
		if(driver.findElement(By.xpath("//*[text() = 'Order ID']")).isDisplayed()) {
			System.out.println("Order ID is visible");
		} else {
			System.err.println("Order ID is not visible");
		}
	}

	@Then("Get the Order ID number")
	public void get_the_order_id_number() {
		String idNum = driver.findElement(By.xpath("//*[@class='alt access']")).getText();
		System.out.println("Order ID number: " + idNum);
	}

	@Given("Quit all browser")
	public void quit_all_browser() {
		driver.quit();
	}

}
