package com.example.carehome.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("reception-scan-in", "engine ready=$ok ($message)") }
    }
}
