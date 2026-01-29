package com.sensoros.sensors
import android.bluetooth.*
import android.bluetooth.le.*
import android.content.Context
import android.util.Log

object BleSensor {
 fun start(ctx: Context) {
  val scanner = BluetoothAdapter.getDefaultAdapter().bluetoothLeScanner
  scanner.startScan(object: ScanCallback() {
   override fun onScanResult(t:Int, r: ScanResult) {
    Log.d("SENSOR", "BLE: " + r.device.address)
   }
  })
 }
}
