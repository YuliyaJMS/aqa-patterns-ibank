package ru.netology.ibank.test;

import com.codeborne.selenide.Configuration;
import com.github.javafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.netology.ibank.data.ApiHelper;

import java.util.Locale;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

class AuthTest {

    private final Faker faker = new Faker(new Locale("ru"));
    private final String validPassword = "password123";

    @BeforeEach
    void setup() {
        Configuration.baseUrl = "http://localhost:9999";
        open("/");
    }

    @Test
    @DisplayName("Should login successfully with active user")
    void shouldLoginSuccessfullyWithActiveUser() {
        String login = faker.name().username();
        ApiHelper.registerUser(login, validPassword, "active");

        $("[data-test-id=login] input").setValue(login);
        $("[data-test-id=password] input").setValue(validPassword);
        $(byText("Продолжить")).click();

        // Успешный вход = переход на страницу "Личный кабинет" (заголовок h2)
        $$("h2").findBy(text("Личный кабинет")).shouldBe(visible);
    }

    @Test
    @DisplayName("Should show error for blocked user")
    void shouldShowErrorForBlockedUser() {
        String login = faker.name().username();
        ApiHelper.registerUser(login, validPassword, "blocked");

        $("[data-test-id=login] input").setValue(login);
        $("[data-test-id=password] input").setValue(validPassword);
        $(byText("Продолжить")).click();

        $(byText("Пользователь заблокирован")).shouldBe(visible);
    }

    @Test
    @DisplayName("Should show error for invalid password")
    void shouldShowErrorForInvalidPassword() {
        String login = faker.name().username();
        ApiHelper.registerUser(login, validPassword, "active");

        $("[data-test-id=login] input").setValue(login);
        $("[data-test-id=password] input").setValue("wrongPassword");
        $(byText("Продолжить")).click();

        $(byText("Неверно указан логин или пароль")).shouldBe(visible);
    }

    @Test
    @DisplayName("Should show error for non-existent user")
    void shouldShowErrorForNonExistentUser() {
        String login = faker.name().username();

        $("[data-test-id=login] input").setValue(login);
        $("[data-test-id=password] input").setValue(validPassword);
        $(byText("Продолжить")).click();

        $(byText("Неверно указан логин или пароль")).shouldBe(visible);
    }
}