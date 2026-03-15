package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PageShop extends BasePage {

    public PageShop(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "Shop")
    private WebElement shop;

    @FindBy(xpath = "//li[1]//a[2]")
    private WebElement addToBasket;

    @FindBy(linkText = "View Basket")
    private WebElement viewBasket;

    public void addFirstProduct() {
        shop.click();
        addToBasket.click();
        viewBasket.click();
    }
}
