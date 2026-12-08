import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class evidencias_Fecha_Hora {

    public static void main(String[] args) throws IOException {
        String carpeta = "evidencias_fecha";
        new File(carpeta).mkdirs();

        String marca = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

            String nombre1 = carpeta + "/inicio_" + marca + ".png";
            String ruta1 = captura(driver, nombre1);

            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#tbodyid .card-title a"))).click();wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.name")));

            String nombre2 = carpeta + "/detalle_" + marca + ".png";
            String ruta2 = captura(driver, nombre2);

            System.out.println("Fecha/Hora:" + marca);
            System.out.println("Archivo 1:" + new File(ruta1).getAbsolutePath());
            System.out.println("Archivo 2:" + new File(ruta2).getAbsolutePath());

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