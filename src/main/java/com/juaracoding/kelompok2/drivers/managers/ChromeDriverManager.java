package com.juaracoding.kelompok2.drivers.managers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeDriverManager {
    public static WebDriver make() {
        ChromeOptions options = new ChromeOptions();
        // Chrome's leaked-password popup covers the page when demo accounts log in
        options.setExperimentalOption("prefs", java.util.Map.of("profile.password_manager_leak_detection", false));
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new", "--window-size=1440,900");
        }
        options.addArguments("--start-maximized");
        return new ChromeDriver(options);
    }
}
