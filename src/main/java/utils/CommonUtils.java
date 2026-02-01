package utils;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CommonUtils {

	public static void switchToNewWindow(WebDriver driver) {
		String parent = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();

		for (String window : windows) {
			if (!window.equals(parent)) {
				driver.switchTo().window(window);
				break;
			}
		}

	}

	public static void switchToParentWindow(WebDriver driver, String parentHandle) {
		driver.switchTo().window(parentHandle);
	}

	public static void acceptAlert(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}

	public static void dismissAlert(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}

	public static String getAlertText(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		return alert.getText();
	}

	public static void sendTextToAlert(WebDriver driver, String text) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(text);
		alert.accept();
	}

	public static void switchToFrame(WebDriver driver, WebElement frame) {
		driver.switchTo().frame(frame);
	}

	public static void switchToFrameByIndex(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	public static void switchToDefault(WebDriver driver) {
		driver.switchTo().defaultContent();
	}

	public static Map<String, Integer> getBrokenLinks(WebDriver driver) {

		List<WebElement> links = driver.findElements(By.tagName("a"));

		Set<String> uniqueUrls = new HashSet<>();
		Map<String, Integer> brokenLinks = new HashMap<>();

		for (WebElement link : links) {
			String url = link.getAttribute("href");

			if (url != null && url.startsWith("http")) {
				uniqueUrls.add(url);
			}
		}

		for (String url : uniqueUrls) {
			try {
				HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();

				conn.setConnectTimeout(3000);
				conn.connect();

				int responseCode = conn.getResponseCode();

				if (responseCode >= 400) {
					brokenLinks.put(url, responseCode);
				}

			} catch (Exception e) {
				brokenLinks.put(url, 500);
			}
		}

		return brokenLinks;
	}

}
