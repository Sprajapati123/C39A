package com.example.c39a

import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.delay
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.time.Duration.Companion.milliseconds


@RunWith(AndroidJUnit4::class)
class CalculatorInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<CalculatorActivity>()

    @Test
    suspend fun calculatorInstrumentedTest() {
        composeRule.onNodeWithTag("num1")
            .performTextInput("10")
        delay(2000.milliseconds)
        composeRule.onNodeWithTag("num2")
            .performTextInput("20")
        delay(2000.milliseconds)
        composeRule.onNodeWithTag("btnAdd")
            .performClick()
        delay(2000.milliseconds)
        composeRule
            .onNodeWithTag("result")
            .assertTextEquals("sum is 30")


    }
}