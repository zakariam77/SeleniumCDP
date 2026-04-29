package com.zproject;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v146.network.Network;
import org.openqa.selenium.devtools.v146.network.model.Request;
import org.openqa.selenium.devtools.v146.network.model.Response;

import java.util.Optional;

public class LogNetworkActivity
{
    public static void main( String[] args ) {
        
        ChromeOptions options = new ChromeOptions();

        ChromeDriver driver = new ChromeDriver(options);
        DevTools devTools = driver.getDevTools();
        devTools.createSession();
        //log file
        devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));

        devTools.addListener(Network.requestWillBeSent(), request ->
        {
            Request req = request.getRequest();
            System.out.println(req.getUrl());
        });

        // event will get fired
        devTools.addListener(Network.responseReceived(), response -> {
            Response res = response.getResponse();
            if(res.getStatus().toString().startsWith("4")){
                System.out.println(res.getUrl());
                System.out.println(res.getStatus());
            }

        });



        driver.get("https://rahulshettyacademy.com/angularAppdemo/");
        driver.findElement(By.cssSelector("button[routerlink='/library']")).click();
        driver.quit();
    }
}
