package Frameworkusingmaven;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Frameworkusingmaven.pageobjects.CartPage;
import Frameworkusingmaven.pageobjects.ProductCatalogue;
import TestComponents.pageobjects.BaseTest;
import TestComponents.pageobjects.Retry;

public class ErrorValidationsTest extends BaseTest {

    @Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
    public void LoginErrorValidation() throws IOException, InterruptedException {

        // Invalid login credentials
        landingPage.loginApplication("aryanw@gmail.com", "Aaa@12dd");

        Assert.assertEquals(
                "Incorrect email or password.",
                landingPage.getErrorMessage());
    }

    @Test(groups = {"ErrorHandling"})
    public void ProductErrorValidation() throws IOException, InterruptedException {

        String productName = "ZARA COAT 3";

        // Valid login credentials
        ProductCatalogue productCatalogue =
                landingPage.loginApplication("aryanw@gmail.com", "Aaa@1234");

        List<WebElement> products = productCatalogue.getProductList();

        productCatalogue.addProductToCart(productName);

        CartPage cartPage = productCatalogue.goToCartPage();

        Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");

        Assert.assertFalse(match);
    }
}