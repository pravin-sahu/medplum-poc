package com.mb.common.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "test_catalogue")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestCatalogue extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(length = 100)
    private String unit;
    @Column
    private Double refRangeLow;

    @Column
    private Double refRangeHigh;

    @Column(nullable = false)
    private boolean active = true;
}