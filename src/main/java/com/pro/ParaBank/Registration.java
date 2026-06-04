package com.pro.ParaBank;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Registration {

	
	public static void main(String args[]) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		 driver.get("https://parabank.parasoft.com/parabank");
			WebDriverWait wait  = new WebDriverWait(driver, Duration.ofSeconds(50));
			
			
			//1.Registration

			//Valid input data

			WebElement register = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Register']")));
			register.click();
			WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"rightPanel\"]/h1")));
			System.out.println("Registration page with title: "+title.getText());
			driver.findElement(By.xpath("//*[@id=\"customer.firstName\"]")).sendKeys("susan1");
			driver.findElement(By.xpath("//*[@id=\"customer.lastName\"]")).sendKeys("john1");
			driver.findElement(By.xpath("//*[@id=\"customer.address.street\"]")).sendKeys("address12");
			driver.findElement(By.xpath("//*[@id=\"customer.address.city\"]")).sendKeys("city12");
			driver.findElement(By.xpath("//*[@id=\"customer.address.state\"]")).sendKeys("state12");
			driver.findElement(By.xpath("//*[@id=\"customer.address.zipCode\"]")).sendKeys("683572");
			driver.findElement(By.id("customer.phoneNumber")).sendKeys("123456789");
			driver.findElement(By.xpath("//*[@id=\"customer.ssn\"]")).sendKeys("SSN1234");
			driver.findElement(By.xpath("//*[@id=\"customer.username\"]")).sendKeys("susan123#");
			driver.findElement(By.xpath("//*[@id=\"customer.password\"]")).sendKeys("susan123#");
			driver.findElement(By.xpath("//*[@id=\"repeatedPassword\"]")).sendKeys("susan123#");
			driver.findElement(By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input")).click();
			WebElement successmessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"rightPanel\"]/p")));
			System.out.println("successfully Registared with message: "+successmessage.getText());
			driver.findElement(By.xpath("//*[@id=\"leftPanel\"]/ul/li[8]/a")).click();



