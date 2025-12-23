package com.my.api.clients;

import com.my.api.models.PlayerModel;
import com.my.api.models.PlayerRequestModel;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static java.lang.String.format;

/**
 * Client for player operations.
 */
public class PlayerClient extends BaseApiClient {

    private static final String PLAYER_CREATE_ENDPOINT = "/player/create/%s";
    private static final String PLAYER_DELETE_ENDPOINT = "/player/delete/%s";
    private static final String PLAYER_GET_ENDPOINT = "/player/get";
    private static final String PLAYER_GET_ALL_ENDPOINT = PLAYER_GET_ENDPOINT + "/all";
    private static final String PLAYER_UPDATE_ENDPOINT = "/player/update/%s/%s";

    /**
     * Get player by player id.
     *
     * @param player Data for player search.
     * @return Response with player data.
     */
    @Step("Get player")
    public Response getPlayerByPlayerId(PlayerRequestModel player) {
        return given(getEngineRequestSpecification())
                .basePath(PLAYER_GET_ENDPOINT)
                .body(player)
                .when().log().ifValidationFails()
                .post();
    }

    /**
     * Get all players.
     *
     * @return Response with a list of players.
     */
    @Step("Get all players")
    public Response getAllPlayers() {
        return given(getEngineRequestSpecification())
                .basePath(PLAYER_GET_ALL_ENDPOINT)
                .when().log().ifValidationFails()
                .get();
    }

    /**
     * Create new player.
     *
     * @param editor     Name of the user with permission to create a player.
     * @param age        Age of the player.
     * @param gender     Gender of the player.
     * @param login      Player login.
     * @param password   Player password.
     * @param role       Player role.
     * @param screenName Player screen name.
     * @return Response with player data.
     */
    @Step("Create new player")
    public Response createPlayer(String editor, String age, String gender, String login, String password,
                                 String role, String screenName) {
        return given(getEngineRequestSpecification())
                .basePath(format(PLAYER_CREATE_ENDPOINT, editor))
                .queryParam("age", age)
                .queryParam("gender", gender)
                .queryParam("login", login)
                .queryParam("password", password)
                .queryParam("role", role)
                .queryParam("screenName", screenName)
                .when().log().ifValidationFails()
                .get();
    }

    /**
     * Delete player.
     *
     * @param editor Name of the user with permission to delete a player.
     * @param player Data for player search.
     * @return Response with status code.
     */
    @Step("Delete player")
    public Response deletePlayer(String editor, PlayerRequestModel player) {
        return given(getEngineRequestSpecification())
                .basePath(format(PLAYER_DELETE_ENDPOINT, editor))
                .body(player)
                .when().log().ifValidationFails()
                .delete();
    }

    /**
     * Update player.
     *
     * @param editor      Name of the user with permission to update a player.
     * @param id          ID of the player.
     * @param updatedData Updated data for player.
     * @return Response with status code.
     */
    @Step("Update player")
    public Response updatePlayer(String editor, String id, PlayerModel updatedData) {
        return given(getEngineRequestSpecification())
                .basePath(format(PLAYER_UPDATE_ENDPOINT, editor, id))
                .body(updatedData)
                .when().log().ifValidationFails()
                .patch();
    }

}
