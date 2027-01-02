package base;

import org.openqa.selenium.WebDriver;
import pages.*;

public class WebApp {

    private WebDriver driver;

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private FrontPage frontPage;
    private RegisterPage registerPage;
    private ConfirmationAccountPage confirmationAccountPage;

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

    public FrontPage frontPage() {
        if (frontPage == null) {
            frontPage = new FrontPage(driver);
        }
        return frontPage;
    }

    public RegisterPage registerPage() {
        if (registerPage == null) {
            registerPage = new RegisterPage(driver);
        }
        return registerPage;
    }

    public ConfirmationAccountPage confirmationAccountPage() {
        if (confirmationAccountPage == null) {
            confirmationAccountPage = new ConfirmationAccountPage(driver);
        }
        return confirmationAccountPage;
    }

}
