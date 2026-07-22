package Frameworkusingmaven;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Frameworkusingmaven.pageobjects.CartPage;
import Frameworkusingmaven.pageobjects.CheckoutPage;
import Frameworkusingmaven.pageobjects.ConfirmationPage;
import Frameworkusingmaven.pageobjects.OrderPage;
import Frameworkusingmaven.pageobjects.ProductCatalogue;
import TestComponents.pageobjects.BaseTest;

public class SubmitOrderTest extends BaseTest {
//Aryan check cicd
    String productName = "ZARA COAT 3";

    @Test(dataProvider = "getData", groups = {"Purchase"})
    public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

        ProductCatalogue productCatalogue =
                landingPage.loginApplication(input.get("email"), input.get("password"));

        productCatalogue.addProductToCart(input.get("product"));

        CartPage cartPage = productCatalogue.goToCartPage();

        CheckoutPage checkoutPage = cartPage.goToCheckout();

        checkoutPage.selectCountry("india");

        ConfirmationPage confirmationPage = checkoutPage.submitOrder();

        Assert.assertTrue(
                confirmationPage.getConfirmationMessage()
                        .equalsIgnoreCase("THANKYOU FOR THE ORDER."));
    }

    @Test(dependsOnMethods = {"submitOrder"}, groups = {"Purchase"})
    public void OrderHistoryTest() {

        ProductCatalogue productCatalogue =
                landingPage.loginApplication("aryanw@gmail.com", "Aaa@1234");

        OrderPage ordersPage = productCatalogue.goToOrdersPage();

        Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
    }

    @DataProvider
    public Object[][] getData() throws IOException {

        List<HashMap<String, String>> data =
                getJsonDataToMap(System.getProperty("user.dir")
                        + "\\src\\main\\java\\FrameworkDesign\\Data\\PurchaseOrder.json");

        return new Object[][] {
                { data.get(0) },
                { data.get(1) }
        };
    }
}