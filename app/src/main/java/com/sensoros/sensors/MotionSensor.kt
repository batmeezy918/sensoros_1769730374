package com.sensoros.sensors
import android.content.Context
import android.hardware.*

object MotionSensor {
 fun start(ctx: Context) {
  val sm = ctx.getSystemService(Context.SENSOR_SERVICE) as SensorManager
  val accel = sm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
 }
}
