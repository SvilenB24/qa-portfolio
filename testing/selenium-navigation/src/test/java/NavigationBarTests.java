import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationBarTests extends BaseTest {
    
    @Test
    public void navigateToCategoriesAndVerifyTitle() {
        loginAsAdmin();
        webApp.navigationBar().clickOnTheCatalogLink();
        webApp.navigationBar().clickOnCategoriesLink();
        
        String pageTitle = webApp.categoriesPage().getPageTitle();
        Assert.assertEquals(pageTitle, "Categories", "Page title should be 'Categories'");
    }
    
    @Test
    public void navigateToCategoriesAndBackToHome() {
        loginAsAdmin();
        webApp.navigationBar().clickOnTheCatalogLink();
        webApp.navigationBar().clickOnCategoriesLink();

        String categoriesTitle = webApp.categoriesPage().getPageTitle();
        Assert.assertEquals(categoriesTitle, "Categories", "Should be on Categories page");

        webApp.categoriesPage().clickBackToHomeLink();

        String homeTitle = webApp.dashboardPage().getHomePageTitle();
        Assert.assertEquals(homeTitle, "Dashboard", "Should be back on Home/Dashboard page");
    }
    @Test
    public void navigateToProductsAndVerifyTitle() {
        loginAsAdmin();
        webApp.navigationBar().clickOnTheCatalogLink();
        webApp.navigationBar().clickOnProductsLink();

        String pageTitle = webApp.productsPage().getPageTitle();
        Assert.assertEquals(pageTitle, "Products", "Page title should be 'Products'");
    }
    
    @Test
    public void navigateToProductsAndBackToHome() {
        loginAsAdmin();
        webApp.navigationBar().clickOnTheCatalogLink();
        webApp.navigationBar().clickOnProductsLink();

        String productsTitle = webApp.productsPage().getPageTitle();
        Assert.assertEquals(productsTitle, "Products", "Should be on Products page");

        webApp.productsPage().clickBackToHomeLink();

        String homeTitle = webApp.dashboardPage().getHomePageTitle();
        Assert.assertEquals(homeTitle, "Dashboard", "Should be back on Home/Dashboard page");
    }
}
