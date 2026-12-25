package com.example.zachet.ui.theme

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import com.example.zachet.Arender
import com.example.zachet.Kabinet
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.collections.set

object KabinetStorage {

    val cart = mutableStateListOf<Kabinet>()
    val quantities = mutableStateMapOf<Int, Int>()
    val favorites = mutableStateListOf<Kabinet>()
    val orders = mutableStateListOf<Arender>()   // ← история заказов

    private var nextOrderId = 1


    // Состояние пользователя
    var isLoggedIn = mutableStateOf(false)
    var userName = mutableStateOf("")
    var userPhone = mutableStateOf("")

    fun register(name: String, phone: String) {
        userName.value = name
        userPhone.value = phone
        isLoggedIn.value = true
    }

    fun logout() {
        isLoggedIn.value = false
    }

    fun addCart(kabinet: Kabinet) {
        if (cart.none { it.id == kabinet.id }) {
            cart.add(kabinet)
            quantities[kabinet.id] = 1
        }
    }

    fun getQuantity(id: Int): Int {
        return quantities[id] ?: 1
    }

    fun increase(id: Int) {
        quantities[id] = getQuantity(id) + 1
    }

    fun decrease(id: Int) {
        if (getQuantity(id) > 1) {
            quantities[id] = getQuantity(id) - 1
        }
    }
//
    fun removeFromCart(id: Int) {
        cart.removeAll { it.id == id }
        quantities.remove(id)
    }
//
//    fun addFavorite(product: Product) {
//        if (favorites.none { it.id == product.id }) {
//            favorites.add(product)
//        }
//    }
//
//    fun removeFavorite(id: Int) {
//        favorites.removeAll { it.id == id }
//    }
//
    fun isFavorite(id: Int): Boolean {
        return cart.any { it.id == id }
    }
//
//    // Формируем заказ из корзины и очищаем корзину
//    fun placeOrder(
//        customerName: String,
//        phone: String,
//        delivery: String,
//        pay: String
//    ): Order {
//        val items = cart.map { product ->
//            OrderItem(
//                productId = product.id,
//                name = product.name,
//                price = product.price,
//                quantity = getQuantity(product.id)
//            )
//        }
//        val total = items.sumOf { it.price * it.quantity }
//        val date = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
//            .format(Date())
//
//        val order = Order(
//            id = nextOrderId,
//            date = date,
//            customerName = customerName,
//            phone = phone,
//            delivery = delivery,
//            pay = pay,
//            total = total,
//            items = items
//        )
//        nextOrderId++
//
//        orders.add(order)
//        cart.clear()
//        quantities.clear()
//        return order
//    }
}