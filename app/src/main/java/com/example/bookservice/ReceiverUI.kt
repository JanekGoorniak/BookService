package com.example.bookservice

import android.content.Context.RECEIVER_EXPORTED
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun ReceiverUI()
{
    val context = LocalContext.current
    var someData by remember { mutableStateOf(emptyList<String>()) }
    val bookServiceIntent = Intent(context, BookService::class.java)
    DisposableEffect(Unit)
    {
        val receiver = BookBroadcastReceiver()
        {
            newData ->
            if(someData.contains(newData[0]))
            {
                Toast.makeText(context, "Book NOT downloaded", Toast.LENGTH_SHORT).show()
            }
            else
            {
                Toast.makeText(context, "Book downloaded", Toast.LENGTH_SHORT).show()
                someData = someData + newData
            }
        }
        val intentFilter = IntentFilter("com.example.DATA_DOWNLOADED")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
        {
            context.registerReceiver(receiver, intentFilter,RECEIVER_EXPORTED)
        }
        else
        {
            @Suppress("UnspecifiedRegisterReceiverFlag")
            context.registerReceiver(receiver, intentFilter)
        }
        onDispose()
        {
            context.unregisterReceiver(receiver)
        }
    }
    Column(modifier = Modifier.fillMaxSize().wrapContentSize(), horizontalAlignment = Alignment.CenterHorizontally)
    {
        Spacer(Modifier.size(48.dp))
        Button(onClick = {context.startService(bookServiceIntent)})
        {
            Text("Start download service")
        }
        Row()
        {
            Text("Title", Modifier.padding(8.dp).weight(15F))
            Text("WC", Modifier.padding(8.dp).weight(4F))
            Text("LC", Modifier.padding(8.dp).weight(4F))
            Text("MCW", Modifier.padding(8.dp).weight(4F))
        }
        LazyColumn(modifier = Modifier.fillMaxSize())
        {
            items(someData.withIndex().groupBy{ it.index / 4 }.map{it.value.map {it.value}})
            {
                item ->
                Row()
                {
                    Text(item[0], Modifier.padding(8.dp).weight(15F))
                    Text(item[1], Modifier.padding(8.dp).weight(4F))
                    Text(item[2], Modifier.padding(8.dp).weight(4F))
                    Text(item[3], Modifier.padding(8.dp).weight(4F))
                }
            }
        }
    }
}