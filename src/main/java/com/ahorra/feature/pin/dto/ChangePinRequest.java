package com.ahorra.feature.pin.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Body for changing a PIN: the old PIN and the new one, entered twice. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChangePinRequest {
    private String oldPin;
    private String pin;
    private String confirmPin;
}
