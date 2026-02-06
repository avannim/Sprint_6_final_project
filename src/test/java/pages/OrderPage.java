package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderPage {

    private WebDriver driver;
    //Заголовок Страницы заказа
    private By orderPageHeader = By.xpath("//div[contains(@class,'Order_Header')]");
    //Поля заказа
    private By orderInputs = By.xpath("//div[contains(@class, 'Input_InputContainer')]/input");
    //Поле "Когда привезти самокат"
    private By dateInput = By.xpath("//div[@class = 'react-datepicker__input-container']/input");
    //Поле с выпадающим списком станций метро
    private By metroStationsDropdown = By.xpath("//div[@class = 'select-search__value']/input");
    //Элементы выпадающего списка станций метро
    private By metroStationsDropdownItems = By.xpath("//ul[@class = 'select-search__options']//button");
    //Поле с выпадающим меню "Срок аренды"
    private By durationDropdown = By.xpath("//div[@class = 'Dropdown-control']//span");
    //Элементы выпадающего списка "Срок аренды"
    private By durationDropdownItems = By.xpath("//div[@class = 'Dropdown-option']");
    //Кнопки в форме заказа
    private By orderButtons = By.xpath("//div[contains(@class, 'Order_Content')]//button");


    public By getColorCheckBoxByText(String text) {
        return By.xpath(String.format("//label[@class = 'Checkbox_Label__3wxSf' and contains(text(), '%s')]/input", text));
    }


    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitOrderPageLoad(String headerName){
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe("https://qa-scooter.praktikum-services.ru/order"));
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until( driver -> (ExpectedConditions.textToBePresentInElement(driver.findElement(orderPageHeader), headerName)));
    }

    public void setOrderInput(String inputName, String text) {
        List<WebElement> metroStationsList = driver.findElements(orderInputs);
        boolean found = false;
        for (WebElement item : metroStationsList) {
            if (Objects.equals(item.getAttribute("placeholder"), inputName)){
                ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", item);
                item.sendKeys(text);
                found = true;
                break;
            }
        }
        assertTrue(found, String.format("Поле ввода \"%s\" не найдено на странице.", inputName));
    }

    public void setMetroStationInput(String metroStation) {
        driver.findElement(metroStationsDropdown).click();
        List<WebElement> metroStationsList = driver.findElements(metroStationsDropdownItems);
        boolean found = false;
        for (WebElement item : metroStationsList) {
            if (item.getText().equals(metroStation)){
                ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", item);
                item.click();
                found = true;
                break;
            }
        }
        assertTrue(found, String.format("Пункт выпадающего меню с текстом \"%s\" не найден.", metroStation));
    }

    public void clickOrderButton(String name) {
        List<WebElement> orderButtonsList = driver.findElements(orderButtons);
        boolean found = false;
        for (WebElement item : orderButtonsList) {
            if (item.getText().equals(name)){
                ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", item);
                item.click();
                found = true;
                break;
            }
        }
        assertTrue(found, String.format("Кнопка \"%s\" не найдена на форме заказа. Найдены кнопки:%n%s", name, orderButtonsList.stream().map(WebElement::getText).collect(Collectors.joining(",\n"))));
    }

    public void setDurationDropdownInput(String duration) {
        driver.findElement(durationDropdown).click();
        List<WebElement> durationDropdownList = driver.findElements(durationDropdownItems);
        boolean found = false;
        for (WebElement item : durationDropdownList) {
            if (item.getText().equals(duration)){
                ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", item);
                item.click();
                found = true;
                break;
            }
        }
        assertTrue(found, String.format("Пункт выпадающего меню с текстом \"%s\" не найден.", duration));
    }

    public void setColorCheckBox (String color) {
        driver.findElement(getColorCheckBoxByText(color)).click();
    }

    public void setStartDate(String date) {
        driver.findElement(dateInput).sendKeys(date);
    }

}
