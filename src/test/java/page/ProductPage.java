package page;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ElementsCollection;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;

// page_url = https://www.saucedemo.com/inventory-item.html?id=4
public class ProductPage {
    private final SelenideElement backpackImgInventory = $("[data-test='inventory-item-sauce-labs-backpack-img']");
    private final SelenideElement backpackImg = $("[data-test='item-sauce-labs-backpack-img']");

    public SelenideElement getBackpackImg() {
        return backpackImg;
    }

    public SelenideElement getBackpackImgInventory() {
        return backpackImgInventory;
    }
}