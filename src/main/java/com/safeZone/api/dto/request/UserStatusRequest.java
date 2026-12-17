// free signals: https://194-242-56-10.sslip.io/m/gh
package com.safezone.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import com.safezone.domain.enums.UserStatus;

public record UserStatusRequest(@NotBlank UserStatus status) {}
