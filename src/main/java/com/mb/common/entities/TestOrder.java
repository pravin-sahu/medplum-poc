package com.mb.common.entities;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.mb.common.enums.OrderStatus;

@Entity
@Table(name = "test_orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestOrder extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String orderNumber;       

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private LocalDateTime collectedAt;  

    @Column
    private LocalDateTime reportedAt;   

    @Column
    private String cancelReason;        

    @OneToMany(mappedBy = "testOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @Version                           
    private Long version;

   
}