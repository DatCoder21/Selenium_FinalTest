package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PageAccountDetail extends BasePage {

    public PageAccountDetail(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "account_first_name")
    private WebElement firstName;

    @FindBy(id = "account_last_name")
    private WebElement lastName;

    public String getFirstName() {
        return firstName.getAttribute("value");
    }

    public String getLastName() {
        return lastName.getAttribute("value");
    }
}
