package de.bikeleasing

import java.util.Properties

object TestConfig {

    private val properties: Properties by lazy {
        Properties().apply {
            val classLoader = Thread.currentThread().contextClassLoader
                ?: ClassLoader.getSystemClassLoader()

            val propertiesStream = checkNotNull(
                classLoader.getResourceAsStream("test.properties")
            ) {
                "test.properties was not found on the test classpath"
            }

            propertiesStream.use { load(it) }
        }
    }

    val bikeleasingWebsiteUrl: String by lazy {
        valueFromEnvOrProperties(
            envName = "BIKELEASING_WEBSITE_URL",
            propertyName = "bikeleasing.website.url"
        )
    }

    val bikeleasingWebsiteExpectedUrl: String by lazy {
        canonicalUrlFor(bikeleasingWebsiteUrl)
    }

    private fun valueFromEnvOrProperties(envName: String, propertyName: String): String {
        return System.getenv(envName)
            ?.trim()
            ?.takeIf { it.isNotEmpty() }
            ?: properties.getProperty(propertyName)
                ?.trim()
                ?.takeIf { it.isNotEmpty() }
            ?: error("Neither $envName nor $propertyName is configured")
    }

    private fun canonicalUrlFor(url: String): String {
        val urlWithTrailingSlash = if (url.endsWith("/")) url else "$url/"

        return urlWithTrailingSlash.replace("://www.", "://")
    }
}
