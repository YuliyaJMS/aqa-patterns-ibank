package ru.netology.ibank.test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.netology.ibank.data.DataGenerator;
import ru.netology.ibank.data.DataGenerator.User;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

class AuthTest {

    @BeforeEach
    void setup() {
        Configuration.baseUrl = "http://localhost:9999";
        open("/");
    }

    @Test
    @DisplayName("Should login successfully with active user")
    void shouldLoginSuccessfullyWithActiveUser() {
        User user = DataGenerator.registerUser("active");

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $(byText("Продолжить")).click();

        $$("h2").findBy(text("Личный кабинет")).shouldBe(visible);
    }

    @Test
    @DisplayName("Should show error for blocked user")
    void shouldShowErrorForBlockedUser() {
        User user = DataGenerator.registerUser("blocked");

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $(byText("Продолжить")).click();

        $(byText("Пользователь заблокирован")).shouldBe(visible);
    }

    @Test
    @DisplayName("Should show error for invalid password")
    void shouldShowErrorForInvalidPassword() {
        User user = DataGenerator.registerUser("active");
        String invalidPassword = DataGenerator.generateInvalidPassword();

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(invalidPassword);
        $(byText("Продолжить")).click();

        $(byText("Неверно указан логин или пароль")).shouldBe(visible);
    }

    @Test
    @DisplayName("Should show error for non-existent user")
    void shouldShowErrorForNonExistentUser() {
        String login = DataGenerator.generateLogin();
        String password = DataGenerator.generatePassword();

        $("[data-test-id=login] input").setValue(login);
        $("[data-test-id=password] input").setValue(password);
        $(byText("Продолжить")).click();

        $(byText("Неверно указан логин или пароль")).shouldBe(visible);
    }
}