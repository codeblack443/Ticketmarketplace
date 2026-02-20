package com.martin.ticketmarketplace.screens.navigation




const val ROOT_EVENT_LIST = "eventList"
const val ROOT_EVENT_DETAIL = "eventDetail"
const val ROOT_SPLASH = "splash"
const val ROOT_LOGIN = "login"
const val ROOT_REGISTER = "register"
sealed class Screen(val route: String) {
    object EventList : Screen("event_list")
    object EventDetail : Screen("event_detail")
    object Payment : Screen("payment")
    object Confirmation : Screen("confirmation")
}

