package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PageMyAccount extends BasePage {

    public PageMyAccount(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "edit your password and account details")
    private WebElement linkEdit;

    @FindBy(id = "account_first_name")
    private WebElement firstName;

    @FindBy(id = "account_last_name")
    private WebElement lastName;

    @FindBy(id = "password_current")
    private WebElement currentPass;

    @FindBy(id = "password_1")
    private WebElement newPass;

    @FindBy(id = "password_2")
    private WebElement confirmPass;

    @FindBy(name = "save_account_details")
    private WebElement btnSave;

    public void updateAccount(String fn, String ln,
                              String curPass, String newPassword) {
        linkEdit.click();
        firstName.clear();
        firstName.sendKeys(fn);
        lastName.clear();
        lastName.sendKeys(ln);
        currentPass.sendKeys(curPass);
        newPass.sendKeys(newPassword);
        confirmPass.sendKeys(newPassword);
        btnSave.click();
    }
}
