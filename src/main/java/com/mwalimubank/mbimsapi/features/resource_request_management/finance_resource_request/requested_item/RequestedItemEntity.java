package com.mwalimubank.mbimsapi.features.resource_request_management.finance_resource_request.requested_item;

import com.mwalimubank.mbimsapi.core.entity.BaseEntity;
import com.mwalimubank.mbimsapi.features.asset_management.asset.AssetEntity;
import com.mwalimubank.mbimsapi.features.resource_request_management.finance_resource_request.FinanceResourceRequestEntity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "requested_item")
public class RequestedItemEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column()
    private String name;

    @Column()
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "request_id")
    private FinanceResourceRequestEntity request;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_id")
    private AssetEntity asset;

    @Column(nullable = false)
    private Integer quantity = 1;
}