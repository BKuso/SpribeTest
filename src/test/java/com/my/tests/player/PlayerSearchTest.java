package com.my.tests.player;

import com.github.javafaker.Faker;
import com.my.api.models.PlayerModel;
import com.my.api.models.PlayerRequestModel;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static java.lang.String.format;
import static java.net.HttpURLConnection.*;

@Owner("Bohdan Kuso")
@Feature("Player Controller")
@Test(groups = {"player", "api"})
public class PlayerSearchTest extends PlayerBaseTest {

    private static final Logger LOG = LogManager.getLogger(PlayerSearchTest.class);

    @BeforeMethod(alwaysRun = true, description = "Prepare player for test")
    public void preparePlayer(){
        LOG.info("Preparing player for test");
        String login = Faker.instance().name().firstName();
        String password = Faker.instance().internet().password(8, 16,
                true, false, true);
        String screenName = format("screen_%s", Faker.instance().number().digits(13));
        String age = String.valueOf(Faker.instance().number().numberBetween(18, 60));

        PlayerModel createdPlayer = playerClient.createPlayer(EDITOR, age, "male", login,
                        password, "user", screenName)
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_OK)
                .extract()
                .response().jsonPath().getObject("", PlayerModel.class);
        LOG.info("Player created");
        createdPlayerId = createdPlayer.getId();
    }

    @Story("Player Search")
    @Severity(SeverityLevel.NORMAL)
    @Test(description = "Get all players", groups = "positive")
    public void getAllPlayersTest() {
        LOG.info("Getting all players");
        List<PlayerModel> players = playerClient.getAllPlayers()
                .then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_OK)
                .extract()
                .response().jsonPath().getList("players", PlayerModel.class);
        LOG.info("Validating players data");
        Assert.assertFalse(players.isEmpty());
    }

    @Story("Player Search")
    @Severity(SeverityLevel.NORMAL)
    @Test(description = "Get player by id", groups = "positive")
    public void getPlayerByIdTest() {
        LOG.info("Getting player by id");
        playerClient.getPlayerByPlayerId(new PlayerRequestModel(createdPlayerId))
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_OK)
                .extract()
                .jsonPath()
                .getObject("", PlayerModel.class);
    }

    @Story("Player Search")
    @Issue("Expected status code <404> but was <200>")
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Negative get player by id", groups = "negative")
    public void negativeGetPlayerByIdTest() {
        LOG.info("Getting player by wrong id");
        playerClient.getPlayerByPlayerId(new PlayerRequestModel(-1))
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_NOT_FOUND);
    }
}
