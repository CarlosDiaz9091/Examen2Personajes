package diaz.carlos.personajes.screens


import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import diaz.carlos.personajes.model.Personaje
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.shadow

@Composable
fun PersonajeCard(personaje: Personaje) {
    var expanded by remember {
        mutableStateOf(false) }

    Card(
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp, 4.dp)
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )

            ),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E2E)
        )
    ) {
        Row(modifier = Modifier.padding(10.dp)) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(MaterialTheme.shapes.large)
                    .border(
                        width = 3.dp,
                        color = Color(0xFF00E5FF),
                        shape = MaterialTheme.shapes.large
                    )
                    .shadow(15.dp, MaterialTheme.shapes.large)
                ) {
            AsyncImage(
                model = personaje.image,
                contentDescription = personaje.name,
                contentScale = ContentScale.FillBounds,
                )
            }

            Column(modifier = Modifier
                .padding(16.dp)
                .align(Alignment.CenterVertically)
                .weight(1f)
            ) {
                Text(text = personaje.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
                Row (
                    verticalAlignment = Alignment.CenterVertically
                ){
                    val color = when (personaje.status) {
                        "Alive" -> Color.Green
                        "Dead" -> Color.Red
                        else -> Color.Gray
                    }
                    Box(
                        modifier = Modifier
                            .padding(2.dp)
                            .clip(CircleShape)
                            .background(color)
                            .size(12.dp)
                            .shadow(6.dp, CircleShape)

                    )
                    Text(
                        text = "${personaje.status} - ${personaje.species}",
                        style = MaterialTheme.typography.titleSmall,
                        color = Color(0xFFD0D0D0)
                    )
                }
            }
            IconButton(onClick = {
                expanded = !expanded
            },
                modifier = Modifier.align(Alignment.CenterVertically)
            ) {
                Icon(
                    imageVector = if (expanded) Icons.Filled.KeyboardArrowUp
                            else Icons.Filled.KeyboardArrowDown,
                    tint = Color.White,
                    contentDescription = "Más Información")
            }
        }
        if (expanded) {
            Row(modifier = Modifier
                .padding(16.dp)
            ) {
                Column {
                    Text(
                        text = "última aparición:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                    Text(
                        text = personaje.location.name,
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White
                    )
                }
            }
        }
    }
}