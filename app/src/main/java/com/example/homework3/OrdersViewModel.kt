package com.example.homework3

import java.util.Locale
import java.util.Date
import java.text.SimpleDateFormat
import androidx.lifecycle.ViewModel
import kotlin.text.get
import kotlin.text.set
import kotlin.toString

enum class Status(val statusValue:String){
    PENDING("Pending"),
    DELIVERED("Delivered"),
    CANCELED("Canceled")
}
data class Order(
    val number:Int,
    val trackingNum:Long,
    val dateInMillis:Long,
    val quantity:Int,
    val subtotal:Int,
    var status:Status){
    /*Long' tipis ricxvi gardaiqmena tarighad chvens mier winaswar gansazghvruli shablonit.
    esec 'data' aris,amitomac am klasve ganvusazghvret metodi.
     */
    fun getFormattedData():String{
        val formatter=SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return formatter.format(Date(dateInMillis))
    }
}
class OrdersViewModel:ViewModel() {
    val orders: MutableList<Order>
    //init bloki sruldeba ,rodesac ViewModel obieqti iqmneba pirvelad,amitom aqve moxdeba listis chatvirtva
    val filters:MutableList<Status>
    init{
        orders=loadOrders()
        filters=loadFilters()
    }
    private fun loadOrders():MutableList<Order>{
        return mutableListOf(
           Order(
               number=1524,
               trackingNum=287368838,
               dateInMillis = System.currentTimeMillis(),
               quantity=2,
               subtotal=110,
               status=Status.PENDING
           ),
            Order(
                number=1524,
                trackingNum=2873218897,
                dateInMillis = System.currentTimeMillis(),
                quantity=3,
                subtotal=230,
                status=Status.PENDING
            ),
            Order(
                number=1524,
                trackingNum=237368820,
                dateInMillis = System.currentTimeMillis(),
                quantity=5,
                subtotal=490,
                status=Status.PENDING
            ),
            Order(
                number=1514,
                trackingNum=987362341,
                dateInMillis = System.currentTimeMillis(),
                quantity=2,
                subtotal=110,
                status=Status.DELIVERED
            ),
            Order(
                number=1679,
                trackingNum=3873218890,
                dateInMillis = System.currentTimeMillis(),
                quantity=3,
                subtotal=450,
                status=Status.DELIVERED
            ),
            Order(
                number=1671,
                trackingNum=237368881,
                dateInMillis = System.currentTimeMillis(),
                quantity=3,
                subtotal=400,
                status=Status.DELIVERED
            ),
            Order(
                number=1829,
                trackingNum=287368831,
                dateInMillis = System.currentTimeMillis(),
                quantity=2,
                subtotal=210,
                status=Status.CANCELED
            ),
            Order(
                number=1824,
                trackingNum =2882918812,
                dateInMillis = System.currentTimeMillis(),
                quantity=3,
                subtotal=120,
                status=Status.CANCELED
            )
        )
    }
    private fun loadFilters():MutableList<Status>{
        return mutableListOf(
            Status.PENDING,
            Status.DELIVERED,
            Status.CANCELED
        )
    }
    fun updateUser(trackingNumber:String,newStatus:Status){
        val orderIndex=orders.indexOfFirst{
            it.trackingNum.toString()==trackingNumber
        }
        val oldOrder=orders[orderIndex]
        val updatedOrder=oldOrder.copy(status=newStatus)
        orders[orderIndex]=updatedOrder
    }

}