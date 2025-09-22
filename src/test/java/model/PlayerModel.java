package model;

import java.util.Objects;

public class PlayerModel {

    private Long id;
    private String gender;
    private Integer age;
    private String login;
    private String password;
    private String role;
    private String screenName;

    @Override
    public String toString() {
        return "PlayerModel{" +
                "id=" + id +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                ", role='" + role + '\'' +
                ", screenName='" + screenName + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public String getGender() {
        return gender;
    }

    public PlayerModel setGender(String gender) {
        this.gender = gender;

        return this;
    }

    public Integer getAge() {
        return age;
    }

    public PlayerModel setAge(Integer age) {
        this.age = age;

        return this;
    }

    public String getLogin() {
        return login;
    }

    public PlayerModel setLogin(String login) {
        this.login = login;

        return this;
    }

    public String getPassword() {
        return password;
    }

    public PlayerModel setPassword(String password) {
        this.password = password;

        return this;
    }

    public String getRole() {
        return role;
    }

    public PlayerModel setRole(String role) {
        this.role = role;

        return this;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        PlayerModel that = (PlayerModel) o;

        if (!Objects.equals(gender, that.gender)) return false;
        if (!Objects.equals(age, that.age)) return false;
        if (!Objects.equals(login, that.login)) return false;
        if (!Objects.equals(password, that.password)) return false;
        if (!Objects.equals(role, that.role)) return false;
        return Objects.equals(screenName, that.screenName);
    }

}
