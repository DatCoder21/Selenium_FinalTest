package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PageBasket extends BasePage {

    public PageBasket(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "Proceed to Checkout")
    private WebElement checkout;

    @FindBy(xpath = "//a[@class='remove']")
    private WebElement remove;

    @FindBy(css = ".cart-empty")
    private WebElement emptyMsg;

    @FindBy(css = ".woocommerce-message")
    private WebElement removeMsg;

    public void proceedCheckout() {
        checkout.click();
    }

    public void removeProduct() {
        remove.click();
    }

    public String getEmptyMessage() {
        return emptyMsg.getText();
    }

    public String getRemoveMessage() {
        return removeMsg.getText();
    }
}
