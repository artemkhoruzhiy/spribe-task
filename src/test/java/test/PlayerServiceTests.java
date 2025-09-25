package test;

import factory.PlayerFactory;
import io.qameta.allure.Description;
import io.qameta.allure.Issue;
import io.restassured.response.Response;
import model.PlayerModel;
import model.Root;
import org.apache.commons.lang3.RandomUtils;
import org.apache.http.HttpStatus;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

import static org.apache.commons.lang3.RandomStringUtils.secure;
import static service.PlayerService.playerService;

public class PlayerServiceTests {

    private PlayerModel player;
    private Long playerId;

    @Test
    @Description("Test create player")
    public void testCreatePlayer() {
        this.player = PlayerFactory.getPlayer();

        Response response = playerService().createPlayer(this.player);
        PlayerModel playerModelResponse = response.as(PlayerModel.class);
        this.playerId = playerModelResponse.getId();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(response.statusCode(), HttpStatus.SC_OK);
        softAssert.assertNotNull(this.playerId, "Player id is null");
        softAssert.assertTrue(this.playerId > 0, "Player id is " + this.playerId);
        softAssert.assertEquals(playerModelResponse.getLogin(), this.player.getLogin());
        softAssert.assertAll();
    }

    @Description("Test create player without required field")
    @Test(dataProvider = "missingRequiredFieldsData")
    public void testCreatePlayerWithMissingRequiredFields(PlayerModel playerModel, String validation) {
        Response response = playerService().createPlayer(playerModel);

        Assert.assertEquals(response.statusCode(), HttpStatus.SC_BAD_REQUEST, validation);
    }

    @DataProvider(name = "missingRequiredFieldsData")
    public Object[][] missingRequiredFieldsData() {
        return new Object[][]{
                {PlayerFactory.getPlayer().setAge(null), "Missing age"},
                {PlayerFactory.getPlayer().setAge(15), "Lower than min age"},
                {PlayerFactory.getPlayer().setAge(61), "Higher than max age"},
                {PlayerFactory.getPlayer().setRole(null), "Missing role"},
                {PlayerFactory.getPlayer().setRole("God"), "Role not admin/user"},
                {PlayerFactory.getPlayer().setLogin(null), "Missing login"},
                {PlayerFactory.getPlayer().setGender(null), "Missing gender"},
                {PlayerFactory.getPlayer().setGender("gender"), "Wrong gender"},
                {PlayerFactory.getPlayer().setPassword(null), "Missing password"},
                {PlayerFactory.getPlayer().setPassword(secure().nextAlphabetic(10)), "Password only letters"},
                {PlayerFactory.getPlayer().setPassword(secure().nextNumeric(10)), "Password only numbers"},
                {PlayerFactory.getPlayer().setPassword(secure().nextAlphanumeric(6)), "Less than req length"},
                {PlayerFactory.getPlayer().setPassword(secure().nextAlphanumeric(16)), "More than req length"},
                {PlayerFactory.getPlayer().setPassword(null), "Missing password"}
        };
    }

    @Description("Test create player")
    @Test(dependsOnMethods = "testCreatePlayer")
    public void testGetPlayer() {
        Response playerResponse = playerService().getPlayer(this.playerId);

        PlayerModel actualPlayerModel = playerResponse.as(PlayerModel.class);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(playerResponse.statusCode(), HttpStatus.SC_OK, "Status code");
        softAssert.assertEquals(actualPlayerModel, player, "Player data");
        softAssert.assertAll();
    }

    @Issue("DEFECT: Returns 200 status instead 404")
    @Description("Test GET not existing user")
    @Test
    public void testGetNotExistingUser() {
        long randomId = RandomUtils.secure().randomLong(0, Long.MAX_VALUE);
        Response response = playerService().getPlayer(randomId);

        Assert.assertEquals(response.statusCode(), HttpStatus.SC_NOT_FOUND,
                "Wrong status code when get not existing user");
    }

    @Description("Test GET all players")
    @Test(dependsOnMethods = "testCreatePlayer")
    public void testGetAllPlayers() {
        Response response = playerService().getAllPlayers();
        List<PlayerModel> players = response.as(Root.class).getPlayers();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(response.statusCode(), HttpStatus.SC_OK, "Status code");
        softAssert.assertTrue(players.size() > 0);
        softAssert.assertAll();
    }

    @Issue("DEFECT: Password is missing in response")
    @Description("Test Get Player")
    @Test(dependsOnMethods = "testGetPlayer")
    public void testEditPlayer() {
        PlayerModel newPlayerData = PlayerFactory.getPlayer();
        Response response = playerService().editPlayer(newPlayerData, this.playerId);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(response.statusCode(), HttpStatus.SC_OK, "Status code");
        softAssert.assertEquals(response.as(PlayerModel.class), newPlayerData, "Player data");
        softAssert.assertAll();
    }

    @Issue("DEFECT: 200 status when edit not existing user")
    @Test
    public void testEditNotExistingPlayer() {
        PlayerModel newPlayerData = PlayerFactory.getPlayer();
        long randomPlayerId = RandomUtils.secure().randomLong(0, Long.MAX_VALUE);
        Response response = playerService().editPlayer(newPlayerData, randomPlayerId);

        Assert.assertEquals(response.statusCode(), HttpStatus.SC_NOT_FOUND,
                "Wrong status code when edit not existing player");
    }

    @Description("Test Delete Player")
    @Test(dependsOnMethods = "testEditPlayer", alwaysRun = true)
    public void testDeletePlayer() {
        Response response = playerService().deletePlayer(this.playerId);

        Assert.assertEquals(response.statusCode(), HttpStatus.SC_NO_CONTENT,
                "Wrong status code when delete player");
    }

    @Issue("DEFECT: Everybody can delete player")
    @Test(dependsOnMethods = "testEditPlayer", alwaysRun = true)
    @Description("Test Delete player as not admin/supervisor")
    public void testDeletePlayerAsInvalidEditor() {
        String invalidEditor = "simple_user";

        Response response = playerService().deletePlayerAs(invalidEditor, this.playerId);

        Assert.assertEquals(response.statusCode(), HttpStatus.SC_FORBIDDEN);
    }

}
