package com.example.zachet

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.zachet.ui.theme.KabinetStorage
import com.example.zachet.ui.theme.ZachetTheme

class ViborActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val kabinet= Kabinet(
            id = intent.getIntExtra("id", 0),
            name = intent.getStringExtra("name") ?: "",
            nomer = intent.getIntExtra("nomer",0),
            description = intent.getStringExtra("description") ?: "",
            quantity = intent.getIntExtra("quantity",0),
            price = intent.getDoubleExtra("price", 0.0),
            image = intent.getIntExtra("image", 0),
        )
        setContent {
            ZachetTheme  {
                ViborScreen (kabinet=kabinet,
                    onBack = {
                        finish()
                    })
            }
        }
    }
}



@Composable
fun ViborScreen(kabinet: Kabinet, onBack: () -> Unit) {
    val isFav = KabinetStorage.isFavorite(kabinet.id) // реактивно: обновится само
    val context= LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(kabinet.image),
                contentDescription = kabinet.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Fit
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = kabinet.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = kabinet.description,
                color = Color.Gray
            )
            Text(
                text = "${kabinet.price} руб",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Blue
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { KabinetStorage.addCart(kabinet)
                        Toast.makeText(
                            context,
                            "Товар добавлен в корзину",
                            Toast.LENGTH_SHORT
                        ).show()},
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFD700)
                    )
                ) {
                    Text("В корзину")
                }
                IconButton(onClick = {
                    if (isFav) KabinetStorage.removeFromCart(kabinet.id)
                    else KabinetStorage.addCart(kabinet)
                }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_vibor),
                        contentDescription = "В арендованное",
                        tint = if (isFav) Color.Green else Color.Gray
                    )
                }
            }
            IconButton(onClick = onBack) {
                Icon(
                    painter = painterResource(R.drawable.ic_home),
                    contentDescription = "Назад"
                )
            }
        }
    }
}