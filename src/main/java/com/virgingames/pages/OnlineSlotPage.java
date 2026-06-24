package com.virgingames.pages;

import com.virgingames.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;


public class OnlineSlotPage extends Utility {
    private static final Logger log = LogManager.getLogger(OnlineSlotPage.class.getName());

    public String getTheCurrentUrl() {
        log.info("Getting the Online slot link  : " + driver.getCurrentUrl());
        return driver.getCurrentUrl();
    }
}
