package com.mwalimubank.mbimsapi.features.resource_request_management.requested_item.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@Data
public class CreateRequestedItemDTO {

    @NotNull(message = "Asset ID is required")
    private Long assetId;
    private Integer quantity ;
    private BigDecimal amount ;
}