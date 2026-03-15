package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PageLogin extends BasePage {

    public PageLogin(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "username")
    private WebElement username;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(name = "login")
    private WebElement btnLogin;

    public void login(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        btnLogin.click();
    }
}
