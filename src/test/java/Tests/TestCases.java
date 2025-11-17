package Tests;

import Pages.InvoicePage;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class TestCases extends Base {


    @Test
    public void verifyHomePageIsDisplayedTests() {
        homePage.verifyHomePageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Home Page");
    }

    @Test(dependsOnMethods = "verifyHomePageIsDisplayedTests")
    public void clickLearningMaterialTests() {
        homePage.clickLearningMaterial();
    }

    @Test(dependsOnMethods = "clickLearningMaterialTests")
    public void verifyLoginPageIsDisplayedTests() {
        loginPage.verifyLoginPageIsDisplayed();
    }

/*    @Test(dependsOnMethods = "verifyLoginPageIsDisplayedTests")
    public void clickSignUpButtonTests() {
        loginPage.clickSignUp();
    }

    @Test(dependsOnMethods = "clickSignUpButtonTests")
    public void verifyRegisterPageIsDisplayedTests() {
        registerPage.verifyRegistrationPageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, " Register Page");
    }

    @Test(dependsOnMethods = "verifyRegisterPageIsDisplayedTests")
    public void fillRegistrationFormTests() {
        registerPage.enterFirstName("Maria");
        registerPage.enterLastName("Billy");
        registerPage.enterEmail("mariaBilly@gmail.com");
        registerPage.enterPassword("12345678");
        registerPage.enterConfirmPassword("12345678");
        System.out.println("Passwords do not match");
        takesScreenshots.takesSnapShot(driver, " Entered Registration Details");
        registerPage.clickRegisterButton();
    }*/


   @Test(dependsOnMethods = "verifyLoginPageIsDisplayedTests")
    public void loginDetailsTests() {
        loginPage.enterEmailAddress("maria@gmail.com");
        loginPage.enterPassword("201404307");
    }

    @Test(dependsOnMethods = "loginDetailsTests")
    public void clickLoginButton() {
        loginPage.clickLoginButton();
    }

    @Test(dependsOnMethods = "clickLoginButton")
    public void verifyWelcomePage()throws InterruptedException  {
        learningMaterialPage.verifyWelcomePage();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "verifyWelcomePage")
    public void clickWebAutomationButton() throws InterruptedException {
        learningMaterialPage.clickWebAutomationButton();
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "clickWebAutomationButton")
    public void inventoryFormIsDisplayed() throws InterruptedException {
        inventoryFormPage.inventoryFormIsDisplayed();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "inventoryFormIsDisplayed")
    public void fillInventoryForm() {
        inventoryFormPage.selectDeviceType("phone");
        inventoryFormPage.selectBrand("apple");
        inventoryFormPage.selectStorage();
        inventoryFormPage.selectColor("blue");
        inventoryFormPage.enterQuantity("1");
        inventoryFormPage.enterAddress("Flora park, Polokwane");
        inventoryFormPage.clickNextButton();
        takesScreenshots.takesSnapShot(driver, "prices");

    }

    @Test(dependsOnMethods = "fillInventoryForm")
    public void verifyPricingPanelIsDisplayed() {
        orderPreviewPage.verifyPricingPanelIsDisplayed();
    }

    @Test(dependsOnMethods = "verifyPricingPanelIsDisplayed")
    public void pricingDetails() {
        orderPreviewPage.ShippingMethod();
        orderPreviewPage.WarrantyOption();
        orderPreviewPage.DiscountCode("SAVE20");
        orderPreviewPage.ApplyDiscountButton();
        takesScreenshots.takesSnapShot(driver, "Pricing Preview");
    }

    @Test(dependsOnMethods = "pricingDetails")
    public void addToCart() {
        orderPreviewPage.clickAddToCartButton();
    }

    @Test(dependsOnMethods = "addToCart")
    public void verifyCartDetailsDisplayed() {
        orderPreviewPage.verifyCartSummaryIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Cart Summary");
    }

    @Test(dependsOnMethods = "verifyCartDetailsDisplayed")
    public void clickReviewCartOrder() {
        orderPreviewPage.reviewCartOrder();
        takesScreenshots.takesSnapShot(driver, "Cart Summary");
    }

    @Test(dependsOnMethods = "clickReviewCartOrder")
    public void placeOrder() {
        orderPreviewPage.placeOrder();
    }

    @Test(dependsOnMethods = "placeOrder")
    public void verifyOrderSuccessMessageIsDisplayed() {
        orderPreviewPage.verifyOrderSuccessMessageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Order success message");
    }

    @Test(dependsOnMethods = "verifyOrderSuccessMessageIsDisplayed")
    public void viewInvoice() {
        orderPreviewPage.clickViewInvoiceButton();
    }
    @Test(dependsOnMethods = "viewInvoice")
    public void clickDownloadInvoiceButtonTests() throws InterruptedException {
        invoicePage.clickDownloadInvoiceButton();
        takesScreenshots.takesSnapShot(driver, "download invoice after ordering ");
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickDownloadInvoiceButtonTests")
    public void logoutButton() throws InterruptedException {
        logoutPage.clickLogoutButton();
        takesScreenshots.takesSnapShot(driver, "Logout page ");
        Thread.sleep(2000);
    }

    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }
}
