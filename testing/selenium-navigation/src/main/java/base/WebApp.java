package base;

import org.openqa.selenium.WebDriver;
import pages.DashboardPage;
import pages.LoginPage;
import pages.CategoriesPage;
import pages.ProductsPage;
import components.LeftNavigationBar;

public class WebApp {

    private WebDriver driver;

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private LeftNavigationBar leftNavigationBar;
    private CategoriesPage categoriesPage;
    private ProductsPage productsPage;

    public WebApp(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage loginPage() {
        if (loginPage == null) {
             loginPage = new LoginPage(driver);
        }
        return loginPage;
    }

    public DashboardPage dashboardPage() {
        if (dashboardPage == null) {
            dashboardPage = new DashboardPage(driver);
        }
        return dashboardPage;
    }

    public LeftNavigationBar navigationBar() {
        if (leftNavigationBar == null) {
            leftNavigationBar = new LeftNavigationBar(driver);
        }
        return leftNavigationBar;
    }
    
    public CategoriesPage categoriesPage() {
        if (categoriesPage == null) {
            categoriesPage = new CategoriesPage(driver);
        }
        return categoriesPage;
    }
    
    public ProductsPage productsPage() {
        if (productsPage == null) {
            productsPage = new ProductsPage(driver);
        }
        return productsPage;
    }
}
