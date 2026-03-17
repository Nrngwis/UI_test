package page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

// page_url = https://www.saucedemo.com/cart.html
public class CartPage {
    private SelenideElement cartQuantity = $("[data-test='item-quantity']");
    private final SelenideElement removeBackpack = $("[data-test= 'remove-sauce-labs-backpack']");


    public int getCartQuantity() {
        String cartQuantityString = cartQuantity.getText();
        return Integer.parseInt(cartQuantityString);
    }

    public void removeBackpackClick(){
        removeBackpack.click();
    }

    public SelenideElement getRemoveBackpack() {
        return removeBackpack;
    }
}