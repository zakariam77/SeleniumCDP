package com.zproject;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.fetch.Fetch;
import org.openqa.selenium.devtools.v147.fetch.model.RequestPattern;
import org.openqa.selenium.devtools.v147.network.model.ErrorReason;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FailNetwokRequests {


    public static void main(String[] args) throws InterruptedException {


        ChromeDriver driver = new ChromeDriver();
        DevTools devTools = driver.getDevTools();
        devTools.createSession();

        // Constructing the request Pattern needed in Fetch.enable constructor

        Optional<List<RequestPattern>> requestPatterns = Optional.of(Arrays.asList(new RequestPattern(Optional.of("*GetBook*"), Optional.empty(), Optional.empty())));

        //

        devTools.send(Fetch.enable(requestPatterns, Optional.empty()));

        devTools.addListener(Fetch.requestPaused(), request -> {
            devTools.send(Fetch.failRequest(request.getRequestId(), ErrorReason.BLOCKEDBYCLIENT));

        });

        driver.get("https://rahulshettyacademy.com/angularAppdemo/");
        driver.findElement(By.cssSelector("button[routerlink='/library']")).click();
        Thread.sleep(4000);
        driver.quit();
    }
}
