package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import com.example.homework3.databinding.ActivityMainBinding
import com.example.homework3.data.auth.storage.AuthDataStore
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.splashscreen.SplashScreen
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //val splashScreen = installSplashScreen()-am metods viyenebdi,themebshi raghacebi shevcvale,magram dzalian didi dro shevalie
        //magis gasworebas,ar gamovida.ase rom miwevs davtovo ase.
        AuthDataStore.initialize(applicationContext)
        //splashScreen.setKeepOnScreenCondition { true }
        checkAuthStatusAndSetupNavGraph()
    }
    private fun checkAuthStatusAndSetupNavGraph() {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer) as NavHostFragment
        val navController = navHostFragment.navController
        val navGraph = navController.navInflater.inflate(R.navigation.nav_graph)
        lifecycleScope.launch {
            val token = AuthDataStore.readToken().first()
            val startDestinationId = if (token.isNullOrEmpty()) {
                R.id.logInFragment
            } else {
                R.id.homePageFragment
            }
            navGraph.setStartDestination(startDestinationId)
            navController.setGraph(navGraph, intent.extras)
            //splashScreen.setKeepOnScreenCondition { false }
        }
    }
}
