package saucedemo.core;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	//private para que solo se use en esta clase y static para compartir la variable extent en cualquier instancia
	private static ExtentReports extent;
	
	//usamos patron de singlenton para validar si existe una instancia del objeto, si no existe crea uno, caso contrario devuelve el mismo que ya existe
	public static ExtentReports getExtent() {
		if(extent == null) {//valida si no existe una instancia
			extent = createInstance();//caso no exista una instancia corre la funciona para que se cree una instancia
		}
		return extent;//caso contrario si exista retorna la misma instancia que ya existe para no crear otra instancia
	}
	
	private static ExtentReports createInstance() {
		//definimos la direccion donde estara nuestro nuevo reporte
		Path direccionReporte = Paths.get("target", "reporte-extendido");
		//creamos la carpeta pero usamos Files.createDirectories para que si ya exista una carpeta no tire una exception
		try {Files.createDirectories(direccionReporte); } catch (Exception ignored) {}
		
		String reportePath = direccionReporte.resolve("index.html").toString();
		
		ExtentSparkReporter spark = new ExtentSparkReporter(reportePath);
		spark.config().setReportName("Automation Report");
		spark.config().setDocumentTitle("Test Results");
		
		ExtentReports ext =  new ExtentReports();
		ext.attachReporter(spark);
		
		ext.setSystemInfo("Project", "saucedemo automation framework");
		ext.setSystemInfo("Framework", "Selenium + TestNG");
		ext.setSystemInfo("Browser", "Chrome");
		
		return ext;
	}
}
