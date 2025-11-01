package com.redbus;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RedBusAutomationAssignment {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");

        //I want to launch Chrome Browser
        WebDriver wd = new ChromeDriver(chromeOptions);

        //Visit RedBus website
        wd.get("https://www.redbus.in/");

        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));

        By sourceButtonLocator = By.xpath("//div[contains(@class,'inputAndSwapWrapper')]/div[contains(@class,'srcDestWrapper') and @role = 'button']");
//        WebElement sourceButton = wd.findElement(sourceButtonLocator);

        WebElement sourceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
        sourceElement.click();

//        Thread.sleep(4000);

        By searchSuggestionLocator = By.xpath("//div[contains(@class,'searchSuggestionWrapper')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionLocator));

        selectLocation(wd, wait, "Mumbai");//For Location
        selectLocation(wd, wait, "Pune");//To Location

        By searchButtonLocator = By.xpath("//button[contains(@class,'searchButtonWrapper')]");
        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
        searchButton.click();

        By primoBusButtonLocator = By.xpath("//div[contains(text(),'Primo Bus')]");
        WebElement primoBusButton = wait.until(ExpectedConditions.elementToBeClickable(primoBusButtonLocator));
        primoBusButton.click();

        By timeButtonLocator = By.xpath("//div[contains(text(),'18:00-24:00')]");
        WebElement timeButton = wait.until(ExpectedConditions.elementToBeClickable(timeButtonLocator));
        timeButton.click();

        By subtitleLocator = By.xpath("//span[contains(@class,'subtitle')]");
        WebElement subTitle = null;
        if(wait.until(ExpectedConditions.textToBePresentInElementLocated(subtitleLocator,"buses"))){
            subTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(subtitleLocator));
        }
        System.out.println(subTitle != null ? subTitle.getText() : null);

        By tuppleWrapperLocator = By.xpath("//li[contains(@class,'tupleWrapper')]");
        By busesNameLocator = By.xpath(".//div[contains(@class,'travelsName')]");
//        List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
//        System.out.println("Total Number of Buses : " + rowList.size());
//        for(WebElement row : rowList){
//            System.out.println(row.findElement(busesNameLocator).getText());
//        }

        //How to Scroll in Selenium WebDriver
        JavascriptExecutor js = (JavascriptExecutor) wd;
//        js.executeScript("arguments[0].scrollIntoView({behavior : 'smooth'})",rowList.get(rowList.size() - 3));
        Thread.sleep(5000);
//        List<WebElement> newRowList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tuppleWrapperLocator, rowList.size()));
//        System.out.println("Total Number of Buses : " + newRowList.size());

        while(true){//Lazy Loading
            List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
            List<WebElement> endOfList = wd.findElements(By.xpath("//span[contains(text(),'End of list')]"));

            if(! endOfList.isEmpty()){
                break;
            }

            js.executeScript("arguments[0].scrollIntoView({behavior : 'smooth'})",rowList.get(rowList.size() - 3));
        }

        List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
        for ( WebElement row : rowList){
            String busName = row.findElement(busesNameLocator).getText();
            System.out.println(busName);
        }
        System.out.println("Total Number of Buses with Primo and Evening Filter : " + rowList.size());
    }

    private static void selectLocation(WebDriver wd, WebDriverWait wait,String locationData) {
        WebElement searchTextBoxElement = wd.switchTo().activeElement();
        searchTextBoxElement.sendKeys(locationData);

        By searchCategoryLocator = By.xpath("//div[contains(@class,'searchCategory')]");
//        List<WebElement> searchList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchCategoryLocator));
        /*Since 1 element is already there we won't be able to use this so hence using the downward function */

        List<WebElement> searchList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator,1));
        System.out.println(searchList.size());

        WebElement locationSearchResult = searchList.getFirst();
        //Chaining Of Elements
        By locationNameLocator = By.xpath(".//div[contains(@class,'listHeader')]");
        List<WebElement> locationList = locationSearchResult.findElements(locationNameLocator);
        System.out.println(locationList.size());

        for( WebElement location : locationList){
            System.out.println(location.getText());
            String locationName = location.getText();

            if(locationName.equalsIgnoreCase(locationData)){
                location.click();
                break;
            }
        }
    }
}
