package com.sd.testutils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshots {

    public static void capture(WebDriver driver, String filePath) {
    	
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
        FileHandler.copy(src, new File(filePath));
        }
        catch(IOException e)
        {
        	e.printStackTrace();
        }
    }
}
