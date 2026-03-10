package com.example.tests;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.Wait;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.openqa.selenium.By.xpath;

import com.example.config.AppiumSelenideConfig;

public class AlchemyHintsTest {

    private final SelenideElement playButton =
            $(xpath("//android.widget.TextView[@text='Играть']"));

    private final SelenideElement hintsCounter =
            $(xpath("(//android.view.View[@clickable='true' and @bounds='[63,109][257,193]']//android.widget.TextView)[1]"));

    private final SelenideElement addHintsButton =
            $(xpath("//android.view.View[@clickable='true' and @bounds='[63,109][257,193]']"));

    private final SelenideElement watchAdButton =
            $(xpath("//android.view.View[@clickable='true' and .//android.widget.TextView[@text='Смотреть']]"));

    private final SelenideElement closeAdButton =
            $(xpath("//*[contains(@text,'Закрыть') or contains(@text,'Close') or contains(@text,'Skip') " +
                    "or contains(@content-desc,'close') or contains(@content-desc,'Закрыть')]"));

    @BeforeAll
    static void setUp() throws Exception {
        AppiumSelenideConfig.startDriver();
    }

    @AfterAll
    static void tearDown() {
        AppiumSelenideConfig.stopDriver();
    }

    @Timeout(120)
    @Test
    void hintsShouldBeFourAfterWatchingAd() {
        playButton.shouldBe(exist, Duration.ofSeconds(20));
        playButton.click();

        hintsCounter.shouldBe(visible, Duration.ofSeconds(20));

        addHintsButton.shouldBe(visible, Duration.ofSeconds(10)).click();

        watchAdButton.shouldBe(visible, Duration.ofSeconds(40)).click();

        try {
            closeAdButton.shouldBe(visible, Duration.ofSeconds(45)).click();
        } catch (Throwable ignored) {
        }

        int expected = 4;

        hintsCounter.shouldBe(visible, Duration.ofSeconds(60));

        Wait().withTimeout(Duration.ofSeconds(30))
                .until(d -> parseHints(hintsCounter.getText()) == expected);

        int actual = parseHints(hintsCounter.getText());
        assertEquals(expected, actual, "Количество подсказок должно быть равно 4 после просмотра рекламы");
    }

    private int parseHints(String text) {
        String digits = text.replaceAll("[^0-9]", "");
        return Integer.parseInt(digits);
    }
}

