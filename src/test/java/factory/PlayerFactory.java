package factory;

import enums.Gender;
import enums.Role;
import model.PlayerModel;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;

public class PlayerFactory {

    public static PlayerModel getPlayer() {
        PlayerModel playerModel = new PlayerModel();
        playerModel.setAge(RandomUtils.secure().randomInt(16, 61));
        playerModel.setGender(RandomUtils.secure().randomInt(1, 3) == 1 ? Gender.MALE.name() : Gender.FEMALE.name());
        playerModel.setLogin(RandomStringUtils.secure().nextAlphanumeric(10, 15));
        playerModel.setPassword(RandomStringUtils.secure().nextAlphanumeric(7, 15));
        playerModel.setScreenName(RandomStringUtils.secure().nextAlphanumeric(10, 15));
        playerModel.setRole(Role.USER.name());

        return playerModel;
    }
}
