sealed class NavigationItem {
    object Home : NavigationItem()
    object EditExpense : NavigationItem()
    object ExpenseDetail : NavigationItem()
}

@Composable
fun AppNavGraph(navController: NavController) {
    NavHost(navController, startDestination = NavigationItem.Home.route) {
        composable(NavigationItem.Home.route) { HomeScreen(navController) }
        composable(NavigationItem.EditExpense.route) { EditExpenseScreen(navController) }
        composable(NavigationItem.ExpenseDetail.route) { ExpenseDetailScreen(navController) }
    }
}

fun NavController.navigateToEditExpense() {
    navigate(NavigationItem.EditExpense.route)
}

fun NavController.navigateToExpenseDetail() {
    navigate(NavigationItem.ExpenseDetail.route)
}

fun NavController.navigateToHomeClearing() {
    navigate(NavigationItem.Home.route)
}