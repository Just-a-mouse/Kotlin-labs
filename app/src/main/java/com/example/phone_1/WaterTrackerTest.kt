package com.example.phone_1

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testAddWaterButton() {
        composeTestRule.setContent { WaterTracker() }

        composeTestRule.onNodeWithText("100 мл").assertIsDisplayed()

        composeTestRule.onNodeWithText("+250 мл")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithText("350 мл").assertIsDisplayed()
    }

    @Test
    fun testFinishDayButton() {
        composeTestRule.setContent { WaterTracker() }

        composeTestRule.onNodeWithText("Завершить день")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    @Test
    fun testDaysStreakTextAndLogic() {
        composeTestRule.setContent { WaterTracker() }

        composeTestRule.onNodeWithText("Дней подряд (1500 мл и больше): 0")
            .assertIsDisplayed()

        repeat(6) {
            composeTestRule.onNodeWithText("+250 мл").performClick()
        }
        composeTestRule.onNodeWithText("1600 мл").assertIsDisplayed()

        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Дней подряд (1500 мл и больше): 1")
            .assertIsDisplayed()

        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд (1500 мл и больше): 0")
            .assertIsDisplayed()
    }
}