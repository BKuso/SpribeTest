package com.my.tests.player;

import com.github.javafaker.Faker;
import com.my.api.models.PlayerModel;
import com.my.api.models.PlayerRequestModel;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static java.lang.String.format;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.oneOf;

@Owner("Bohdan Kuso")
@Feature("Player Controller")
@Test(groups = {"player", "api"})
public class PlayerDeleteTest extends PlayerBaseTest {

    private static final Logger LOG = LogManager.getLogger(PlayerDeleteTest.class);

    @BeforeMethod(alwaysRun = true, description = "Prepare player before test")
    public void preparePlayer() {
        LOG.info("Preparing player for test");
        String login = format("%s%s", Faker.instance().name().firstName(), Faker.instance().name().lastName())
                .toLowerCase();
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

    @Story("Player Deletion")
    @Severity(SeverityLevel.NORMAL)
    @Test(description = "Delete player", groups = "positive")
    public void deletePlayerTest() {
        LOG.info("Deleting player");
        playerClient.deletePlayer(EDITOR, new PlayerRequestModel(createdPlayerId))
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(oneOf(HTTP_OK, HTTP_NO_CONTENT));
        LOG.info("Player deleted");
        createdPlayerId = null;
    }

    @Story("Player Deletion")
    @Issue("Expected status code <404> but was <403>")//there should be id of ticket from TMS, but I have no TMS access.
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Negative delete unexist player test", groups = "negative")
    public void negativeDeletePlayerTest() {
        LOG.info("Deleting unexist player");
        playerClient.deletePlayer(EDITOR, new PlayerRequestModel(0))
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_NOT_FOUND);
    }

    @Story("Player Deletion")
    @Issue("Expected status code <401> but was <404>")  //same
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Negative unauthorized delete player test", groups = "negative")
    public void negativeUnauthorizedDeleteTest() {
        LOG.info("Deleting player without authorization");
        playerClient.deletePlayer("", new PlayerRequestModel(createdPlayerId))
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_UNAUTHORIZED);
    }

    @Story("Player Deletion")
    @Issue("Expected status code <403> but was <204>") //same
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Negative forbidden delete player test", groups = "negative")
    public void negativeForbiddenDeleteTest() {
        LOG.info("Deleting player with forbidden role");
        playerClient.deletePlayer("user", new PlayerRequestModel(createdPlayerId))
                .then().log().ifValidationFails()
                .assertThat()
                .statusCode(HTTP_FORBIDDEN);
    }
}
