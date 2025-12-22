package com.dpgroup.simplechat.presentation.main

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.LifecycleOwner
import androidx.navigation.NavOptions
import androidx.navigation.fragment.NavHostFragment
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.presentation.base.FlowSubscriber
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity(), FlowSubscriber {

    private val viewModel by viewModels<MainViewModel>()

    override val flowLifecycleOwner: LifecycleOwner
        get() = this

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            setupNavGraph()
        }

        viewModel.logoutEventFlow.launchAndCollectInCreated {
            logout()
        }
    }

    private fun setupNavGraph() {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHostFragment.navController
        val navInflater = navController.navInflater
        val graph = navInflater.inflate(R.navigation.root_graph)

        val isLoggedIn = viewModel.checkIsLoggedIn()

        graph.setStartDestination(
            if (isLoggedIn) {
                R.id.chat_graph
            } else {
                R.id.auth_graph
            }
        )

        navController.graph = graph
    }

    private fun logout() {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHostFragment.navController
        navController.navigate(
            R.id.auth_graph,
            null,
            NavOptions.Builder()
                .setPopUpTo(R.id.root_graph, inclusive = true)
                .build()
        )
    }
}