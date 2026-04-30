package com.zproject;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v145.network.Network;

import java.net.URI;
import java.util.Optional;
import java.util.function.Predicate;

public class BasicAuthentication {


    public static void main(String[] args) {


        ChromeDriver driver = new ChromeDriver();
        DevTools devTools = driver.getDevTools();


        devTools.createSession();
        devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));

        Predicate<URI> myPredicate = p -> p.getHost().contains("httpbin.org");
        ((HasAuthentication) driver).register(myPredicate, UsernameAndPassword.of("foo", "bar"));
        

        driver.get("http://httpbin.org/basic-auth/foo/bar");


    }
}
