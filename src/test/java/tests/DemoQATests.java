
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoQATests {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Запуск Chrome, можно добавить опции если надо
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        String baseUrl = "https://demoqa.com/login";
        driver.get(baseUrl);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Задание 2. Логин с несуществующим UserName
    @Test
    public void loginWithNonExistentUsername() {
        driver.findElement(By.id("userName")).sendKeys("nonexistentuser123");
        driver.findElement(By.id("password")).sendKeys("anyPassword123!");
        driver.findElement(By.id("login")).click();

        // Ждем появления ошибки (id="name" - сообщение об ошибке)
        String errorText = driver.findElement(By.id("name")).getText();

        Assert.assertTrue(errorText.contains("Invalid username") || errorText.contains("Invalid credentials"),
                "Ожидается сообщение об ошибке входа для несуществующего пользователя");
    }

    // Задание 3. Логин с существующим UserName, но некорректным паролем
    @Test
    public void loginWithWrongPassword() {

        String validUsername = "Fhkl;l,m";
        String invalidPassword = "wrongPassword!";

        driver.findElement(By.id("userName")).sendKeys(validUsername);
        driver.findElement(By.id("password")).sendKeys(invalidPassword);
        driver.findElement(By.id("login")).click();

        String errorText = driver.findElement(By.id("name")).getText();

        Assert.assertTrue(errorText.contains("Invalid password") || errorText.contains("Invalid credentials"),
                "Ожидается сообщение об ошибке входа при неверном пароле");
    }
}




