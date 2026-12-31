package com.qrcommunication.smsforwarder.domain.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ChannelTest {

    @Test
    fun onlyInternetChannels_needInternet() {
        assertFalse(Channel.SMS.needsInternet)
        assertTrue(Channel.TELEGRAM.needsInternet)
        assertTrue(Channel.WEBHOOK.needsInternet)
    }

    @Test
    fun channelOf_parsesStoredNames_andFallsBackToSms() {
        assertEquals(Channel.WEBHOOK, channelOf("WEBHOOK"))
        assertEquals(Channel.TELEGRAM, channelOf("TELEGRAM"))
        assertEquals(Channel.SMS, channelOf("SMS"))
        assertEquals(Channel.SMS, channelOf("SOMETHING_OLD"))
        assertEquals(Channel.SMS, channelOf(null))
    }
}
