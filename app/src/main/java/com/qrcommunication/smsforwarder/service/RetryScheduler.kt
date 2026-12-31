package com.qrcommunication.smsforwarder.service

import com.qrcommunication.smsforwarder.domain.rules.Channel

/**
 * Schedules a later, automatic re-send of a failed forwarding record.
 * Kept as an interface so the forwarding logic does not depend on WorkManager
 * (Dependency Inversion) and can be unit-tested with a fake.
 */
interface RetryScheduler {
    /**
     * @param attempt 0-based index of the retry being scheduled (0 = first retry).
     * @param channel channel of the record; internet channels (Telegram, webhook) only
     *   run once the device is online, so offline time does not use up attempts.
     * @param immediate skip the back-off delay (used when the first send waits for a network).
     * @return true if a retry was scheduled, false if the retry policy is exhausted.
     */
    fun scheduleRetry(
        recordId: Long,
        attempt: Int,
        channel: Channel = Channel.SMS,
        immediate: Boolean = false,
    ): Boolean
}
