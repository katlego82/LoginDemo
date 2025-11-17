package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class OrderPreviewPage {
    WebDriver driver;

    @FindBy(id = "review-section-title")
    WebElement reviewTitle_id;
    @FindBy(id = "shipping-option-express")
    WebElement shippingMethod_id;
    @FindBy(id = "warranty-option-1yr")
    WebElement warrantyOption_id;
    @FindBy(id = "discount-code")
    WebElement discountCode_id;
    @FindBy(id = "apply-discount-btn")
    WebElement applyDiscountButton_id;
    @FindBy(id = "add-to-cart-btn")
    WebElement AddToCartButton_id;
    @FindBy(id = "cart-summary")
    WebElement cartSummary_id;
    @FindBy(id = "review-cart-btn")
    WebElement reviewCart_id;
    @FindBy(id = "confirm-cart-btn")
    WebElement placeOrder_id;
    @FindBy(id = "purchase-success-toast")
    WebElement orderSuccessMessage_id;
    @FindBy(id = "view-history-btn")
    WebElement viewInvoice_id;

    public void verifyPricingPanelIsDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(reviewTitle_id));
        reviewTitle_id.isDisplayed();
    }

    public void ShippingMethod() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(shippingMethod_id));
        shippingMethod_id.click();
    }

    public void WarrantyOption() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(warrantyOption_id));
        warrantyOption_id.click();
    }

    public void DiscountCode(String code) {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(discountCode_id));
        discountCode_id.sendKeys(code);
    }

    public void ApplyDiscountButton() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(applyDiscountButton_id));
        applyDiscountButton_id.click();
    }

    public void clickAddToCartButton() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(AddToCartButton_id));
        AddToCartButton_id.click();
    }

    public void verifyCartSummaryIsDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(cartSummary_id));
        cartSummary_id.isDisplayed();
    }

    public void reviewCartOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(reviewCart_id));
        reviewCart_id.click();
    }

    public void placeOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(placeOrder_id));
        placeOrder_id.click();
    }

    public void verifyOrderSuccessMessageIsDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(orderSuccessMessage_id));
        orderSuccessMessage_id.isDisplayed();
    }

    public void clickViewInvoiceButton() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(viewInvoice_id));
        viewInvoice_id.click();

    }
}
