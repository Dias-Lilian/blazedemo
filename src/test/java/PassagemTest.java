//1 - bibliotecas/ imports
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import javax.xml.xpath.XPathExpression;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver; // biblioteca principal do Selenium
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By.ByCssSelector;
import org.openqa.selenium.By.ByName;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.chrome.ChromeDriver; //biblioteca do ChromeDriver (pe�a que fica entre o Selenium e o navegador)

import io.github.bonigarcia.wdm.WebDriverManager;


//2 - classes/ eh o assunto
public class PassagemTest {
	//2.1 - Atributos
	private WebDriver driver; // objeto do Selenium
	//2.2 - Funções e Métodos

	// Antes do Teste
	@BeforeEach
	public void iniciar() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(); //driver recebe um novo bicho (tipo de navegador); instanciar o objeto do Selenium como ChromeDriver (recebeu o sopro da vida)
		driver.manage().window().maximize();// maximiza a janela do browser
	}

	// Depois do Teste
	@AfterEach
	public void finalizar() {
		driver.quit(); // destrói o objeto do Selenium (morte do Selenium)
	}

	// O Teste em si
	@Test
	public void comprarPassagem() throws InterruptedException {
		driver.get ("https://www.blazedemo.com"); //abre o site Blazedemo
		// selecione Origem, Destino e aperta o botão "Find Flights"

		//Combo Origem
		driver.findElement(By.name("fromPort")).click(); // clica no Combo
		{
			WebElement dropdown = driver.findElement(By.name("fromPort"));
			dropdown.findElement(By.xpath("//option[. = 'São Paolo']")).click();
		}

		//Combo Destino
		{
			WebElement dropdown = driver.findElement(By.name("toPort"));
			dropdown.click(); //clica no Combo Destino
			dropdown.findElement(By.xpath("//option[. = 'Cairo']")).click();
		}

		// Clicar no botão Find Flights
		driver.findElement(By.cssSelector("input.btn.btn-primary")).click();

		// Transição de página

		// Verifica se foi realizado o login e a pesquisa dos voos
		assertEquals("Flights from São Paolo to Cairo:",driver.findElement(By.cssSelector("h3")).getText());

		// Clicar no Botão do voo desejado
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//table[@class='table']//input[@type='submit' and @value='Choose This Flight'])[1]")).click();
		
		//Verifica se está na pagina de Compras
		assertEquals("Your flight from TLV to SFO has been reserved.",driver.findElement(By.cssSelector("h2")).getText());

	} // Final do comprarPassagem


} // Final da classe PassagemTest
