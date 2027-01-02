package base;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AddCustomerTest extends BaseTest{

    @Test
    public void addCustomerTest(){
        webApp.frontPage().goToFrontPage();
        webApp.frontPage().clickOnMyAccount();
        webApp.frontPage().clickOnRegister();

        webApp.registerPage().typeTextInFirstNameInput("Svilen");
        webApp.registerPage().typeTextInLastNameInput("Borisov");
        webApp.registerPage().typeTextInEmailInput();
        webApp.registerPage().typeTextInPasswordInput("Parola12345!");
        webApp.registerPage().scrollToBottom();
        webApp.registerPage().privacyPolicyCheckBoxChecked();
        webApp.registerPage().clickOnContinueButton();

        String actualText = webApp.confirmationAccountPage().getConfirmationHeaderText();
        Assert.assertEquals(actualText, "Your Account Has Been Created!");

    }


}
