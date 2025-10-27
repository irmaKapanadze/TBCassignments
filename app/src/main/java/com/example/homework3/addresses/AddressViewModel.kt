package com.example.homework3.addresses


import com.example.homework3.R
import android.app.Application
import androidx.lifecycle.AndroidViewModel

class AddressViewModel(application:Application) : AndroidViewModel(application){
    val addressList=mutableListOf<Address>(
        Address(
            icon=R.drawable.heroicons_outline_office_building,
            address=getApplication<Application>().getString(R.string.office_address),
            generalAddress=getApplication<Application>().getString(R.string.office)
        ),
        Address(
            icon=R.drawable.vector,
            address=getApplication<Application>().getString(R.string.home_address),
            generalAddress = getApplication<Application>().getString(R.string.home)
        )
    )
    fun updateAddressList(newList:List<Address>) {
        addressList.clear()
        addressList.addAll(newList)
    }
}