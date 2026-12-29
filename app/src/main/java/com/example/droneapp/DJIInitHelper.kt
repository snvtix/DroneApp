package com.example.droneapp

import android.content.Context
import android.util.Log
import dji.open.pilot.client.manager.ServerState
import dji.v5.common.error.IDJIError
import dji.v5.common.register.DJISDKInitEvent
import dji.v5.manager.SDKManager
import dji.v5.manager.interfaces.SDKManagerCallback

object DJIInitHelper {
    private const val TAG = "DJIInitHelper"

    fun init(context: Context) {
        SDKManager.getInstance().init(context, object : SDKManagerCallback {
            override fun onRegisterSuccess() {
                Log.i(TAG, "onRegisterSuccess")
            }

            override fun onRegisterFailure(error: IDJIError?) {
                Log.e(TAG, "onRegisterFailure: ${error?.description()}")
            }

            override fun onProductDisconnect(productId: Int) {
                Log.i(TAG, "onProductDisconnect: $productId")
            }

            override fun onProductConnect(productId: Int) {
                Log.i(TAG, "onProductConnect: $productId")
            }

            override fun onProductChanged(productId: Int) {
                Log.i(TAG, "onProductChanged: $productId")
            }

            override fun onInitProcess(event: DJISDKInitEvent?, totalProcess: Int) {
                Log.i(TAG, "onInitProcess: $event, $totalProcess")
                if (event == DJISDKInitEvent.INITIALIZE_COMPLETE) {
                    SDKManager.getInstance().registerApp()
                }
            }

            override fun onDatabaseDownloadProgress(current: Long, total: Long) {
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