package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CardActivationPage {
    WebDriver driver;
    WebDriverWait wait;

    public CardActivationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    private By cardLast4 = By.id("cardLast4");
    private By dob = By.id("dob");
    private By requestOtpBtn = By.id("requestOtp");
    private By otpInput = By.id("otp");
    private By activateBtn = By.id("activateCard");
    private By successMsg = By.cssSelector(".alert-success");
    private By errorMsg = By.cssSelector(".alert-danger");

    public void enterCardDetails(String last4, String dateOfBirth) {
        driver.findElement(cardLast4).clear();
        driver.findElement(cardLast4).sendKeys(last4);
        driver.findElement(dob).clear();
        driver.findElement(dob).sendKeys(dateOfBirth);
    }

    public void requestOtp() {
        driver.findElement(requestOtpBtn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(otpInput));
    }

    public void enterOtp(String otp) {
        driver.findElement(otpInput).clear();
        driver.findElement(otpInput).sendKeys(otp);
    }

    public void clickActivate() {
        driver.findElement(activateBtn).click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg)).getText();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText();
    }
}
