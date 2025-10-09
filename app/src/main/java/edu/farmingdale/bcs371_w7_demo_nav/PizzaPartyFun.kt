@file:JvmName("PizzaPartyFun")
package edu.farmingdale.bcs371_w7_demo_nav

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// ToDo 9: make this composable navigatable and then add a button to navigate to the GPA calculator
@Composable
fun PizzaPartyScreen(modifier: Modifier = Modifier, navController: NavController? = null) {
    var pep by remember { mutableStateOf(false) }
    var mush by remember { mutableStateOf(false) }

    val total = 8.0 +
            if (pep) 1.5 else 0.0 +
                    if (mush) 1.0 else 0.0

    Column(
        modifier = modifier.padding(10.dp)
    ) {
        Text(
            text = "Pizza Party",
            fontSize = 38.sp,
            modifier = modifier.padding(bottom = 16.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .padding(bottom = 8.dp)
                .fillMaxWidth()
        ) {
            Checkbox(
                checked = pep,
                onCheckedChange = { pep = it },
                modifier = modifier.padding(end = 8.dp)
            )
            Text("Pepperoni (+1.5)")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .padding(bottom = 8.dp)
                .fillMaxWidth()
        ) {
            Checkbox(
                checked = mush,
                onCheckedChange = { mush = it },
                modifier = modifier.padding(end = 8.dp)
            )
            Text("Mushrooms (+1.0)")
        }

        Text(
            text = "Total: $${"%.2f".format(total)}",
            fontSize = 22.sp,
            modifier = modifier.padding(top = 16.dp, bottom = 16.dp)
        )

        Button(
            onClick = { navController?.navigate("gpa_screen") },
            modifier = modifier.fillMaxWidth()
        ) {
            Text("Go to GPA Calculator")
        }
    }
}