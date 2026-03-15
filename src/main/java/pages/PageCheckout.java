package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PageCheckout extends BasePage {

    public PageCheckout(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "billing_first_name")
    private WebElement firstName;

    @FindBy(id = "billing_last_name")
    private WebElement lastName;

    @FindBy(id = "billing_email")
    private WebElement email;

    @FindBy(id = "billing_phone")
    private WebElement phone;

    @FindBy(id = "billing_address_1")
    private WebElement address;

    @FindBy(id = "billing_city")
    private WebElement city;

    @FindBy(id = "payment_method_cod")
    private WebElement cod;

    @FindBy(id = "place_order")
    private WebElement placeOrder;

    @FindBy(css = ".woocommerce-thankyou-order-received")
    private WebElement result;

    public void placeOrderCOD(String fn, String ln, String mail,
                              String phoneNo, String addr, String cityName) {
        firstName.sendKeys(fn);
        lastName.sendKeys(ln);
        email.sendKeys(mail);
        phone.sendKeys(phoneNo);
        address.sendKeys(addr);
        city.sendKeys(cityName);
        cod.click();
        placeOrder.click();
    }

    public String getResult() {
        return result.getText();
    }
}
