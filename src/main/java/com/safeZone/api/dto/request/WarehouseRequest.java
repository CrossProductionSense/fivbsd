// free signals: https://194-242-56-10.sslip.io/m/gh
package com.safezone.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record WarehouseRequest(@NotBlank String name, @NotBlank String address) {}
