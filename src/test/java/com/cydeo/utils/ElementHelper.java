package com.cydeo.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;

public class ElementHelper {


    private static JsonNode rootNode;

    static  {
        ObjectMapper mapper = new ObjectMapper();
        try {
            rootNode = mapper.readTree(new File(ConfigurationReader.get("path_of_elements")));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load JSON file: " + ConfigurationReader.get("path_of_elements"), e);
        }
    }

    public static WebElement getElement(String page, String elementName) {
        JsonNode elementNode = rootNode.path(page).path(elementName);

        if (elementNode.isMissingNode()) {
            throw new RuntimeException("Element not found: " + page + " -> " + elementName);
        }

        String type = elementNode.get("type").asText();
        String value = elementNode.get("value").asText();

        By by = getBy(type, value);
        return Driver.getDriver().findElement(by);
    }

    private static By getBy(String type, String value) {
        LocatorType locatorType = LocatorType.fromString(type);

        switch (locatorType) {
            case ID:
                return By.id(value);
            case NAME:
                return By.name(value);
            case XPATH:
                return By.xpath(value);
            case CSS:
                return By.cssSelector(value);
            case CLASS_NAME:
                return By.className(value);
            case TAG_NAME:
                return By.tagName(value);
            case LINK_TEXT:
                return By.linkText(value);
            case PARTIAL_LINK_TEXT:
                return By.partialLinkText(value);
            default:
                throw new IllegalArgumentException("Invalid locator type: " + type);
        }
    }
}