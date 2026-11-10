package com.andrerinas.openheadunit.aap.protocol.messages

import com.andrerinas.openheadunit.aap.protocol.proto.Sensors
import com.google.protobuf.Message

class SpeedEvent(speedKmh: Int)
    : SensorEvent(Sensors.SensorType.CAR_SPEED_VALUE, makeProto(speedKmh)) {

    companion object {
        private fun makeProto(speedKmh: Int): Message {
            return Sensors.SensorBatch.newBuilder().also {
                it.addSpeedData(Sensors.SensorBatch.SpeedData.newBuilder().apply {
                    // km/h -> mm/s (1000000 / 3600 = 2500 / 9)
                    val speedMmPerSec = (speedKmh * 2500 / 9)
                    // 車速を Disp (speed_e3) に送信する
                    speedE3 = speedMmPerSec
                }.build())
            }.build()
        }
    }
}
