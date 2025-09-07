package com.automationexcercise.drivers;

import com.automationexcercise.utils.PropertiesUtils;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Objects;

public class BrowserFactory {
    private BrowserFactory() {
        // Private constructor to prevent instantiation
    }

    public static WebDriver getBrowser(String browserName) {
        return switch (browserName.toLowerCase()) {
            case "chrome" -> new ChromeDriver(getChromeOptions());
            case "firefox" -> new FirefoxDriver(getFirefoxOptions());
            default -> new EdgeDriver(getEdgeOptions());
        };
    }

    private static ChromeOptions getChromeOptions() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--disable-notifications");
        chromeOptions.addArguments("--disable-infobars");
        chromeOptions.addArguments("--disable-popup-blocking");
        chromeOptions.addArguments("--disable-default-apps");
        chromeOptions.addArguments("--disable-domain-reliability");
        chromeOptions.addArguments("--disable-hang-monitor");
        chromeOptions.addArguments("--disable-prompt-on-repost");
        chromeOptions.addArguments("--disable-extensions");
        chromeOptions.addArguments("--no-sandbox");
        chromeOptions.addArguments("--disable-dev-shm-usage");
        chromeOptions.addArguments("--remote-allow-origins=*");
        if (Objects.equals(PropertiesUtils.getProperty("executionType"), "headless")) {
            chromeOptions.addArguments("--headless=new");
        }
        chromeOptions.setAcceptInsecureCerts(true);
        return chromeOptions;
    }

    private static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        firefoxOptions.addArguments("--start-maximized");
        firefoxOptions.addArguments("--disable-notifications");
        firefoxOptions.addArguments("--disable-infobars");
        firefoxOptions.addArguments("--disable-popup-blocking");
        firefoxOptions.addArguments("--disable-default-apps");
        firefoxOptions.addArguments("--disable-domain-reliability");
        firefoxOptions.addArguments("--disable-hang-monitor");
        firefoxOptions.addArguments("--disable-prompt-on-repost");
        firefoxOptions.addArguments("--disable-extensions");
        firefoxOptions.addArguments("--no-sandbox");
        firefoxOptions.addArguments("--disable-dev-shm-usage");
        firefoxOptions.addArguments("--remote-allow-origins=*");
        if (Objects.equals(PropertiesUtils.getProperty("executionType"), "headless")) {
            firefoxOptions.addArguments("--headless=new");
        }
        firefoxOptions.setAcceptInsecureCerts(true);
        return firefoxOptions;
    }

    private static EdgeOptions getEdgeOptions() {
        EdgeOptions edgeOptions = new EdgeOptions();
        edgeOptions.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        edgeOptions.addArguments("--start-maximized");
        edgeOptions.addArguments("--disable-notifications");
        edgeOptions.addArguments("--disable-infobars");
        edgeOptions.addArguments("--disable-popup-blocking");
        edgeOptions.addArguments("--disable-default-apps");
        edgeOptions.addArguments("--disable-domain-reliability");
        edgeOptions.addArguments("--disable-hang-monitor");
        edgeOptions.addArguments("--disable-prompt-on-repost");
        edgeOptions.addArguments("--disable-extensions");
        edgeOptions.addArguments("--no-sandbox");
        edgeOptions.addArguments("--disable-dev-shm-usage");
        edgeOptions.addArguments("--remote-allow-origins=*");
        if (Objects.equals(PropertiesUtils.getProperty("executionType"), "headless")) {
            edgeOptions.addArguments("--headless=new");
        }
        edgeOptions.setAcceptInsecureCerts(true);
        return edgeOptions;
    }
}
