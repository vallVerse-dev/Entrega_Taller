import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class cap_elementoE {

    public static void main(String[] args) throws IOException {
        String carpeta = "capturas_componentes";

        new File(carpeta).mkdirs();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            driver.get("https://automationexercise.com/products");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items")));

            WebElement tarjeta = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items .product-image-wrapper")));

            String ruta1 = capturarelemento(tarjeta, carpeta + "/tarjeta_producto.png");

            WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));

            String ruta2 = capturarelemento(campo, carpeta + "/campo_busqueda.png");

            File f1 = new File(ruta1);

            File f2 = new File(ruta2);

            System.out.println("Tarjeta ya creada: " + f1.exists() + " = " + f1.getName());
            System.out.println("Campo creado: " + f2.exists() + " =" + f2.getName());
            System.out.println("Carpeta: " + new File(carpeta).getAbsolutePath());

        } catch (Exception e) {
            System.out.println();
        } finally {
            driver.quit();
        }
    }

    private static String capturarelemento(WebElement elemento, String destino) throws IOException {File origen = elemento.getScreenshotAs(OutputType.FILE);File archivo = new File(destino);Files.copy(origen.toPath(), archivo.toPath(), StandardCopyOption.REPLACE_EXISTING);

        return archivo.getAbsolutePath();
    }
}
