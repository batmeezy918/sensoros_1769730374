package com.sensoros.service
import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.sensoros.sensors.*

class SensorService: Service() {
 override fun onStartCommand(i: Intent?, f: Int, id: Int): Int {
  WifiSensor.start(this)
  BleSensor.start(this)
  MotionSensor.start(this)
  return START_STICKY
 }
 override fun onBind(i: Intent?): IBinder? = null
}