//				Empty fields

			System.out.println("Checking with empty fields");
			WebElement register1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Register']")));
			register1.click();
			WebElement title1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"rightPanel\"]/h1")));
			System.out.println("Registration page with title: "+title1.getText());	
			WebElement registerbutton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input")));
			registerbutton.click();
			List<WebElement> errormessage = driver.findElements(By.className("error"));
			System.out.println("Total error messages on the page: "+errormessage.size());
			 for(WebElement x : errormessage) {
			    	System.out.println(x.getText());
			    	x.click();
			    }
			 
			 //Already registered username
			 
				System.out.println("Checking with already registered username"); 
			    WebElement register2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Register']")));
				register2.click();
				WebElement title2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"rightPanel\"]/h1")));
				System.out.println("Registration page with title: "+title2.getText());		
			    driver.findElement(By.xpath("//*[@id=\"customer.firstName\"]")).sendKeys("susan");
				driver.findElement(By.xpath("//*[@id=\"customer.lastName\"]")).sendKeys("john");
				driver.findElement(By.xpath("//*[@id=\"customer.address.street\"]")).sendKeys("address1");
				driver.findElement(By.xpath("//*[@id=\"customer.address.city\"]")).sendKeys("city1");
				driver.findElement(By.xpath("//*[@id=\"customer.address.state\"]")).sendKeys("state1");
				driver.findElement(By.xpath("//*[@id=\"customer.address.zipCode\"]")).sendKeys("683572");
				driver.findElement(By.id("customer.phoneNumber")).sendKeys("123456789");
				driver.findElement(By.xpath("//*[@id=\"customer.ssn\"]")).sendKeys("SSN1234");
				WebElement username = driver.findElement(By.xpath("//*[@id=\"customer.username\"]"));
				username.sendKeys("susanj1234");
				driver.findElement(By.xpath("//*[@id=\"customer.password\"]")).sendKeys("susanj1234");
				driver.findElement(By.xpath("//*[@id=\"repeatedPassword\"]")).sendKeys("susanj1234");
				WebElement registerbutton1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input")));
				registerbutton1.click();
				WebElement Alreadymessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.username.errors")));
				String Actualmessage = Alreadymessage.getText();
				
				if(Actualmessage.equals("This username already exists.")) {
					System.out.println("Existing username message is show: "+ Actualmessage);
			}
			
			
			//2. Login
			WebElement loginusername = driver.findElement(By.xpath("//*[@id=\"loginPanel\"]/form/div[1]/input"));
			loginusername.clear();
			loginusername.sendKeys("wert");
			Thread.sleep(1000);
			WebElement password = driver.findElement(By.cssSelector("#loginPanel > form > div:nth-child(4) > input"));
			password.clear();
			password.sendKeys("123");
			String actualpass = password.getAttribute("value");
			Thread.sleep(1000);
			WebElement loginbutton = driver.findElement(By.xpath("//*[@id=\"loginPanel\"]/form/div[3]/input"));
			loginbutton.click();
			Thread.sleep(1000);
			
			//invalid password
			if(!actualpass.equals("123")) {
			WebElement wrongpass = driver.findElement(By.xpath("//*[@id=\"rightPanel\"]/p"));
			System.out.println(wrongpass.getText());	
			
			//empty password
			}else if(actualpass.equals("")) {
				WebElement empty = driver.findElement(By.xpath("//*[@id=\"rightPanel\"]/p"));
				System.out.println(empty.getText());
				
            //Valid credentials		
			}else {					
				
						
			String actualURL = driver.getCurrentUrl();
			System.out.println("Login Successfull with URL: "+ actualURL);
			
			}	
			
			//3. Fund Transfer
			driver.findElement(By.xpath("//*[@id=\"leftPanel\"]/ul/li[3]/a")).click();
			WebElement transfertitle = driver.findElement(By.xpath("//*[@id=\"showForm\"]/h1"));
			System.out.println("Transfer page opened with title: "+transfertitle.getText());
			driver.findElement(By.xpath("//*[@id=\"amount\"]")).sendKeys("200");
			System.out.println("Amount successfully entered");
			
				
					
			//WebElement fromaccnt = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"fromAccountId\"]")));
		   // Select select1 = new Select(fromaccnt);
	       //select1.selectByVisibleText("24888");
			//System.out.println("From account selected");
			
			
			//WebElement toaccnt =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"toAccountId\"]")));
			//Select select2 = new Select(toaccnt);
			//select2.selectByVisibleText("24888");
			//System.out.println("TO account selected");
			
			driver.findElement(By.xpath("//*[@id=\"transferForm\"]/div[2]/input")).click();
			System.out.println("Success button click");
			
			driver.findElement(By.xpath("//*[@id=\"showResult\"]/h1"));
			System.out.println("Money transfer successful with message shown");
			
			
			//4. Bill Pay
			System.out.println("Bill payment");
			driver.findElement(By.xpath("//*[@id=\"leftPanel\"]/ul/li[4]/a")).click();
			WebElement billtitle = driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/h1"));
			System.out.println("Bill payment page opens with title: "+billtitle.getText());
			
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[1]/td[2]/input")).sendKeys("susan");
			System.out.println("payee name");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[2]/td[2]/input")).sendKeys("address1");
			System.out.println("address given");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[3]/td[2]/input")).sendKeys("city1");
			System.out.println("city given");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[4]/td[2]/input")).sendKeys("state1");
			System.out.println("state given");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[5]/td[2]/input")).sendKeys("zip123");
			System.out.println("zipcode given");
			driver.findElement(By.name("payee.phoneNumber")).sendKeys("123456789");
			System.out.println("phone given");
			WebElement acntnumber = driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[8]/td[2]/input"));
			acntnumber.sendKeys("12345");
			System.out.println("account number given");
			WebElement confirm = driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[9]/td[2]/input"));
			confirm.sendKeys("12345");
			System.out.println("confirm account number given");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[11]/td[2]/input")).sendKeys("100");
			System.out.println("amount given");
			WebElement fromaccount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[13]/td[2]/select")));
			Select select3 = new Select(fromaccount);
			select3.selectByVisibleText("24888");
			System.out.println("from account selected from the list");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[14]/td[2]/input")).click();
			WebElement billpaymentcomplete = driver.findElement(By.xpath("//*[@id=\"billpayResult\"]/h1"));
			System.out.println("Bill payment completed with message shown: "+billpaymentcomplete.getText());
			
			
			//Bill payment with invalid account
			
			System.out.println("Bill payment with invalid account");
			System.out.println("Bill payment");
			driver.findElement(By.xpath("//*[@id=\"leftPanel\"]/ul/li[4]/a")).click();
			WebElement billtitle1 = driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/h1"));
			System.out.println("Bill payment page opens with title: "+billtitle1.getText());
			
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[1]/td[2]/input")).sendKeys("susan");
			System.out.println("payee name");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[2]/td[2]/input")).sendKeys("address1");
			System.out.println("address given");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[3]/td[2]/input")).sendKeys("city1");
			System.out.println("city given");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[4]/td[2]/input")).sendKeys("state1");
			System.out.println("state given");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[5]/td[2]/input")).sendKeys("zip123");
			System.out.println("zipcode given");
			driver.findElement(By.name("payee.phoneNumber")).sendKeys("123456789");
			System.out.println("phone given");
			WebElement acntnumber1 = driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[8]/td[2]/input"));
			acntnumber1.sendKeys("12345");
			System.out.println("account number given");
			WebElement confirm1 = driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[9]/td[2]/input"));
			confirm1.sendKeys("1234");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[11]/td[2]/input")).sendKeys("100");
			System.out.println("amount given");
			WebElement fromaccount1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[13]/td[2]/select")));
			Select select4 = new Select(fromaccount1);
			select4.selectByVisibleText("24888");
			System.out.println("from account selected from the list");
			driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[14]/td[2]/input")).click();
			WebElement invalidmessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"validationModel-verifyAccount-mismatch\"]")));
			System.out.println("Account number not same, error shown as: "+invalidmessage.getText());
			
					
			
		driver.quit();
	}
		
}
	

			
		

		
	


