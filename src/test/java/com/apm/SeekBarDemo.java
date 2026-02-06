package com.apm;

import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.MouseButton;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class SeekBarDemo extends FirstDemo {
	
	@Test
	public void sb() throws InterruptedException {
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy
				.androidUIAutomator(
						"new UiScrollable("
						+ "new UiSelector())."
						+ "scrollIntoView(text(\"Seek Bar\"));")).click();
		Thread.sleep(5000);
		WebElement seekBar=driver.findElement(By.id("io.appium.android.apis:id/seek"));
		int xStart = seekBar.getLocation().getX();
		int width = seekBar.getSize().getWidth();
		int yCenter = seekBar.getLocation().getY() + (seekBar.getSize().getHeight() / 2);

		// Start at the middle (50%)
		int startX = xStart + (width / 2); 

		// FIX: Move to 20% of the bar's width instead of the absolute 0%
		int endX = xStart + (int)(width * 0.9); 

		// 2. Define the Sequence
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence dragLeft = new Sequence(finger, 1);

		// Move to start position
		dragLeft.addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), startX, yCenter));
		// Press down
		dragLeft.addAction(finger.createPointerDown(PointerInput.MouseButton.RIGHT.asArg()));
		// IMPORTANT: Small pause so the slider "grabs" the thumb
		dragLeft.addAction(new Pause(finger, Duration.ofMillis(200)));
		// Move to the new endX (20% mark)
		dragLeft.addAction(finger.createPointerMove(Duration.ofMillis(1000), Origin.viewport(), endX, yCenter));
		// Release
		dragLeft.addAction(finger.createPointerUp(PointerInput.MouseButton.RIGHT.asArg()));

		// 3. Execute
		driver.perform(Collections.singletonList(dragLeft));
	}
}
