package com.example.travelapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.travelapp.ui.screen.TravelDetailScreen
import com.example.travelapp.ui.screen.TravelPlanningScreen
import java.net.URLDecoder
import java.net.URLEncoder

@Composable
fun TravelNavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = "form_screen"
    ) {
        composable("form_screen") {
            TravelPlanningScreen(
                onSubmit = { origin, departure, arrival, transport ->
                    val encOrigin = URLEncoder.encode(origin, "UTF-8")
                    val encDeparture = URLEncoder.encode(departure, "UTF-8")
                    val encArrival = URLEncoder.encode(arrival, "UTF-8")
                    val encTransport = URLEncoder.encode(transport, "UTF-8")

                    navController.navigate("detail_screen/$encOrigin/$encDeparture/$encArrival/$encTransport")
                }
            )
        }

        composable(
            route = "detail_screen/{origin}/{departure}/{arrival}/{transport}",
            arguments = listOf(
                navArgument("origin") { type = NavType.StringType },
                navArgument("departure") { type = NavType.StringType },
                navArgument("arrival") { type = NavType.StringType },
                navArgument("transport") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val origin = URLDecoder.decode(backStackEntry.arguments?.getString("origin") ?: "", "UTF-8")
            val departure = URLDecoder.decode(backStackEntry.arguments?.getString("departure") ?: "", "UTF-8")
            val arrival = URLDecoder.decode(backStackEntry.arguments?.getString("arrival") ?: "", "UTF-8")
            val transport = URLDecoder.decode(backStackEntry.arguments?.getString("transport") ?: "", "UTF-8")

            TravelDetailScreen(
                origin = origin,
                departureDate = departure,
                arrivalDate = arrival,
                transport = transport,
                onBack = { navController.popBackStack() }
            )
        }
    }
}