package com.mb.common.entities;

import com.mb.common.enums.ResultFlag;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "test_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestResult extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_item_id", nullable = false)
    private OrderItem orderItem;

    @Column(nullable = false)
    private String resultValue;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ResultFlag flag;

}