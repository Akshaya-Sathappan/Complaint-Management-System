package com.company.learningmanagement.entity;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * JPA Entity representing a Complaint Type in the system.
 * <p>
 * Maps to the "CompliantType" table in the database. Used as a reference
 * entity for complaints to categorize them (e.g., product defect, service issue).
 * </p>
 * <p>
 * Typically referenced by {@link CompliantEntity} via {@code compliantTypeId}.
 * </p>
 * 
 * @author Akshaya Sathappan
 * @since 1.0
 */
@Entity
@Table(name = "CompliantType")
public class CompliantTypeEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Unique identifier for the complaint type. */
    @Id
    private Integer compliantTypeId;

    /** Descriptive name of the complaint type. */
    private String compliantTypeName;

    // ------------------------------------------------------------------------
    // Getters and Setters
    // ------------------------------------------------------------------------

    public Integer getCompliantTypeId() {
        return compliantTypeId;
    }

    public void setCompliantTypeId(Integer compliantTypeId) {
        this.compliantTypeId = compliantTypeId;
    }

    public String getCompliantTypeName() {
        return compliantTypeName;
    }

    public void setCompliantTypeName(String compliantTypeName) {
        this.compliantTypeName = compliantTypeName;
    }

}
