package components;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LeftNavigationBar extends BasePage {

    @FindBy (css = "#menu-catalog > a")
    private WebElement catalogLink;
    @FindBy (css = "#menu-extension > a")
    private WebElement extensionLink;
    @FindBy (css = "#menu-design > a")
    private WebElement designLink;
    @FindBy (css = "#menu-sale > a")
    private WebElement saleLink;
    @FindBy (css = "#menu-customer > a")
    private WebElement customerLink;
    @FindBy (css = "#menu-marketing > a")
    private WebElement marketingLink;
    @FindBy (css = "#menu-system > a")
    private WebElement systemLink;
    @FindBy (css = "#menu-report > a")
    private WebElement reportLink;

    // Catalog submenu elements
    @FindBy (css = "#collapse-1 > li.active > a")
    private WebElement categoriesLink;
    @FindBy (css = "#collapse-1 > li:nth-child(2) > a")
    private WebElement productsLink;
    @FindBy (css = "#collapse-1 > li:nth-child(3) > a")
    private WebElement subscriptionPlansLink;
    @FindBy (css = "#collapse-1 > li:nth-child(4) > a")
    private WebElement filtersLink;
    @FindBy (css = "#collapse-1 > li:nth-child(5) > a")
    private WebElement attributesLink;
    @FindBy (css = "#collapse-1-4 > li:nth-child(1) > a")
    private WebElement attributesAttributesLink;
    @FindBy (css = "#collapse-1-4 > li:nth-child(2) > a")
    private WebElement attributesGroupsLink;
    @FindBy (css = "#collapse-1 > li:nth-child(6) > a")
    private WebElement optionsLink;
    @FindBy (css = "#collapse-1 > li:nth-child(7) > a")
    private WebElement manufacturersLink;
    @FindBy (css = "#collapse-1 > li:nth-child(8) > a")
    private WebElement downloadsLink;
    @FindBy (css = "#collapse-1 > li:nth-child(9) > a")
    private WebElement reviewsLink;
    @FindBy (css = "#collapse-1 > li:nth-child(10) > a")
    private WebElement informationLink;

    // Extensions submenu elements
    @FindBy (css = "#collapse-2 > li:nth-child(1) > a")
    private WebElement marketplaceLink;
    @FindBy (css = "#collapse-2 > li:nth-child(2) > a")
    private WebElement installerLink;
    @FindBy (css = "#collapse-2 > li:nth-child(3) > a")
    private WebElement extensionsLink;
    @FindBy (css = "#collapse-2 > li:nth-child(4) > a")
    private WebElement startupLink;
    @FindBy (css = "#collapse-2 > li:nth-child(5) > a")
    private WebElement eventsLink;
    @FindBy (css = "#collapse-2 > li:nth-child(6) > a")
    private WebElement cronJobsLink;

    // Design submenu elements
    @FindBy (css = "#collapse-3 > li:nth-child(1) > a")
    private WebElement layoutsLink;
    @FindBy (css = "#collapse-3 > li:nth-child(2) > a")
    private WebElement themeEditorLink;
    @FindBy (css = "#collapse-3 > li:nth-child(3) > a")
    private WebElement languageEditorLink;
    @FindBy (css = "#collapse-3 > li:nth-child(4) > a")
    private WebElement bannersLink;
    @FindBy (css = "#collapse-3 > li:nth-child(5) > a")
    private WebElement seoUrlLink;

    public LeftNavigationBar(WebDriver driver) {
        super(driver);
    }

    public void clickOnTheCatalogLink() {
        click(catalogLink);
    }

    public boolean isCatalogLinkActive() {
        return categoriesLink.isDisplayed();
    }
    public void clickOnTheExtensionLink() {
        click(extensionLink);
    }
    public boolean isExtensionLinkActive() {
        return extensionLink.isDisplayed();
    }
    public void clickOnTheDesignLink() {
        click(designLink);
    }
    public void clickOnTheSaleLink() {
        click(saleLink);
    }
    public void clickOnTheCustomerLink() {
        click(customerLink);
    }
    public void clickOnTheMarketingLink() {
        click(marketingLink);
    }
    public void clickOnTheSystemLink() {
        click(systemLink);
    }
    public void clickOnTheReportLink() {
        click(reportLink);
    }

    // Catalog submenu click methods
    public void clickOnCategoriesLink() {
        click(categoriesLink);
    }
    public void clickOnProductsLink() {
        click(productsLink);
    }
    public void clickOnSubscriptionPlansLink() {
        click(subscriptionPlansLink);
    }
    public void clickOnFiltersLink() {
        click(filtersLink);
    }
    public void clickOnAttributesLink() {
        click(attributesLink);
    }
    public void clickOnAttributesAttributesLink() {
        click(attributesAttributesLink);
    }
    public void clickOnAttributesGroupsLink() {
        click(attributesGroupsLink);
    }
    public void clickOnOptionsLink() {
        click(optionsLink);
    }
    public void clickOnManufacturersLink() {
        click(manufacturersLink);
    }
    public void clickOnDownloadsLink() {
        click(downloadsLink);
    }
    public void clickOnReviewsLink() {
        click(reviewsLink);
    }
    public void clickOnInformationLink() {
        click(informationLink);
    }
    // Extensions submenu click methods
    public void clickOnMarketplaceLink() {
        click(marketplaceLink);
    }
    public void clickOnInstallerLink() {
        click(installerLink);
    }
    public void clickOnExtensionsLink() {
        click(extensionsLink);
    }
    public void clickOnStartupLink() {
        click(startupLink);
    }
    public void clickOnEventsLink() {
        click(eventsLink);
    }
    public void clickOnCronJobsLink() {
        click(cronJobsLink);
    }
    // Design submenu click methods
    public void clickOnLayoutsLink() {
        click(layoutsLink);
    }
    public void clickOnThemeEditorLink() {
        click(themeEditorLink);
    }
    public void clickOnLanguageEditorLink() {
        click(languageEditorLink);
    }
    public void clickOnBannersLink() {
        click(bannersLink);
    }
    public void clickOnSeoUrlLink() {
        click(seoUrlLink);
    }


}
