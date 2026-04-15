package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello Maven Jenkins Project");
        System.out.println("Build Number: " + System.getenv("BUILD_NUMBER"));
        System.out.println("Build Time: " + new java.util.Date());
        System.out.println("Java Version: " + System.getProperty("java.version"));
    }
}