package com.example.c39a

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.c39a.CalculatorActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CalculatorInstrumentedTest {

    // opens CalculatorActivity before every test
    @get:Rule
    val composeRule = createAndroidComposeRule<CalculatorActivity>()

    @Test
    fun givenCalculatorScreen_whenUserEntersTwoNumbersAndPressAdd_thenSumIsShown() {
        // GIVEN + WHEN
        composeRule.onNodeWithTag("num1").performTextInput("10")
        composeRule.onNodeWithTag("num2").performTextInput("20")
        composeRule.onNodeWithTag("btnAdd").performClick()

        // THEN
        composeRule.onNodeWithTag("result").assertTextEquals("sum is 30")
    }
}
