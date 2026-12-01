package com.routechain.driver

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class DemoOrder(
    val platform: String,
    val route: String,
    val detourKm: Double,
    val extraMinutes: Int,
    val score: Int,
)

private val demoOrders = listOf(
    DemoOrder("哈啰顺风车", "人民广场 → 虹桥机场", 6.4, 12, 92),
    DemoOrder("滴答出行", "徐家汇 → 嘉定新城", 8.1, 18, 84),
    DemoOrder("高德顺风车", "普陀 → 主行程终点", 3.2, 7, 78),
)

@Composable
fun RouteChainApp() {
    var tripSummary by remember { mutableStateOf("上海站 → 苏州中心") }
    var selectedIndex by remember { mutableStateOf<Int?>(null) }

    MaterialTheme {
        Scaffold(topBar = {
            Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                Text("路链司机", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(tripSummary, style = MaterialTheme.typography.bodyMedium)
            }
        }) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("智能行程", style = MaterialTheme.typography.titleMedium)
                            OutlinedTextField(tripSummary, { tripSummary = it }, label = { Text("行程") }, modifier = Modifier.fillMaxWidth())
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                AssistChip(onClick = {}, label = { Text("最大绕行 10 公里") })
                                AssistChip(onClick = {}, label = { Text("最多加时 25 分钟") })
                            }
                        }
                    }
                }
                item {
                    Text("推荐订单", style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 8.dp))
                }
                items(demoOrders.indices.toList()) { index ->
                    val order = demoOrders[index]
                    Card(onClick = { selectedIndex = index }, Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(order.platform, fontWeight = FontWeight.Bold)
                                Text(order.route)
                                Text("绕行 ${order.detourKm} 公里 · 增加 ${order.extraMinutes} 分钟")
                            }
                            Badge(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                                Text("${order.score}", Modifier.padding(6.dp))
                            }
                        }
                    }
                }
            }
        }
    }

    selectedIndex?.let { index ->
        val order = demoOrders[index]
        AlertDialog(
            onDismissRequest = { selectedIndex = null },
            title = { Text(order.route) },
            text = { Text("${order.platform}\n预计绕行 ${order.detourKm} 公里，增加 ${order.extraMinutes} 分钟。推荐分 ${order.score}。请确认是否跳转平台接单。") },
            confirmButton = { TextButton(onClick = { selectedIndex = null }) { Text("确认接单") } },
            dismissButton = { TextButton(onClick = { selectedIndex = null }) { Text("取消") } }
        )
    }
}
