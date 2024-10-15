package core.utils;

import core.pages.generic.FlashMessage;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.IAssert;
import org.testng.asserts.SoftAssert;

import java.io.ByteArrayInputStream;

public class CustomSoftAssert extends SoftAssert{
    private final WebDriver driver;
    private final FlashMessage flashMessage;

    public CustomSoftAssert(WebDriver driver) {
        this.driver = driver;
        flashMessage = new FlashMessage(driver);
    }

    @Override
    public void onAssertFailure(IAssert<?> iAssert, AssertionError error){
        if (flashMessage.isErrorFlashMessageDisplayed(5)){
            Allure.addAttachment("Page Screenshot: " + error.getMessage() +" - "+ flashMessage.getErrorTextMessage(),
                    new ByteArrayInputStream(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)));
            flashMessage.clickCloseErrorMsgButton();
        } else {
            Allure.addAttachment("Page Screenshot: " + error.getMessage(),
                new ByteArrayInputStream(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)));
        }

    }

    @Override
    public void assertTrue(final boolean condition, final String message){
        if (!condition) {
            fail(message);
        }
    }

    @Override
    public void assertFalse(final boolean condition, final String message){
        if (condition) {
            fail(message);
        }
    }
}
