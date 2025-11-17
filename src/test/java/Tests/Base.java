package Tests;

import Pages.*;
import Utils.BrowserFactory;
import Utils.TakesScreenshots;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {

    BrowserFactory browserFactory = new BrowserFactory();
    final WebDriver driver = browserFactory.startBrowser("chrome", "https://www.ndosiautomation.co.za/");
    HomePage homePage= PageFactory.initElements(driver,HomePage.class);
    LoginPage loginPage= PageFactory.initElements(driver, LoginPage.class);
    RegisterPage registerPage = PageFactory.initElements(driver, RegisterPage.class);
    LearningMaterialPage learningMaterialPage = PageFactory.initElements(driver, LearningMaterialPage.class);
    InventoryFormPage inventoryFormPage = PageFactory.initElements(driver, InventoryFormPage.class);
    OrderPreviewPage orderPreviewPage = PageFactory.initElements(driver, OrderPreviewPage.class );
    InvoicePage invoicePage = PageFactory.initElements(driver, InvoicePage.class);
    LogoutPage logoutPage = PageFactory.initElements(driver,LogoutPage.class);

    TakesScreenshots takesScreenshots = new TakesScreenshots();


}
