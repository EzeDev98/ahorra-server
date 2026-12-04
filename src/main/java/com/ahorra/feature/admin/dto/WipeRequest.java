package com.ahorra.feature.admin.dto;

import com.ahorra.feature.admin.web.AdminResetController;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Body for the data wipe endpoint. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WipeRequest {

    private String confirmation;
}