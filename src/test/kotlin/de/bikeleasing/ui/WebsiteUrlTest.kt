package de.bikeleasing.ui

import net.serenitybdd.junit5.SerenityJUnit5Extension
import net.serenitybdd.annotations.Managed
import net.serenitybdd.annotations.Steps
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.openqa.selenium.WebDriver

@ExtendWith(SerenityJUnit5Extension::class)
class WebsiteUrlTest {

    @Managed(driver = "chrome", options = "headless")
    lateinit var browser: WebDriver

    @Steps
    lateinit var bikeleasingWebsiteSteps: BikeleasingWebsiteSteps

    @Test
    fun `opens Bikeleasing website and checks canonical URL`() {
        bikeleasingWebsiteSteps.openBikeleasingWebsite(browser)
        bikeleasingWebsiteSteps.currentUrlShouldBeCanonicalHomepage(browser)
    }
}
