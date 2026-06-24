package com.virgingames.pages;

import com.virgingames.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class BlogPage extends Utility {
    private static final Logger log = LogManager.getLogger(BlogPage.class.getName());

    @CacheLookup
    @FindBy(xpath = "//h1[contains(text(),'Welcome to the Virgin Games Blog')]")
    WebElement welcomeText;


    public String verifyWelcomeText(){
        String message = getTextFromElement(welcomeText);
        log.info("Getting the welcome text : " + welcomeText.getText());
        return message;
    }
}
