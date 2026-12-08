import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class archivo_Log {

    public static void main(String[] args) {
        String carpeta = "registros";
        new File(carpeta).mkdirs();
        File log = new File(carpeta, "prueba_busqueda.log");

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(log, true)))) {
            registrar(out, fmt, "Inicio de la prueba");

            driver.get("https://automationexercise.com/products");

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items")));registrar(out, fmt, "Página de productos abierta");

            WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));campo.sendKeys("jean");

            registrar(out, fmt, "Término buscado: jean");

            wait.until(ExpectedConditions.elementToBeClickable(By.id("submit_search"))).click();wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items")));wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector(".features_items .title"), "Searched Products"));

            int resultados = driver.findElements(
                    By.cssSelector(".features_items .product-image-wrapper")).size();
            if (resultados > 0) {
                registrar(out, fmt, "Resultados encontrados: " + resultados);
            } else {
                registrar(out, fmt, "Validación fallida: no se encontraron resultados");
            }

            registrar(out, fmt, "Fin de la prueba");
            System.out.println("LOG generado: " + log.getAbsolutePath());

        } catch (Exception e) {
            System.out.println();
        } finally {
            driver.quit();
        }
    }

    private static void registrar(PrintWriter out, DateTimeFormatter fmt, String mensaje) {
        out.println(LocalDateTime.now().format(fmt) + " - " + mensaje);
        out.flush();
    }
}
