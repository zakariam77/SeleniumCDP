package com.zproject;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import java.util.HashMap;
import java.util.Map;

public class SetDeviceMetrics
{
    public static void main( String[] args )
    {
        ChromeDriver driver = new ChromeDriver();

        DevTools devTools = driver.getDevTools();
    /*
        devTools.createSession();
        devTools.send(Emulation.setDeviceMetricsOverride(400, 950, 50, true, Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),Optional.empty(), Optional.empty()));

     */

    // send command manually
        devTools.createSession();
        Map params = new HashMap();
        params.put("width", 400);
        params.put("height", 1000);
        params.put("deviceScaleFactor", 50);
        params.put("mobile", true);
        driver.executeCdpCommand("Emulation.setDeviceMetricsOverride", params);

        driver.get("https://celebsarea.com");
    }
}
