package org.example.deg.model;


// Модель користувача
public class User {
    private String login;
    private String password; // цифровий пароль, збережений текстом
    private Role role;

    public User(String login, String password, Role role) {
        this.login = login;
        this.password = password;
        this.role = role;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }
}
