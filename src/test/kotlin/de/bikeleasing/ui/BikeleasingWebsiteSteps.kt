package de.bikeleasing.ui

import de.bikeleasing.TestConfig
import net.serenitybdd.annotations.Step
import org.junit.jupiter.api.Assertions.assertEquals
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

open class BikeleasingWebsiteSteps {

    @Step("Open the Bikeleasing website")
    open fun openBikeleasingWebsite(browser: WebDriver) {
        browser.get(TestConfig.bikeleasingWebsiteUrl)
    }

    @Step("Check that the canonical homepage URL is shown")
    open fun currentUrlShouldBeCanonicalHomepage(browser: WebDriver) {
        val expectedUrl = TestConfig.bikeleasingWebsiteExpectedUrl

        WebDriverWait(browser, Duration.ofSeconds(3))
            .until { it.currentUrl == expectedUrl }

        assertEquals(expectedUrl, browser.currentUrl)
    }
}
