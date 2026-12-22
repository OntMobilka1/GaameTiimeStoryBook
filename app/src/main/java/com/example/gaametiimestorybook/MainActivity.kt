package com.example.gaametiimestorybook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gaametiimestorybook.ui.theme.GaameTiimeStoryBookTheme
import com.example.uikit.TerriaryButton
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitCard
import com.example.uikit.UiKitCheckBox
import com.example.uikit.UiKitInputField
import com.example.uikit.UiKitPagination
import com.example.uikit.UiKitSelect
import com.example.uikit.UiKitTimer
import com.example.uikit.bottombar.UiKitBottomBar

/**
 * Класс для запуска активити приложения StoryBook
 *
 * Дата созздания: 22.12.2026
 *
 * Автор: Участник №1
 */

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GaameTiimeStoryBookTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), bottomBar = {
                    UiKitBottomBar(
                        onStatisticClick = {},
                        onDiscoverClick = {},
                        onChatClick = {},
                        onProfileClick = {},
                        onScheduleClick = {},
                        modifier = Modifier.navigationBarsPadding()
                    )
                }) { innerPadding ->
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(horizontal = 50.dp),
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        item {
                            UiKitButton(
                                onClick = {},
                                text = "Let’s Combat!"
                            )
                        }
                        item {
                            UiKitInputField(
                                textFieldState = "",
                                textFiledOnValueChange = {},
                                placeholderText = "Full Name"
                            )
                        }
                        item {
                            UiKitPagination()
                        }
                        item {
                            UiKitCard(
                                title = "Schedule",
                                description = "Easily schedule event/games then find like minded players for battle. You up for it?",
                                imgRes = R.drawable.e0eede2c998db45f76c40f1c4cc113d1f64011e0,
                                onClick = {}
                            )
                        }
                        item {
                            UiKitSelect(
                                title = "FROM",
                                description = "MON, NOV 4,2019",
                                onClick = {}
                            )
                        }
                        item {
                            TerriaryButton(
                                onClick = {},
                                imgRes = R.drawable.logout_icon,
                                title = "Logout"
                            )
                        }
                        item {
                            UiKitTimer(
                                minutes = "00",
                                secundes = "00"
                            )
                        }
                        item {
                            Row() {
                                UiKitCheckBox(
                                    checkedState = true,
                                    onCheckedChange = {},
                                )
                                Spacer(Modifier.width(10.dp))
                                UiKitCheckBox(
                                    checkedState = false,
                                    onCheckedChange = {}
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
