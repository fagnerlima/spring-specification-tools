package com.github.fagnerlima.springspecificationtools.sample;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tag")
public class Tag extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String description;

    private LocalDateTime createdAt;

    protected Tag() {
    }

    public Tag(String description) {
        this.description = description;
    }

    public Tag(String description, LocalDateTime createdAt) {
        this(description);
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

}
