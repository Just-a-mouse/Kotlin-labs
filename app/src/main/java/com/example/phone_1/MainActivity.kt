package com.example.phone_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.phone_1.ui.theme.Phone_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Phone_1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        ContactsColumn()
                        ContactRow()
                    }
                }
            }
        }
    }
}

@Composable
fun ContactItem(
    name: String,
    patronymic: String,
    surname: String,
    phone: String,
    address: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Имя: $name")
        Text("Отчество: $patronymic")
        Text("Фамилия: $surname")
        Text("Мобильный телефон: $phone")
        Text("Адрес: $address", textAlign = TextAlign.Center)
    }
}

@Composable
fun ContactsColumn() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ContactItem(
            "Евгений", "Андреевич", "Лукашин",
            "+7 495 495 95 95",
            "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
        )
        ContactItem(
            "Василий", "Иванович", "Чапаев",
            "+7 495 495 95 95",
            "Ивановская область, дер. Круглое, д. 4"
        )
        ContactItem(
            "Людмила", "Прокофьевна", "Калугина",
            "+7 495 765 15 70",
            "г. Москва, ул. Новокузнецкая, д. 41, кв. 216"
        )
    }
}


@Composable
fun ContactRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Имя: Евгений")
            Text("Отчество: Андреевич")
            Text("Фамилия: Лукашин")
            Text("Мобильный телефон: +7 495 495 95 95")
            Text(
                "Адрес: г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                textAlign = TextAlign.Center
            )
        }
        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }
}

// Превью для проверки
@Preview(showBackground = true, name = "ContactsColumnPreview")
@Composable
fun ContactsColumnPreview() {
    Phone_1Theme {
        ContactsColumn()
    }
}

@Preview(showBackground = true, name = "ContactRowPreview")
@Composable
fun ContactRowPreview() {
    Phone_1Theme {
        ContactRow()
    }
}