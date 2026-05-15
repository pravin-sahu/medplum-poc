

package com.mb.common.specs;

import com.mb.common.entities.TestCatalogue;
import org.springframework.data.jpa.domain.Specification;

public class TestCatalogueSpecification {

   
    public static Specification<TestCatalogue> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) return null;
            String pattern = "%" + keyword.toLowerCase() + "%";
            return cb.or(
                cb.like(cb.lower(root.get("name")), pattern),
                cb.like(cb.lower(root.get("code")), pattern)
            );
        };
    }

    
    public static Specification<TestCatalogue> isActive(Boolean active) {
        return (root, query, cb) -> {
            if (active == null) return null;
            return cb.equal(root.get("active"), active);
        };
    }

   
    public static Specification<TestCatalogue> isQualitative(Boolean qualitative) {
        return (root, query, cb) -> {
            if (qualitative == null) return null;
            if (qualitative) {
                return cb.isNull(root.get("refRangeLow"));
            }
            return cb.isNotNull(root.get("refRangeLow"));
        };
    }
}