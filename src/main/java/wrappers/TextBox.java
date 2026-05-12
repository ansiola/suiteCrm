package wrappers;

import org.openqa.selenium.WebElement;

public class TextBox {
    private WebElement element;

    public TextBox(WebElement element) {
        this.element = element;
    }

    public void enterText(String text) {
        element.clear();
        element.sendKeys(text);
    }

    public String getText() {
        return element.getText();
    }

    public void clear() {
        element.clear();
    }

    public boolean isDisplayed() {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void click() {
        element.click();
    }
}