package ru.netology.ibank.data;

import com.github.javafaker.Faker;
import lombok.Value;

import java.util.Locale;

public class DataGenerator {

    private DataGenerator() {
    }

    // Для логина используем англ. локаль: с ru Faker выдаёт кириллические username
    // ("екатерина.рогов") — в логах теста это видно. ASCII-логин надёжнее.
    private static final Faker faker = new Faker(new Locale("en"));

    public static String generateLogin() {
        return faker.name().username();
    }

    public static String generatePassword() {
        return faker.internet().password(8, 16, true, true, true);
    }

    public static String generateInvalidPassword() {
        return faker.internet().password(8, 16, true, true, true);
    }

    /**
     * Генерирует рандомного пользователя, сохраняет его через API
     * с указанным статусом и возвращает данные для логина в тест.
     */
    public static User registerUser(String status) {
        String login = generateLogin();
        String password = generatePassword();
        ApiHelper.registerUser(login, password, status);
        return new User(login, password);
    }

    @Value
    public static class User {
        String login;
        String password;
    }
}