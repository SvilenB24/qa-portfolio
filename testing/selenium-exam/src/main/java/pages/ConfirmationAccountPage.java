package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ConfirmationAccountPage extends BasePage {

    @FindBy(css = "#content h1")
    private WebElement confirmationHeader;

    public ConfirmationAccountPage(WebDriver driver) {
        super(driver);
    }

    public String getConfirmationHeaderText() {
        wait.until(ExpectedConditions.urlContains("account/success"));

       // wait.until(ExpectedConditions.visibilityOf(confirmationHeader));
        return confirmationHeader.getText();
    }
}