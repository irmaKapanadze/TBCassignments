package com.example.homework3

import kotlinx.coroutines.delay

object UserDataManager {


    private val _users = mutableListOf(
        User(
            id = 1,
            firstName = "გრიშა",
            lastName = "ონიანი",
            birthday = "1724647601641",
            address = "სტალინის ხეივანში",
            email = "grisha@mail.ru"
        ),
        User(
            id = 2, // ID=2-ის 2 ჩანაწერია, ვიყენებთ პირველს
            firstName = "Jemal",
            lastName = "Kakauridze",
            birthday = "1714647601641",
            address = "თბილისი, დიღომი მიზოგიული კოშტი",
            email = "jemal@gmail.com"
        ),
        User(
            id = 3, // ვარაუდი ID=3
            firstName = "Omger",
            lastName = "Kakauridze",
            birthday = "1724647601641",
            address = "თბილისი, აიიბი 18",
            email = "omger@gmail.com"
        ),
        User(
            id = 32,
            firstName = "გიორგი",
            lastName = "მათიაშვილი",
            birthday = "1714947701641",
            address = "თბილისი, იმირკვლიანი 14",
            email = "" // ცარიელი email
        ),
        User(
            id = 34,
            firstName = "თბილისი",
            lastName = "ზურაბაშვილი",
            birthday = "1711947701641",
            address = "ნინო",
            email = "tebzi@gmail.com"
        )
    )


    fun getUsers(simulateEmpty: Boolean = false): List<User> {
        return if (simulateEmpty) emptyList() else _users.toList()
    }

    fun findUserByEmail(email: String): User? {
        return _users.find { it.email.equals(email, ignoreCase = true) }
    }

    suspend fun addNewUser(newUser: User): Boolean {
        delay(300)
        _users.add(newUser)
        return true
    }
}