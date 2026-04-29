package com.zproject;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v145.emulation.Emulation;

import java.io.IOException;
import java.net.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SetGeolocation
{
    public static void main( String[] args ) {

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.geolocation", 1);

        options.setExperimentalOption("prefs", prefs);

        ChromeDriver driver = new ChromeDriver(options);
        DevTools devTools = driver.getDevTools();
        devTools.createSession();
        Map<String, Object>  params = new HashMap<>();
        params.put("latitude", 40.7128);
        params.put("longitude", -74.0060);
        params.put("accuracy", 1);

        driver.executeCdpCommand("Emulation.setGeolocationOverride", params);

        driver.get("https://mylocation.org/");
    }
}
