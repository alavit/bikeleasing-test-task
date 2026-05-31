package de.bikeleasing.api

import io.restassured.response.Response
import net.serenitybdd.annotations.Step
import net.serenitybdd.rest.SerenityRest
import org.junit.jupiter.api.Assertions.assertEquals

open class CatFactsSteps {

    @Step("Fetch number of cat facts from catfact.ninja")
    open fun fetchCatFacts(factsLimit: Int): Response {
        return SerenityRest
            .given()
            .baseUri("https://catfact.ninja")
            .queryParam("limit", factsLimit)
            .get("/facts")
            .then()
            .statusCode(200)
            .extract()
            .response()
    }

    @Step("Check that the API response contains number of cat facts")
    open fun responseShouldContainFacts(response: Response, expectedFactsCount: Int) {
        val facts = response.jsonPath().getList<Map<String, Any>>("data")

        assertEquals(expectedFactsCount, facts.size)
    }

    @Step("Check that the first cat fact length matches the fact text")
    open fun firstFactLengthShouldMatch(response: Response) {
        val firstFact = response.jsonPath().getString("data[0].fact")
        val reportedLength = response.jsonPath().getInt("data[0].length")

        assertEquals(reportedLength, firstFact.length)
    }
}
