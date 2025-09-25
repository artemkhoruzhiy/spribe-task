package service;

import config.Configuration;
import enums.Role;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import model.PlayerModel;

import java.util.HashMap;
import java.util.Map;

public class PlayerService {

    public static ThreadLocal<PlayerService> INSTANCE = new ThreadLocal<>();

    public static final String CREATE_URL = "/create/%s";
    public static final String GET_URL = "/get";
    public static final String UPDATE_URL = "/update/%s/%s";
    public static final String GET_ALL_URL = "/get/all";
    public static final String DELETE_URL = "/delete/%s";

    private RequestSpecification requestSpecification;

    public synchronized static PlayerService playerService() {
        if (INSTANCE.get() == null) {
            INSTANCE.set(new PlayerService());
        }
        return INSTANCE.get();
    }

    private PlayerService() {
        this.requestSpecification = RestAssured.given()
                .baseUri(Configuration.getUrl())
                .basePath("/player")
                .contentType(ContentType.JSON)
                .log().all();
    }

    public Response createPlayer(PlayerModel playerModel) {
        String requestUrl = String.format(CREATE_URL, Role.SUPERVISOR.name());

        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("age", playerModel.getAge() != null ? String.valueOf(playerModel.getAge()) : null);
        queryParams.put("gender", playerModel.getGender());
        queryParams.put("login", playerModel.getLogin());
        queryParams.put("password", playerModel.getPassword());
        queryParams.put("role", playerModel.getRole());
        queryParams.put("screenName", playerModel.getScreenName());

        return requestSpecification.queryParams(queryParams).
                get(requestUrl);
    }

    public Response getPlayer(long playerId) {
        String requestBody = String.format("{\"playerId\": %s}", playerId);

        return requestSpecification.body(requestBody)
                .post(GET_URL);
    }

    public Response getAllPlayers() {
        return requestSpecification.get(GET_ALL_URL);
    }

    public Response editPlayer(PlayerModel updatedPlayer, Long playerId) {
        String requestUrl = String.format(UPDATE_URL, Role.SUPERVISOR.name(), playerId);

        return requestSpecification.body(updatedPlayer)
                .patch(requestUrl);
    }

    public Response deletePlayer(long playerId) {
        return deletePlayerAs(Role.SUPERVISOR.name(), playerId);
    }

    public Response deletePlayerAs(String editor, long playerId) {
        String requestBody = String.format("{\"playerId\": %s}", playerId);
        String requestUrl = String.format(DELETE_URL, editor);

        return requestSpecification.body(requestBody)
                .delete(requestUrl);
    }

}
