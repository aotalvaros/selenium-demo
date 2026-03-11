package com.grupo3.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {
    public static void main(String[] args) {
        // PASO 1: Preparación del binario en el File System de Ubuntu
        WebDriverManager.chromedriver().setup(); 

        // PASO 2: Apertura del Socket y Servidor Local (Puerto 9515)
        WebDriver driver = new ChromeDriver();

        try {
            // PASO 3: Primera petición HTTP POST (Navegación)
            driver.get("https://www.google.com");

            // PASO 4: Segunda petición HTTP POST (Búsqueda de elemento)
            WebElement searchBar = driver.findElement(By.name("q"));
            
            // PASO 5: Tercera petición HTTP POST (Envío de teclas)
            searchBar.sendKeys("Arquitectura Selenium");
            searchBar.submit();

            System.out.println("Flujo completado: " + driver.getTitle());

        } finally {
            // PASO 6: Cierre de la sesión y liberación de procesos en Ubuntu
            driver.quit();
        }
    }
}