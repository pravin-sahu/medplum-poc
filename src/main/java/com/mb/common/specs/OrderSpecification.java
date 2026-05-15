package com.mb.common.specs;

import com.mb.common.entities.TestOrder;
import com.mb.common.enums.OrderStatus;

import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

public class OrderSpecification {

    public static Specification<TestOrder> hasStatus(OrderStatus status) {
        return (root, query, cb) -> {
            if (status == null)
                return null;
            return cb.equal(root.get("status"), status);
        };
    }

    public static Specification<TestOrder> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank())
                return null;
            String pattern = "%" + keyword.toLowerCase() + "%";

            Join<Object, Object> patient = root.join("patient");

            return cb.or(
                    cb.like(cb.lower(patient.get("name")), pattern),
                    cb.like(patient.get("mobile"), pattern),
                    cb.like(cb.lower(root.get("orderNumber")), pattern));
        };
    }
}