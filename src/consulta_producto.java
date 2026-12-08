
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;

public class consulta_producto {

    public static void main(String[] args) throws IOException {
        String carpeta = "evidencias_consulta";

        new File(carpeta).mkdirs();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

            String ruta1 = captura(driver, carpeta + "/1_catalogo.png");
            System.out.println("Captura 1: " + ruta1);


            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[onclick=\"byCat('phone')\"]"))).click();wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid .card-title a")));

            List<WebElement> productos = driver.findElements(By.cssSelector("#tbodyid .card-title a"));

            WebElement elegido = null;

            for (WebElement p : productos) {
                if (!p.getText().toLowerCase().contains("samsung galaxy s6")) {
                    elegido = p;

                    break;
                }
            }
            if (elegido == null) throw new NoSuchElementException("No hay producto distinto a Samsung Galaxy S6");

            String nombre = elegido.getText();
            elegido.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.name")));
            String ruta2 = captura(driver, carpeta + "/2_detalle.png");
            System.out.println("Producto: " + nombre);
            System.out.println("Captura 2: " + ruta2);

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[onclick^='addToCart']"))).click();
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid tr")));

            String ruta3 = captura(driver, carpeta + "/3_carrito.png");
            System.out.println("Captura 3: " + ruta3);
            System.out.println("Carpeta: " + new File(carpeta).getAbsolutePath());

        } catch (Exception e) {
            System.out.println();
        } finally {
            driver.quit();
        }
    }

    private static String captura(WebDriver driver, String destino) throws IOException {File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);File archivo = new File(destino);Files.copy(origen.toPath(), archivo.toPath(), StandardCopyOption.REPLACE_EXISTING);

        return archivo.getAbsolutePath();
    }
}
