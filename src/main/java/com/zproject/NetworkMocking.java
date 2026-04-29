package com.zproject;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.fetch.Fetch;
import org.openqa.selenium.devtools.v147.network.model.Request;
import org.openqa.selenium.devtools.v147.network.model.RequestId;

import java.util.Optional;

public class NetworkMocking {

    public static void main(String[] args) throws InterruptedException {


        ChromeDriver driver = new ChromeDriver();
        DevTools devTools = driver.getDevTools();
        devTools.createSession();
        devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));

        devTools.addListener(Fetch.requestPaused(), request -> {

            if (request.getRequest().getUrl().contains("shetty")){
                String newUrl = request.getRequest().getUrl().replace("=shetty", "=BadGuy" );
                devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(newUrl), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
            }
            else{
                devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(request.getRequest().getUrl()), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));

            }
        });

        driver.get("https://rahulshettyacademy.com/angularAppdemo/");
        driver.findElement(By.cssSelector("button[routerlink='/library']")).click();
        Thread.sleep(4000);
        driver.quit();
    }
}
