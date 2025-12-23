package com.my.tests.player;

import com.my.tests.BaseTest;
import com.my.api.clients.PlayerClient;
import com.my.api.models.PlayerRequestModel;
import org.testng.annotations.AfterMethod;

public abstract class PlayerBaseTest extends BaseTest {

    protected final PlayerClient playerClient = new PlayerClient();
    protected Integer createdPlayerId;

    @AfterMethod(alwaysRun = true, description = "Remove player after test")
    public void deletePlayer() {
        if (createdPlayerId != null) {
            playerClient.deletePlayer(EDITOR, new PlayerRequestModel(createdPlayerId));
        }
    }
}
