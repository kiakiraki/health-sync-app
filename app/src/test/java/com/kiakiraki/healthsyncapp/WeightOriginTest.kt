package com.kiakiraki.healthsyncapp

import com.kiakiraki.healthsyncapp.health.HealthConnectManager
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WeightOriginTest {

    @Test
    fun `RingConn profile weight is not treated as a measurement`() {
        assertFalse(HealthConnectManager.isMeasuredWeightOrigin("com.gdjztech.ringconn"))
    }

    @Test
    fun `scale and other origins are treated as measurements`() {
        assertTrue(HealthConnectManager.isMeasuredWeightOrigin("jp.co.omron.healthcare.omron_connect"))
        assertTrue(HealthConnectManager.isMeasuredWeightOrigin("com.fitbit.FitbitMobile"))
        assertTrue(HealthConnectManager.isMeasuredWeightOrigin(""))
    }
}
