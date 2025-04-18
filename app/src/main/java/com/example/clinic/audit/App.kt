package com.example.clinic.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("patient-lookup-log", "engine ready=$ok ($message)") }
    }
}
