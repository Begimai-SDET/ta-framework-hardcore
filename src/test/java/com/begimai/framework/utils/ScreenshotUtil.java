package com.begimai.framework.utils;

import com.begimai.framework.core.driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.*;

public class ScreenshotUtil {

    public static File takeScreenshot(String name) {
        try {
            WebDriver driver = DriverManager.getDriver();
            if (driver == null) return null;

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            Path dir = Paths.get("screenshots");
            Files.createDirectories(dir);

            String fileName = name + "_" + System.currentTimeMillis() + ".png";
            Path dst = dir.resolve(fileName);

            Files.copy(src.toPath(), dst, StandardCopyOption.REPLACE_EXISTING);

            return dst.toFile();
        } catch (Exception e) {
            throw new RuntimeException("Failed to take screenshot: " + e.getMessage(), e);
        }
    }
}
