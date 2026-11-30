package com.mwalimubank.mbimsapi.features.resource_request_management.finance_resource_request;

import com.mwalimubank.mbimsapi.core.entity.BaseEntity;
import com.mwalimubank.mbimsapi.features.resource_request_management.finance_resource_request.requested_item.RequestedItemEntity;
import com.mwalimubank.mbimsapi.features.user.UserEntity;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "finance_resource_request")
public class FinanceResourceRequestEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column()
    private String name;

    @Column()
    private String description;

    @Column(nullable = false)
    private Integer status = 0;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "created_by_id", nullable = true)
    private UserEntity createdBy;

    @OneToMany(mappedBy = "request", fetch = FetchType.LAZY)
    private List<RequestedItemEntity> items;
}
