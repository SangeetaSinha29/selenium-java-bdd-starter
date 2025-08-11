
package com.example.core;

public class ConfigReader {
    public static String getBaseUrl(){
        String url = System.getProperty("baseUrl", "https://www.google.com");
        return url;
    }
}
