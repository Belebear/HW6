import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import testData.Cities;
import tests.TestBase;

import java.util.stream.Stream;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class PetrovichTest extends TestBase {

    @ValueSource(strings = {"Саморез", "Фанера"})
    @ParameterizedTest(name = "Передача текста запроса \"{0}\" в заголовок на результирующей странице")
    @Tag("Critical")
    void SearchInputIsDisplayedInTitle(String searchQuery) {
        Selenide.open("/");
        $(".middle-header-search-input").setValue(searchQuery).pressEnter();
        $("h1.fsvfbA").shouldHave(text(searchQuery));
    }


    @CsvSource(value = {
            "Доставка и подъем, Доставка и подъем в Москве",
            "Возврат, 1. Основные правила возврата товара"
    })
    @ParameterizedTest(name = "Соответствие названия карточки \"{0}\" с заголовком страницы карточки")
    @Tag("Critical")
    void clickOnServiceCheckNameInTitle(String dataTest, String title) {
        Selenide.open("/services/");
        $("img[alt='" + dataTest + "']").click();
        $("h2").shouldHave(text(title));
    }


    @CsvFileSource(resources = "/testData/clickOnSeveralServicesCheckNamesInTitle.csv")
    @ParameterizedTest(name = "Соответствие названия карточки \"{0}\" с заголовком страницы карточки")
    @Tag("Critical")
    void clickOnSeveralServicesCheckNamesInTitle(String dataTest, String title) {
        Selenide.open("/services/");
        $("img[alt='" + dataTest + "']").click();
        $("h2").shouldHave(text(title));
    }

    static Stream<Arguments> selectCityCheckInHeader() {
        return Stream.of(Arguments.of(
                        Cities.KALUGA, "Калуга"),
                Arguments.of(
                        Cities.SAINT_PETERSBURG, "Санкт-Петербург"),
                Arguments.of(
                        Cities.VLADIMIR, "Владимир")
        );
    }

    @MethodSource
    @ParameterizedTest(name = "Соответствие выбранного города \"{0}\" с городом в хедере")
    @Tag("Critical")
    void selectCityCheckInHeader(Cities selectCity, String afterName) {
        Selenide.open("/");
        $("button[data-test='region-link']").click();
        $(byText(selectCity.citiesName)).click();
        $(".city-selector-link-text").shouldHave(text(afterName));
    }

}
