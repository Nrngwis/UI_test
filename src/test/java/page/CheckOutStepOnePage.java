package page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class CheckOutStepOnePage {
    private final SelenideElement checkoutButton = $("[data-test='checkout']");
    private SelenideElement firstName = $("[data-test='firstName']");
    private SelenideElement lastName = $("[data-test='lastName']");
    private SelenideElement postalCode = $("[data-test='postalCode']");
    private final SelenideElement continueButton = $("[data-test='continue']");
    private final SelenideElement finishButton = $("[data-test='finish']");
    private final SelenideElement checkoutCompleteContainer = $("[data-test='checkout-complete-container']");

    public void setOrderData() {
        firstName.setValue("Dany");
        lastName.setValue("Wingman");
        postalCode.setValue("456652");
    }



    public SelenideElement getCheckoutButton(){
        return checkoutButton;
    }

    public SelenideElement getContinueButton() {
        return continueButton;
    }

    public SelenideElement getCheckoutCompleteContainer() {
        return checkoutCompleteContainer;
    }

    public SelenideElement getFinishButton() {
        return finishButton;
    }

}
