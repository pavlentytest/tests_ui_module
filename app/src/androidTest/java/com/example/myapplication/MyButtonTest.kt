package com.example.myapplication

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class MyButtonTest {
    @get:Rule
    val composeTestRule = createComposeRule()


    @Test
    fun test1() {
        composeTestRule.setContent {
            MyButton()
        }
        composeTestRule.onNodeWithTag("btn").run {
            assertExists()
            performClick()
        }
        composeTestRule.onNodeWithText("Нажато!").assertExists()


    }
}