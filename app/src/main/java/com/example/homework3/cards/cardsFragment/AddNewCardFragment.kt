package com.example.homework3.cards.cardsFragment

import android.view.View
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.base.BaseFragment
import com.example.homework3.databinding.FragmentAddNewCardBinding

class AddNewCardFragment :
    BaseFragment<FragmentAddNewCardBinding>(FragmentAddNewCardBinding::inflate) {
    override fun bind() {
        with(binding) {
            cardspace.cardNumber.text = getString(R.string.unknown_cardnumber)
            cardspace.cardHolderName.text = getString(R.string.unknown_name)
            cardspace.expiration.text = getString(R.string.unknown_date)
        }
    }

    override fun listeners() {
        with(binding) {
            mastercardRadio.setOnClickListener {
                cardspace.root.visibility = View.VISIBLE
                cardspace2.root.visibility = View.GONE
                cardspace.cardNumber.text = getString(R.string.unknown_cardnumber)
                cardspace.cardHolderName.text = getString(R.string.unknown_name)
                cardspace.expiration.text = getString(R.string.unknown_date)
            }
            visaRadio.setOnClickListener {
                cardspace2.root.visibility = View.VISIBLE
                cardspace.root.visibility = View.GONE
                cardspace2.cardNumber.text = getString(R.string.unknown_cardnumber)
                cardspace2.cardHolderName.text = getString(R.string.unknown_name)
                cardspace2.expiration.text = getString(R.string.unknown_date)
            }
            addButton.setOnClickListener {
                //vinaidan ar iyo mititebuli rom card unda damateboda,amisi logika aghar gamiweria
                findNavController().popBackStack()
            }
            backButton.setOnClickListener {
                findNavController().popBackStack()
            }
        }
    }

    override fun observes() {
        //...
    }

}