package com.my.api.models;

import static java.lang.String.format;

public class PlayerModel {

    private Integer age;
    private String gender;
    private Integer id;
    private String login;
    private String password;
    private String role;
    private String screenName;

    public Integer getAge() {
        return age;
    }

    public PlayerModel setAge(Integer age) {
        this.age = age;
        return this;
    }

    public String getGender() {
        return gender;
    }

    public PlayerModel setGender(String gender) {
        this.gender = gender;
        return this;
    }

    public Integer getId() {
        return id;
    }

    public PlayerModel setId(Integer id) {
        this.id = id;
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

    public PlayerModel setScreenName(String screenName) {
        this.screenName = screenName;
        return this;
    }

    @Override
    public String toString() {
        return format("Player: {\n\"id\": %s,\n\"screenName\": %s,\n\"gender\": %s,\n\"age\": %s,\n\"role\": %s,\n",
                id, screenName, gender, age, role)
                + (login != null ? format("\"login\": %s,\n", login) : "")
                + (password != null ? format("\"password\": %s\n", password) : "") + "}";
    }
}
