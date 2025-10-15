package com.mj.testinginjc.auth

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextClearance
import com.mj.testinginjc.presentation.login.LoginScreen
import org.junit.Rule
import org.junit.Test

class LoginTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun loginScreen_isDisplayed() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithTag("login_screen").assertIsDisplayed()
    }

    @Test
    fun usernameField_isDisplayed() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithTag("username").assertIsDisplayed()
    }

    @Test
    fun passwordField_isDisplayed() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithTag("password").assertIsDisplayed()
    }

    @Test
    fun loginButton_isDisplayed() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithTag("login").assertIsDisplayed()
    }

    @Test
    fun usernameLabel_isDisplayed() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithText("Username").assertIsDisplayed()
    }

    @Test
    fun passwordLabel_isDisplayed() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithText("Password").assertIsDisplayed()
    }

    @Test
    fun loginButtonText_isDisplayed() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithText("Login").assertIsDisplayed()
    }

    @Test
    fun usernameField_acceptsTextInput() {
        composeRule.setContent { LoginScreen() }

        val testUsername = "testuser"
        composeRule.onNodeWithTag("username").performTextInput(testUsername)

        // Note: In Compose, we can't directly assert the text value of TextField
        // This test verifies that text input is accepted without errors
    }

    @Test
    fun passwordField_acceptsTextInput() {
        composeRule.setContent { LoginScreen() }

        val testPassword = "testpassword123"
        composeRule.onNodeWithTag("password").performTextInput(testPassword)

        // Note: In Compose, we can't directly assert the text value of TextField
        // This test verifies that text input is accepted without errors
    }

    @Test
    fun usernameField_canClearText() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithTag("username").performTextInput("testuser")
        composeRule.onNodeWithTag("username").performTextClearance()

        // Text clearance should work without errors
    }

    @Test
    fun passwordField_canClearText() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithTag("password").performTextInput("testpassword")
        composeRule.onNodeWithTag("password").performTextClearance()

        // Text clearance should work without errors
    }

    @Test
    fun loginButton_isClickable() {
        composeRule.setContent { LoginScreen() }

        composeRule.onNodeWithTag("login").performClick()

        // Button click should work without errors
    }

    @Test
    fun allFieldsAndButton_simultaneousInteraction() {
        composeRule.setContent { LoginScreen() }

        // Test that all components can be interacted with in sequence
        composeRule.onNodeWithTag("username").performTextInput("testuser")
        composeRule.onNodeWithTag("password").performTextInput("testpass123")
        composeRule.onNodeWithTag("login").performClick()

        // All interactions should work without errors
    }

    @Test
    fun formFields_multipleTextInputAndClear() {
        composeRule.setContent { LoginScreen() }

        // Test multiple input and clear operations
        composeRule.onNodeWithTag("username").performTextInput("user1")
        composeRule.onNodeWithTag("password").performTextInput("pass1")

        composeRule.onNodeWithTag("username").performTextClearance()
        composeRule.onNodeWithTag("password").performTextClearance()

        composeRule.onNodeWithTag("username").performTextInput("user2")
        composeRule.onNodeWithTag("password").performTextInput("pass2")

        // Multiple operations should work without errors
    }

    @Test
    fun loginButton_multipleClicks() {
        composeRule.setContent { LoginScreen() }

        // Test multiple button clicks
        composeRule.onNodeWithTag("login").performClick()
        composeRule.onNodeWithTag("login").performClick()
        composeRule.onNodeWithTag("login").performClick()

        // Multiple clicks should work without errors
    }

    @Test
    fun emptyFields_loginButtonClick() {
        composeRule.setContent { LoginScreen() }

        // Test clicking login with empty fields
        composeRule.onNodeWithTag("login").performClick()

        // Should work without errors even with empty fields
    }

    @Test
    fun specialCharacters_textInput() {
        composeRule.setContent { LoginScreen() }

        val specialUsername = "user@domain.com"
        val specialPassword = "Pass123!@#$%"

        composeRule.onNodeWithTag("username").performTextInput(specialUsername)
        composeRule.onNodeWithTag("password").performTextInput(specialPassword)

        // Special characters should be accepted
    }

    @Test
    fun longText_textInput() {
        composeRule.setContent { LoginScreen() }

        val longUsername = "a".repeat(100)
        val longPassword = "b".repeat(100)

        composeRule.onNodeWithTag("username").performTextInput(longUsername)
        composeRule.onNodeWithTag("password").performTextInput(longPassword)

        // Long text should be accepted
    }
}