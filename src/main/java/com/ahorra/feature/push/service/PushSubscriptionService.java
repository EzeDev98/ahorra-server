package com.ahorra.feature.push.service;

import com.ahorra.feature.push.dto.PushSubscriptionRequest;

/** Registers and removes a user's devices and reads or changes their reminder setting. */
public interface PushSubscriptionService {

    void subscribe(Long userId, PushSubscriptionRequest request);

    void unsubscribe(Long userId, String endpoint);

    boolean isReminderEnabled(Long userId);

    void setReminderEnabled(Long userId, boolean enabled);
}
