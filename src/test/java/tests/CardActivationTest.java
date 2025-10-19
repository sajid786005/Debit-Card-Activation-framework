package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CardActivationPage;
import pages.LoginPage;
import utilities.BaseClass;
import utilities.TestOTPService;

public class CardActivationTest extends BaseClass {

    @Test(priority = 1)
    public void verifyDebitCardActivation_ValidData() {
        LoginPage login = new LoginPage(driver);
        login.login("testUser", "testPassword");

        driver.get("https://staging.bankapp.com/card-activation");
        CardActivationPage page = new CardActivationPage(driver);

        page.enterCardDetails("1234", "01/01/1990");
        page.requestOtp();

        String otp = TestOTPService.getOtpForCard("1234");
        page.enterOtp(otp);
        page.clickActivate();

        String success = page.getSuccessMessage();
        Assert.assertTrue(success.toLowerCase().contains("successfully activated"), "Card not activated successfully!");
    }

    @Test(priority = 2)
    public void verifyDebitCardActivation_InvalidOTP() {
        LoginPage login = new LoginPage(driver);
        login.login("testUser", "testPassword");

        driver.get("https://staging.bankapp.com/card-activation");
        CardActivationPage page = new CardActivationPage(driver);

        page.enterCardDetails("1234", "01/01/1990");
        page.requestOtp();
        page.enterOtp("000000"); // invalid OTP
        page.clickActivate();

        String error = page.getErrorMessage();
        Assert.assertTrue(error.contains("Invalid OTP"), "Expected invalid OTP error!");
    }
}
