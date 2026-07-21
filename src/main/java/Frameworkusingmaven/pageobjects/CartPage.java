package Frameworkusingmaven.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends AbstractComponent {

    WebDriver driver;

    @FindBy(css = ".totalRow button")
    WebElement checkoutEle;

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartProducts;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public Boolean VerifyProductDisplay(String productName) {

        return cartProducts.stream()
                .anyMatch(product ->
                        product.getText().equalsIgnoreCase(productName));
    }

    public CheckoutPage goToCheckout() {

        waitForWebElementToBeClickable(checkoutEle);
        clickUsingJS(checkoutEle);

        return new CheckoutPage(driver);
    }

}