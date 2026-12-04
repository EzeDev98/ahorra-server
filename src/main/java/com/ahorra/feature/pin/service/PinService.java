package com.ahorra.feature.pin.service;

import com.ahorra.feature.pin.dto.ChangePinRequest;
import com.ahorra.feature.pin.dto.PinRequest;
import com.ahorra.feature.pin.dto.PinStatusResponse;
import com.ahorra.feature.pin.dto.VerifyPinRequest;

/** Sets, changes, checks, removes and resets the signed-in user's app-lock PIN. */
public interface PinService {

    PinStatusResponse status();

    PinStatusResponse setPin(PinRequest request);

    PinStatusResponse changePin(ChangePinRequest request);

    void verifyPin(VerifyPinRequest request);

    PinStatusResponse removePin(VerifyPinRequest request);

    PinStatusResponse resetPin(PinRequest request);

    void markFreshLogin(Long userId);
}
