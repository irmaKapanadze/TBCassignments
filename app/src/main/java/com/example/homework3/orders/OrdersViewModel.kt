package com.example.homework3.orders

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.homework3.R
import androidx.lifecycle.MutableLiveData


enum class Status {
    COMPLETED,
    ACTIVE,
}

data class Order(
    val id: Long,
    @DrawableRes val photo: Int,
    @StringRes val name: Int,
    @StringRes val color: Int,
    val quantity: Int,
    val price: Int,
    val status: Status,
    var isReviewed: Boolean = false
)

class OrdersViewModel : ViewModel() {
    //vinaidan eqsportis sashualeba ar gvqonda,itemebi chemit movipikre da png-rac vipove upasod,
    //isini gamoviyene.

    val orders = mutableListOf<Order>(
        Order(
            id = System.currentTimeMillis(),
            photo = R.mipmap.pink_vase,
            name = R.string.vase,
            color = R.string.pink,
            quantity = 3,
            price = 50,
            status = Status.ACTIVE
        ),
        Order(
            id = System.currentTimeMillis() + 1,
            photo = R.mipmap.water_vase,
            name = R.string.vase,
            color = R.string.brown,
            quantity = 1,
            price = 20,
            status = Status.COMPLETED
        ),
        Order(
            id = System.currentTimeMillis() + 2,
            photo = R.mipmap.flowers_vase,
            name = R.string.vase,
            color = R.string.white,
            quantity = 1,
            price = 10,
            status = Status.ACTIVE
        ),
        Order(
            id = System.currentTimeMillis() + 3,
            photo = R.mipmap.artificial_flowers_vase,
            name = R.string.vase,
            color = R.string.brown,
            quantity = 2,
            price = 250,
            status = Status.COMPLETED
        ),
        Order(
            id = System.currentTimeMillis() + 4,
            photo = R.mipmap.heart_shaped_vase,
            name = R.string.vase,
            color = R.string.gold,
            quantity = 2,
            price = 150,
            status = Status.ACTIVE
        ),
        Order(
            id = System.currentTimeMillis() + 5,
            photo = R.mipmap.chair1,
            name = R.string.chair,
            color = R.string.white,
            quantity = 5,
            price = 300,
            status = Status.COMPLETED
        ),
        Order(
            id = System.currentTimeMillis() + 6,
            photo = R.mipmap.chair2,
            name = R.string.chair,
            color = R.string.white,
            quantity = 5,
            price = 270,
            status = Status.ACTIVE
        )
    )
    private val _filteredOrders = MutableLiveData<List<Order>>()
    val filteredOrders: LiveData<List<Order>> get() = _filteredOrders

    private var currentFilter: Status? = null

    init {
        _filteredOrders.value = orders.toList()
    }

    fun filterByStatus(status: Status) {
        currentFilter = status
        _filteredOrders.value = orders.filter { it.status == status }
    }

    fun showAllOrders() {
        currentFilter = null
        _filteredOrders.value = orders.toList()
    }

    private val _selectedOrderId = MutableLiveData<Long?>()
    val selectedOrderId: LiveData<Long?> get() = _selectedOrderId

    fun selectOrderForReview(orderId: Long) {
        _selectedOrderId.value = orderId
    }

    fun markOrderAsReviewed(orderId: Long) {
        val orderToUpdate = orders.find { it.id == orderId } ?: return

        val updatedOrder = orderToUpdate.copy(
            isReviewed = true
        )

        val index = orders.indexOf(orderToUpdate)
        if (index != -1) {
            orders[index] = updatedOrder
        }

        if (currentFilter != null) {
            _filteredOrders.value = orders.filter { it.status == currentFilter }
        } else {
            _filteredOrders.value = orders.toList()
        }
    }

    fun clearSelectedOrder() {
        _selectedOrderId.value = null
    }

    fun getOrderById(orderId: Long): Order? {
        return orders.find { it.id == orderId }
    }
}