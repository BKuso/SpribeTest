package com.my.tests.player;

import com.github.javafaker.Faker;
import com.my.api.models.PlayerModel;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import static java.lang.String.format;
import static java.net.HttpURLConnection.*;

@Owner("Bohdan Kuso")
@Feature("Player Controller")
@Test(groups = {"player", "api"})
public class PlayerCreationTest extends PlayerBaseTest {

    private static final Logger LOG = LogManager.getLogger(PlayerCreationTest.class);

    @Story("Player Creation")
    @Severity(SeverityLevel.NORMAL)
    @Test(description = "Create new male player", groups = "positive")
    public void createPlayerTest() {
        LOG.info("Creating new player");
        String login = Faker.instance().name().firstName();
        String password = Faker.instance().internet().password(8, 16,
                true, false, true);
        String screenName = format("screen_%s", Faker.instance().number().digits(13));
        String age = String.valueOf(Faker.instance().number().numberBetween(18, 70));

        PlayerModel createdPlayer = playerClient.createPlayer("admin", age, "male", login,
                        password, "user", screenName)
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_OK)
                .extract()
                .response().jsonPath().getObject("", PlayerModel.class);
        LOG.info("Player created");
        createdPlayerId = createdPlayer.getId();
    }

    @Story("Player Creation")
    @Severity(SeverityLevel.NORMAL)
    @Test(description = "Create new female player", groups = "positive")
    public void createFemalePlayerTest() {
        LOG.info("Creating new female player");
        String login = Faker.instance().name().firstName();
        String password = Faker.instance().internet().password(8, 16,
                true, false, true);
        String screenName = format("screen_%s", Faker.instance().number().digits(13));
        String age = String.valueOf(Faker.instance().number().numberBetween(18, 60));

        PlayerModel createdPlayer = playerClient.createPlayer(EDITOR, age, "female", login,
                        password, "user", screenName)
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_OK)
                .extract()
                .response().jsonPath().getObject("", PlayerModel.class);
        LOG.info("Player created");
        createdPlayerId = createdPlayer.getId();
    }

    @Story("Player Creation")
    @Severity(SeverityLevel.NORMAL)
    @Test(description = "Negative create player with large age test", groups = "negative")
    public void negativeAgeCreatePlayerTest() {
        LOG.info("Creating new player with large age");
        String login = Faker.instance().name().firstName();
        String password = Faker.instance().internet().password(8, 16,
                true, false, true);
        String screenName = format("screen_%s", Faker.instance().number().digits(13));
        String age = String.valueOf(Faker.instance().number().numberBetween(100, 110));
        playerClient.createPlayer(EDITOR, age, "male", login,
                        password, "user", screenName)
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_BAD_REQUEST);
    }

    @Story("Player Creation")
    @Severity(SeverityLevel.NORMAL)
    @Test(description = "Negative forbidden create player test", groups = "negative")
    public void negativeForbiddenCreatePlayerTest() {
        LOG.info("Creating new player with forbidden role");
        String login = Faker.instance().name().username();
        String password = Faker.instance().internet().password(8, 16,
                true, false, true);
        String screenName = format("screen_%s", Faker.instance().number().digits(13));
        String age = String.valueOf(Faker.instance().number().numberBetween(18, 60));
        playerClient.createPlayer("0", age, "male", login,
                        password, "user", screenName)
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_FORBIDDEN);
    }

    @Story("Player Creation")
    @Issue("Possible create user with incorrect gender")
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Negative create player test with wrong gender", groups = "negative")
    public void negativeGenderCreationTest(){
        LOG.info("Creating new player with incorrect gender");
        String login = Faker.instance().name().username();
        String password = Faker.instance().internet().password(8, 16,
                true, false, true);
        String screenName = format("screen_%s", Faker.instance().number().digits(13));
        String age = String.valueOf(Faker.instance().number().numberBetween(18, 60));
        playerClient.createPlayer(EDITOR, age, "alien", login,
                        password, "user", screenName)
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_BAD_REQUEST);
    }
}
