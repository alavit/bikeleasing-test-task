plugins {
    kotlin("jvm") version "2.3.21"
    id("net.serenity-bdd.serenity-gradle-plugin") version "5.3.9"
}

group = "de.bikeleasing"
version = "1.0-SNAPSHOT"

val serenityVersion = "5.3.10"
val junitJupiterVersion = "6.0.3"

dependencies {
    testImplementation(platform("net.serenity-bdd:serenity-bom:$serenityVersion"))
    testImplementation("net.serenity-bdd:serenity-junit5")
    testImplementation("net.serenity-bdd:serenity-rest-assured")
    testImplementation("org.junit.jupiter:junit-jupiter:$junitJupiterVersion")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()

    systemProperty("file.encoding", "UTF-8")
    if (System.getProperty("webdriver.driver") == "firefox" && System.getProperty("environment").isNullOrBlank()) {
        systemProperty("environment", "firefox")
    }
    System.getProperties()
        .filterKeys { it.toString().startsWith("webdriver.") || it.toString() == "environment" }
        .forEach { (key, value) -> systemProperty(key.toString(), value.toString()) }

    testLogging {
        events("passed", "skipped", "failed")
    }

    finalizedBy("aggregate")
}
