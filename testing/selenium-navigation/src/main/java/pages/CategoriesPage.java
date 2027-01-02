package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CategoriesPage extends BasePage {
    
    @FindBy(css = "#content > div.page-header > div > h1")
    private WebElement pageTitle;
    
    @FindBy(css = "#content > div.page-header > div > ol > li:nth-child(1) > a")
    private WebElement backToHomeLink;
    
    public CategoriesPage(WebDriver driver) {
        super(driver);
    }
    
    public String getPageTitle() {
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
        return pageTitle.getText();
    }
    
    public void clickBackToHomeLink() {
        wait.until(ExpectedConditions.visibilityOf(backToHomeLink));
        backToHomeLink.click();
    }

}
