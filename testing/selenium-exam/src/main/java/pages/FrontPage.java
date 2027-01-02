package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FrontPage extends BasePage {

    @FindBy (css = "#top > div > div.nav.float-end > ul > li:nth-child(2) > div > a > span")
    private WebElement myAccount;

    @FindBy (css ="#top > div > div.nav.float-end > ul > li:nth-child(2) > div > ul > li:nth-child(1) > a")
    private WebElement register;

    private static final String URL = "https://auto.pragmatic.bg/";

    public void goToFrontPage() {
        driver.get(URL);
    }

    public FrontPage(WebDriver driver) {
        super(driver);
    }

    public void clickOnMyAccount(){
        wait.until(ExpectedConditions.elementToBeClickable(myAccount)).click();}
    public void clickOnRegister(){
        wait.until(ExpectedConditions.elementToBeClickable(register)).click();
    }
}
