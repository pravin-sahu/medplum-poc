package com.mb.common.specs;

import com.mb.common.entities.Patient;
import com.mb.common.enums.Gender;

import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

public class PatientSpecification {

    
    public static Specification<Patient> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) return null;
            String pattern = "%" + keyword.toLowerCase() + "%";
            return cb.or(
                cb.like(cb.lower(root.get("name")), pattern),
                cb.like(root.get("mobile"), pattern)
            );
        };
    }

    
    public static Specification<Patient> hasGender(Gender gender) {
        return (root, query, cb) -> {
            if (gender == null) return null;
            return cb.equal(root.get("gender"), gender);
        };
    }


}