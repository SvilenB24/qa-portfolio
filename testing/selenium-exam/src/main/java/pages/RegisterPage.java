package pages;

import Random.RandomEmailGenerator;
import base.BasePage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {
    @FindBy (css ="#input-firstname")
    private WebElement firstNameInput;

    @FindBy (css ="#input-lastname")
    private WebElement lastNameInput;

    @FindBy (css ="#input-email")
    private WebElement emailInput;

    @FindBy (css ="#input-password")
    private WebElement passwrodInput;

    @FindBy (css ="#form-register > div > div > input")
    private WebElement privacyPolicyCheckBox;

    @FindBy (css ="#form-register > div > button")
    private WebElement continueButton;

    public void scrollToBottom() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void typeTextInFirstNameInput(String text){

        typeText(firstNameInput, text);
    };
    public void typeTextInLastNameInput(String text){
        typeText(lastNameInput, text);
    };
    public void typeTextInEmailInput(){
    RandomEmailGenerator randomGenerator = new RandomEmailGenerator();
    String randomEmail = randomGenerator.randomString();
    typeText(emailInput, randomEmail);
};

    public void typeTextInPasswordInput(String text){
        typeText(passwrodInput, text);
    };

    public void privacyPolicyCheckBoxChecked(){
        if (!privacyPolicyCheckBox.isSelected()){
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", privacyPolicyCheckBox);
        }
    };

    public void clickOnContinueButton(){
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    };

}
