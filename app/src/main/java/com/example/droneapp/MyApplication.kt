package com.example.droneapp

import android.app.Application
import android.content.Context
import android.util.Log
import dji.open.pilot.client.manager.ServerState
import dji.v5.common.error.IDJIError
import dji.v5.common.register.DJISDKInitEvent
import dji.v5.manager.SDKManager
import dji.v5.manager.interfaces.SDKManagerCallback

class MyApplication : Application() {

    private val TAG = this::class.simpleName

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
        // Wymagane przez DJI do załadowania zasobów SDK
        com.cySdkyc.clx.Helper.install(this)
    }

    override fun onCreate() {
        super.onCreate()

        // Inicjalizacja MSDK V5
        SDKManager.getInstance().init(this, object : SDKManagerCallback {
            override fun onInitProcess(event: DJISDKInitEvent?, totalProcess: Int) {
                Log.i(TAG, "onInitProcess: $event, postęp: $totalProcess%")
                // Po zakończeniu inicjalizacji rejestrujemy aplikację
                if (event == DJISDKInitEvent.INITIALIZE_COMPLETE) {
                    SDKManager.getInstance().registerApp()
                }
            }

            override fun onRegisterSuccess() {
                Log.i(TAG, "onRegisterSuccess: Zarejestrowano pomyślnie")
            }

            override fun onRegisterFailure(error: IDJIError?) {
                Log.e(TAG, "onRegisterFailure: ${error?.description()}")
            }

            override fun onProductConnect(productId: Int) {
                Log.i(TAG, "onProductConnect: $productId")
            }

            override fun onProductDisconnect(productId: Int) {
                Log.i(TAG, "onProductDisconnect: $productId")
            }

            override fun onProductChanged(productId: Int) {
                Log.i(TAG, "onProductChanged: $productId")
            }

            override fun onDatabaseDownloadProgress(current: Long, total: Long) {
                // Zabezpieczenie przed dzieleniem przez 0
                val progress = if (total > 0) (current * 100 / total) else 0
                Log.i(TAG, "onDatabaseDownloadProgress: $progress%")
            }

            override fun onRemoteServerStateUpdated(serverState: ServerState?) {
                Log.i(TAG, "onRemoteServerStateUpdated: $serverState")
            }

            override fun onRemoteServerCompatibleError(error: IDJIError?) {
                Log.e(TAG, "onRemoteServerCompatibleError: ${error?.description()}")
            }
        })
    }
}