package com.example.spotify_activity

import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith (AndroidJUnit4::class)
class CalculatorInstrumentedTest {

    @get:Rule
    val composeRule= createAndroidComposeRule<CalculatorActivity>()

    @Test
    fun calculatorUITest(){
        composeRule.onNodeWithTag("num1")
            .performTextInput("14")

        composeRule.onNodeWithTag("num2")
            .performTextInput("10")

        composeRule.onNodeWithTag("btnAdd")
            .performClick()

        composeRule.onNodeWithTag("result")
            .assertTextEquals("sum is 24")


    }
}
