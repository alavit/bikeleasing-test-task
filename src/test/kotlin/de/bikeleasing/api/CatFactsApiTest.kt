package de.bikeleasing.api

import net.serenitybdd.junit5.SerenityJUnit5Extension
import net.serenitybdd.annotations.Steps
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

@ExtendWith(SerenityJUnit5Extension::class)
class CatFactsApiTest {

    @Steps
    lateinit var catFactsSteps: CatFactsSteps

    @ParameterizedTest
    @ValueSource(ints = [5])
    fun `fetches cat facts and checks the first fact length`(factsLimit: Int) {
        val response = catFactsSteps.fetchCatFacts(factsLimit)

        catFactsSteps.responseShouldContainFacts(response, factsLimit)
        catFactsSteps.firstFactLengthShouldMatch(response)
    }
}
