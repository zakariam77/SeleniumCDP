package com.zproject;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v145.fetch.Fetch;

import java.util.Base64;
import java.util.Optional;

public class BlockNetworkRequests {

    public static void main(String[] args) {

        ChromeDriver driver = new ChromeDriver();

        DevTools devTools = driver.getDevTools();
        devTools.createSession();

        //devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));

        //Optional<List<BlockPattern>> blockedUrls = Optional.of(Arrays.asList(new BlockPattern("*://*/*.webp", true)));

        //devTools.send(Network.setBlockedURLs(blockedUrls, Optional.empty()));


        // better way

        devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));
        devTools.addListener(Fetch.requestPaused(), request -> {
            String url = request.getRequest().getUrl();

            if(url.endsWith(".webp") || url.endsWith(".png") || url.endsWith(".jpg")){
                Fetch.fulfillRequest(
                        request.getRequestId(),
                        200,
                        request.getResponseHeaders(),
                        Optional.of(Base64.getEncoder().encodeToString(new byte[]{})),
                        Optional.empty(),
                        Optional.empty()
                );
            }
            else {
                devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
            }

        });

        driver.get("https://celebsarea.com");


    }
}
