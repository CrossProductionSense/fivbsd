// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.safezone.api.dto.request;

import jakarta.validation.constraints.NotBlank;

// Не указал status НАМЕРЕНО!!!! Так как в БД поставиться по умолчанию ACTIVE
public record CellRequest(@NotBlank int warehouseId, @NotBlank int row, @NotBlank int column, @NotBlank String size) {}
