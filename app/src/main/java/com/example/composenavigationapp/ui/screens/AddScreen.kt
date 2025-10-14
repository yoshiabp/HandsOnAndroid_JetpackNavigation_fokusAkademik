@Composable
fun AddScreen(navController: NavController) {
 Column(
 Modifier
 .fillMaxSize()
 .padding(20.dp),
 horizontalAlignment = Alignment.CenterHorizontally,
 verticalArrangement = Arrangement.Center
 ) {
 Text("Add Screen (contoh form tambah data)", style =
MaterialTheme.typography.titleLarge)
 Spacer(Modifier.height(16.dp))
 Button(onClick = { navController.popBackStack() }) {
 Text("Selesai (Kembali)")
 }
 }
}
