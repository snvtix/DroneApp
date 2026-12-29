package com.example.droneapp

import android.app.Application
import android.content.Context
import com.cySdkyc.clx.Helper

class MyApplication : Application() {

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
        Helper.install(this)
    }

    override fun onCreate() {
        super.onCreate()
        DJIInitHelper.init(this)
    }
}