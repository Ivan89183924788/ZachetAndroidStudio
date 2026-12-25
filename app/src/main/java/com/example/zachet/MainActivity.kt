package com.example.zachet

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ZachetTheme {
                MainScreen()

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ZachetTheme {
        Greeting("Android")
    }
}
@Composable
fun MainScreen(){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            com.example.zachet.BottomMenu(selected = 0)
        }
    ) { innerPadding->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)){
            com.example.zachet.CatalogScreen()
        }
    }
}


@Composable
fun CatalogScreen() {
    val kabinets=listOf(
        Kabinet(1,"Офис",12,"Паромный",24,120000.0,R.drawable.ofic),
        Kabinet(2,"Элита",23,"Элитный",5,200000.0,R.drawable.elit),
        Kabinet(3,"Натура",16,"Природа",17,90000.0,R.drawable.natura),
        Kabinet(4,"Комфорт",9,"Комфортный",8,170000.0,R.drawable.komfort),
        Kabinet(5,"Библ",2,"Библиотека",20,50000.0,R.drawable.biblioteka),
        Kabinet(6,"Стильный",9,"Стильный",12,150000.0,R.drawable.stily),

    )
    LazyVerticalGrid (
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(kabinets,key={it.id}){ product->KabinetCart(product)
        }
    }

}

@Composable
fun KabinetCart(kabinet: Kabinet){
    val context=LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        onClick = {
            val intent= Intent(
                context, ViborActivity::class.java
            )
            intent.putExtra("id",kabinet.id)
            intent.putExtra("name",kabinet.name)
            intent.putExtra("nomer",kabinet.nomer)
            intent.putExtra("description",kabinet.description)
            intent.putExtra("dquantity",kabinet.quantity)
            intent.putExtra("price",kabinet.price)
            intent.putExtra("image",kabinet.image)
            context.startActivity(intent)
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)

        ) {
            Image(
                painter = painterResource(kabinet.image),
                contentDescription = kabinet.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
        }
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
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
                text = "${ kabinet.price } руб",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Blue
            )
            Button(
                onClick = {
                    KabinetStorage.addCart(kabinet)
                    Toast.makeText(context, "Кабинет выбран", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700))
            ) {
                Text("В корзину")
            }

        }
    }
}

@Composable
fun BottomMenu(selected:Int=0){
    val context= LocalContext.current
//    var selected by remember { mutableIntStateOf(0) }

    val menuItem=listOf(
        MenuItem("Каталог",R.drawable.ic_home),
        MenuItem("Выбранное",R.drawable.ic_vibor),
        MenuItem("Профиль",R.drawable.ic_profile),
    )
    NavigationBar {
        menuItem.forEachIndexed { index, item ->
            NavigationBarItem(
                selected=selected==index,
                onClick = {
                    if(selected!=index){
                        val intent=when(index){
                            0-> Intent(context, com.example.zachet.MainActivity::class.java)
                            1-> Intent(context, ArendaActivity::class.java)
                            else-> Intent(context, ProfileActivity::class.java)
                        }
                        intent.addFlags(
                            Intent.FLAG_ACTIVITY_CLEAR_TOP or
                                    Intent.FLAG_ACTIVITY_SINGLE_TOP
                        )
                        context.startActivity(intent)
                    }
                },
                icon = {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.title
                    )
                }
            )
        }
    }
}