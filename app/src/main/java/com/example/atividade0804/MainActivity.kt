package com.example.atividade0804

import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowCircleDown
import androidx.compose.material.icons.filled.ArrowCircleUp
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import com.example.atividade0804.ui.theme.Atividade0804Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Atividade0804Theme {
                Gerenciador()
            }
        }
    }
}

private fun parseDoubleOrZero(text: String): Double {
    val normalized = text.trim().replace(',', '.')
    return normalized.toDoubleOrNull() ?: 0.0
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Gerenciador() {

    var sonhoDesejado by remember { mutableStateOf("") }
    var valorSonhoTexto by remember { mutableStateOf("") }
    var valorSonho by remember { mutableStateOf(0.0) }
    var totalGastos by remember { mutableStateOf(0.0) }
    var totalGanho by remember { mutableStateOf(0.0) }

    val navController = rememberNavController()

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(text = "MENU", modifier = Modifier.padding(12.dp))

                HorizontalDivider()

                NavigationDrawerItem(
                    label = { Text("Início") },
                    selected = false,
                    onClick = {
                        navController.navigate("inicio")

                        scope.launch { drawerState.close() }
                    },
                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Gastos") },
                    selected = false,
                    onClick = {
                        navController.navigate("gastos")
                        scope.launch { drawerState.close() }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.ArrowCircleDown,
                            contentDescription = "Ícone de Gastos"
                        )
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Ganhos") },
                    selected = false,
                    onClick = {
                        navController.navigate("ganhos")
                        scope.launch { drawerState.close() }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.ArrowCircleUp,
                            contentDescription = null
                        )
                    }
                )

                // Link - Configurações
                NavigationDrawerItem(
                    label = { Text("Desejo/Sonho") },
                    selected = false,
                    onClick = {
                        navController.navigate("desejo")
                        scope.launch { drawerState.close() }
                    },
                    icon = {
                        Icon(
                            Icons.Default.CurrencyExchange,
                            contentDescription = null
                        )
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Menu") },
                    navigationIcon = {
                        IconButton(
                            onClick = { scope.launch { drawerState.open() } }
                        ) {
                            Icon(Icons.Default.Menu, contentDescription = null)
                        }
                    }
                )
            }
        ) {
            NavHost(
                navController = navController,
                startDestination = "inicio"
            ) {
                composable("inicio") {
                    Inicio(
                        sonhoDesejado = sonhoDesejado,
                        onSonhoDesejadoChange = { sonhoDesejado = it },
                        valorSonhoTexto = valorSonhoTexto,
                        onValorSonhoTextoChange = {
                            valorSonhoTexto = it
                            valorSonho = parseDoubleOrZero(it)
                        }
                    )
                }
                composable("gastos") {
                    Gastos(
                        totalGastos = totalGastos,
                        onAdicionarGasto = { valor -> totalGastos += valor }
                    )
                }
                composable("ganhos") {
                    Ganho(
                        totalGanho = totalGanho,
                        onAdicionarGanho = { valor -> totalGanho += valor }
                    )
                }
                composable("desejo") {
                    Desejo(
                        sonhoDesejado = sonhoDesejado,
                        valorSonho = valorSonho,
                        totalGastos = totalGastos,
                        totalGanho = totalGanho
                    )
                }
            }

        }

    }

}

@Composable
fun Inicio(
    sonhoDesejado: String,
    onSonhoDesejadoChange: (String) -> Unit,
    valorSonhoTexto: String,
    onValorSonhoTextoChange: (String) -> Unit,
) {

    var nomeDigitado by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Dados Iniciais",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(2.dp))

        TextField(
            value = nomeDigitado,
            onValueChange = { nomeDigitado = it },
            label = { Text("Digite seu nome ?") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = sonhoDesejado,
            onValueChange = onSonhoDesejadoChange,
            label = { Text("Informe o seu sonho ?") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = valorSonhoTexto,
            onValueChange = onValorSonhoTextoChange,
            label = { Text("Digite um valor ?") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Seja bem-vindo, $nomeDigitado!",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Valor passado: $valorSonhoTexto",
            fontSize = 18.sp
        )

    }
}

@Composable
fun Gastos(
    totalGastos: Double,
    onAdicionarGasto: (Double) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {

        Text(
            text = "Gastos",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF5F5F5)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                BotaoGasto(
                    texto = "Comida",
                    valor = 1.0,
                    onCliqueNoBotao = onAdicionarGasto
                )

                Spacer(modifier = Modifier.height(12.dp))

                BotaoGasto(
                    texto = "Gasolina",
                    valor = 5.0,
                    onCliqueNoBotao = onAdicionarGasto
                )

                Spacer(modifier = Modifier.height(12.dp))

                BotaoGasto(
                    texto = "Peças",
                    valor = 20.0,
                    onCliqueNoBotao = onAdicionarGasto
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TOTAL GASTO:",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "R$ - %.2f".format(totalGastos),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4CAF50)
                    )
                }
            }
        }
    }
}

@Composable
fun BotaoGasto(
    texto: String,
    valor: Double,
    onCliqueNoBotao: (Double) -> Unit
) {
    Button(
        onClick = { onCliqueNoBotao(valor) },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2196F3)
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = texto,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "R$ %.2f".format(valor),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun Ganho(
    totalGanho: Double,
    onAdicionarGanho: (Double) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {

        Text(
            text = "Ganhos",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF5F5F5)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                BotaoGasto(
                    texto = "Ganho Por Entrega",
                    valor = 5.0,
                    onCliqueNoBotao = onAdicionarGanho
                )

                Spacer(modifier = Modifier.height(12.dp))

                BotaoGasto(
                    texto = "Gorgeta",
                    valor = 2.0,
                    onCliqueNoBotao = onAdicionarGanho
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TOTAL GANHOS:",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "R$ %.2f".format(totalGanho),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4CAF50)
                    )
                }
            }
        }
    }
}

@Composable
fun Desejo(
    sonhoDesejado: String,
    valorSonho: Double,
    totalGastos: Double,
    totalGanho: Double,
) {
    val saldo = totalGanho - totalGastos
    val falta = valorSonho - saldo

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Desejo", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Sonho: $sonhoDesejado", fontSize = 18.sp)
        Text(text = "Meta (valor do sonho): R$ %.2f".format(valorSonho), fontSize = 18.sp)
        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Total de Gastos: R$ %.2f".format(totalGastos), fontSize = 18.sp)
        Text(text = "Total de Ganhos: R$ %.2f".format(totalGanho), fontSize = 18.sp)
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Saldo: R$ %.2f".format(saldo),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = if (saldo >= 0) Color(0xFF4CAF50) else Color(0xFFF44336)
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (valorSonho <= 0.0) {
            Text(text = "Informe um valor de meta na tela Início.", fontSize = 16.sp)
        } else if (falta > 0) {
            Text(text = "Faltam: R$ %.2f".format(falta), fontSize = 18.sp)
        } else {
            Text(text = "Você já atingiu a meta! Sobrou: R$ %.2f".format(-falta), fontSize = 18.sp)
        }
    }
}