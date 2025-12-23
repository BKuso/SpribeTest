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

import static java.lang.String.format;
import static java.net.HttpURLConnection.*;

@Owner("Bohdan Kuso")
@Feature("Player Controller")
@Test(groups = {"player", "api"})
public class PlayerUpdateTest extends PlayerBaseTest {

    private static final Logger LOG = LogManager.getLogger(PlayerUpdateTest.class);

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

    @Story("Player Update")
    @Severity(SeverityLevel.NORMAL)
    @Test(description = "Update player", groups = "positive")
    public void updatePlayerTest() {
        LOG.info("Preparing data for update player");
        int updatedAge = 20;
        String updatedGender = "female";
        String updatedLogin = format("%s%s", Faker.instance().name().firstName(), Faker.instance().name().lastName())
                .toLowerCase();
        String updatedPassword = Faker.instance().internet().password(8, 16,
                true, false, true);
        String updatedScreenName = format("screen_%s", Faker.instance().number().digits(13));

        PlayerModel updateData = new PlayerModel().setAge(updatedAge).setGender(updatedGender)
                .setLogin(updatedLogin).setPassword(updatedPassword).setScreenName(updatedScreenName);

        LOG.info("Trying to update player");
        playerClient.updatePlayer(EDITOR, createdPlayerId.toString(), updateData)
                .then()
                .statusCode(HTTP_OK);
        LOG.info("Checkup updated player data");
        PlayerModel updatedPlayer = playerClient.getPlayerByPlayerId(new PlayerRequestModel(createdPlayerId))
                .then()
                .extract()
                .response().jsonPath().getObject("", PlayerModel.class);

        Assert.assertEquals(updatedPlayer.getAge(), updatedAge);
        Assert.assertEquals(updatedPlayer.getGender(), updatedGender);
        Assert.assertEquals(updatedPlayer.getLogin(), updatedLogin);
        Assert.assertEquals(updatedPlayer.getPassword(), updatedPassword);
        Assert.assertEquals(updatedPlayer.getScreenName(), updatedScreenName);
    }

    @Story("Player Update")
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Negative forbidden update player", groups = "negative")
    public void negativeForbiddenUpdatePlayerTest() {
        LOG.info("Preparing data for negative update player");
        int updatedAge = 10;
        String updatedGender = "female";
        String updatedLogin = format("%s%s", Faker.instance().name().firstName(), Faker.instance().name().lastName())
                .toLowerCase();
        String updatedPassword = Faker.instance().internet().password(8, 16,
                true, false, true);
        String updatedScreenName = format("screen_%s", Faker.instance().number().digits(13));

        PlayerModel updateData = new PlayerModel().setAge(updatedAge).setGender(updatedGender)
                .setLogin(updatedLogin).setPassword(updatedPassword).setScreenName(updatedScreenName);

        LOG.info("Trying to update player with forbidden editor");
        playerClient.updatePlayer("0", createdPlayerId.toString(), updateData)
                .then()
                .statusCode(HTTP_FORBIDDEN);
    }

    @Story("Player Update")
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Negative bad request update player", groups = "negative")
    public void negativeBadRequestUpdatePlayerTest() {
        LOG.info("Preparing data for negative update player");
        int updatedAge = 10;
        String updatedGender = "female";
        String updatedLogin = format("%s%s", Faker.instance().name().firstName(), Faker.instance().name().lastName())
                .toLowerCase();
        String updatedPassword = Faker.instance().internet().password(8, 16,
                true, false, true);
        String updatedScreenName = format("screen_%s", Faker.instance().number().digits(13));

        PlayerModel updateData = new PlayerModel().setAge(updatedAge).setGender(updatedGender)
                .setLogin(updatedLogin).setPassword(updatedPassword).setScreenName(updatedScreenName);

        LOG.info("Trying to update player with not found editor");
        playerClient.updatePlayer("", createdPlayerId.toString(), updateData)
                .then()
                .statusCode(HTTP_BAD_REQUEST);
    }
}
