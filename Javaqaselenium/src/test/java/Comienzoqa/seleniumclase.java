package Comienzoqa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class seleniumclase {

    public static void main (String[] args) {

        //Crear webdriver de chrome e iniiar navegador
        //WebDriver driver = new ChromeDriver();
        WebDriver driverforms = new ChromeDriver();
        //links driver para la automatizada
        //driver.navigate().to("https://authenticationtest.com/");
        driverforms.navigate().to("https://forms.gle/6WEWWmRfhtEd2Sep8");

        //Logearse(driver);
        llenarformulario(driverforms);
    }
    
//Esta funcion lo que hace es simplemente logearse en una pagina web
    public static void Logearse (WebDriver driver){
        //boton ejercicio click a el boton para ir al formulario de login
        By localizarbtnlogin = By.linkText("Simple Form Auth");
        //pasar el texto localizado a el webdriver
        WebElement elemento = driver.findElement(localizarbtnlogin);
        //hacer el clik
        elemento.click();

        //llenar formulario usuario
        By txtusuario= By.name("email");
        WebElement txtemail = driver.findElement(txtusuario);
        txtemail.sendKeys("simpleForm@authenticationtest.com");

        //llenar formulario contraseña
        By txtcontra= By.name("password");
        WebElement txtcontras = driver.findElement(txtcontra);
        txtcontras.sendKeys("pa$$w0rd");

        //hacer click e el boton login
        By btnlogin= By.cssSelector(".btn.btn-lg.btn-primary.float-right");
        WebElement btnloginclick = driver.findElement(btnlogin);
        btnloginclick.click();

    }
    //Esta funcion lo que hace es hacer una breve validacion de que los componenets de la pantalla concuerden
    public static void llenarformulario (WebDriver driver){
        //para encontrar los xpath de los elementos de pantalla: $x("//div[text()='texto tal cual aparece en la web']")
        By rbpishing= By.xpath("//div[text()='Generalidades phishing']");
        By txtdesc= By.xpath("//div[text()='A continuación responda las siguientes preguntas y sea honesto(a) con sus respuestas:']");
        WebElement rbpishingd = driver.findElement(rbpishing);
        WebElement textdescd = driver.findElement(txtdesc);
        if (rbpishingd.isDisplayed()||textdescd.isDisplayed()){
            System.out.println("titulo Generalidades y descripcion encontradas!"+rbpishingd+textdescd);
        } else {
            System.out.println("Hubo un error con el titulo y descripcion, no coinciden los textos");
        }
        //para poder localizar imagenes se puede uttilizar: (By.xpath("//img[@alt='imagen']")), 
        //para links href By.xpath("//a[text()='Iniciar sesión']")
        //para iamgenes 
    }
}
