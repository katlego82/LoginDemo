package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class LearningMaterialPage {
    WebDriver driver;

    @FindBy(id = "practice-heading")
    WebElement welcomeTitle_id;

    @FindBy(id = "tab-btn-web")
    WebElement webAutomationButton_id;


    public void verifyWelcomePage() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(welcomeTitle_id));
        welcomeTitle_id.isDisplayed();
    }

    public void clickWebAutomationButton() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(webAutomationButton_id));
        webAutomationButton_id.click();
    }
}
