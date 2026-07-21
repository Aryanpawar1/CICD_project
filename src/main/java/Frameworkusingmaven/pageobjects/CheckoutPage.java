package Frameworkusingmaven.pageobjects;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Frameworkusingmaven.pageobjects.AbstractComponent;

public class CheckoutPage extends AbstractComponent {	

	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = ".action__submit")
	 private WebElement submit;

	@FindBy(css = "[placeholder='Select Country']")
	private WebElement country;

	@FindBy(css = ".ta-item")
	List<WebElement> countryList;

	private By results = By.cssSelector(".ta-results");
//	public void selectCountry(String countryName) {
//
//	    Actions a = new Actions(driver);
//	    a.sendKeys(country, countryName).build().perform();
//
//	    waitForElementToAppear(results);
//
//	    for (WebElement option : countryList) {
//
//	        if (option.getText().equalsIgnoreCase(countryName)) {
//
//	            clickUsingJS(option);
//	            break;
//	        }
//	    }
//
//	    waitForElementToDisappear(By.cssSelector(".ta-results"));
//	}
	public void selectCountry(String countryName) {

	    waitForWebElementToAppear(country);

	    country.clear();
	    country.sendKeys(countryName);

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOfAllElements(countryList));

	    for (WebElement option : countryList) {

	        if (option.getText().trim().equalsIgnoreCase(countryName)) {
	            clickUsingJS(option);
	            break;
	        }
	    }
	}
	
	public ConfirmationPage submitOrder() {

	    waitForWebElementToBeClickable(submit);
	    clickUsingJS(submit);

	    return new ConfirmationPage(driver);
	}
}
