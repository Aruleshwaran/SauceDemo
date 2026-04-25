package com.saucedemo.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseClass{
	public static WebDriver driver;
	public WebDriver launchBrowser() {
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);

		options.setExperimentalOption("prefs", prefs);

		driver = new ChromeDriver(options);
		return driver;
	}
	public void launchUrl(String url) {
		driver.get(url);
	}
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}
	public void insertText(WebElement element,String value) {
		element.sendKeys(value);
	}
	public void buttonClick(WebElement element) {
		element.click();
	}
	public void closeBrowser() {
		driver.close();
	}
	public void quitBrowser() {
		driver.quit();
	}
	public String getPageUrl() {
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}
	public String getPageTitle() {
		String title = driver.getTitle();
		return title;
	}
	public String getTextFromPage(WebElement element) {
		String text = element.getText();
		return text;
	}
	public String getAttributeValue(WebElement element) {
		String attribute = element.getAttribute("value");
		return attribute;
	}
	public String getDataFromExcel(String loc,String sheetName,int rowNo,int cellNo) throws IOException {
		String value = null;
		File excelLoc = new File(loc);
		FileInputStream fIn = new FileInputStream(excelLoc);
		Workbook w = new XSSFWorkbook(fIn);
		Sheet sheet = w.getSheet(sheetName);
		Row row = sheet.getRow(rowNo);
		Cell cell = row.getCell(cellNo);
		CellType type = cell.getCellType();
		switch (type) {
		case STRING:
			 value = cell.getStringCellValue();
			break;
		case NUMERIC:
			if(DateUtil.isCellDateFormatted(cell))
			{
				Date date = cell.getDateCellValue();
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				 value = sdf.format(date);
			}
			else
			{
				double d = cell.getNumericCellValue();
				long l =(long)d;
				 value = String.valueOf(l);
			}
		default:
			break;
		}
		return value;
	}
}
