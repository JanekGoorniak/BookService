package com.example.bookservice

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class BookBroadcastReceiver(private val onDataReceived: (List<String>)->Unit) : BroadcastReceiver()
{
    override fun onReceive(context: Context?, intent: Intent?)
    {
        if(intent?.action == "com.example.DATA_DOWNLOADED")
        {
            Log.d("BookBroadcastReceiver","Data downloaded")
            val dataList = intent.getStringArrayListExtra("DATA_LIST")
            if(dataList != null)
            {
                onDataReceived(dataList)
            }
        }
    }

}