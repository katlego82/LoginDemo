package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class InventoryFormPage {
    WebDriver driver;
    @FindBy(id = "inventory-title")
    WebElement inventoryForm_id;
    @FindBy(id = "deviceType")
    WebElement selectDeviceType_id;
    @FindBy(id = "brand")
    WebElement selectBrand_id;
    @FindBy(id = "storage-128GB")
    WebElement selectStorage_id;
    @FindBy(id = "color")
    WebElement color_id;
    @FindBy(id = "quantity")
    WebElement enterQuantity_id;
    @FindBy(id = "address")
    WebElement enterAddress_id;
    @FindBy(id = "inventory-next-btn")
    WebElement nextButton_id;

    public void inventoryFormIsDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(inventoryForm_id));
        inventoryForm_id.isDisplayed();
    }

    public void selectDeviceType(String deviceName) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(selectDeviceType_id));
        Select select = new Select(selectDeviceType_id);
        select.selectByValue(deviceName);
    }

    public void selectBrand(String brandName) {
        Select select = new Select(selectBrand_id);
        select.selectByValue(brandName);
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(selectBrand_id));
    }

    public void selectStorage() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(selectStorage_id));
        selectStorage_id.click();
    }

    public void selectColor(String color) {
        Select select = new Select(color_id);
        select.selectByValue(color);
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(selectStorage_id));
    }

    public void enterQuantity(String quantity) {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(enterQuantity_id));
        enterQuantity_id.clear();
        enterQuantity_id.sendKeys(quantity);
    }

    public void enterAddress(String address) {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(enterAddress_id));
        enterAddress_id.sendKeys(address);

    }

    public void clickNextButton() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(nextButton_id));
        nextButton_id.click();
    }

}
