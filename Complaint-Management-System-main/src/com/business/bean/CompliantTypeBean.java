package com.company.learningmanagement.business.bean;

import java.io.Serializable;

/**
 * Represents a complaint type in the Learning Management System (LMS).
 * <p>
 * This bean is used to categorize complaints into different types
 * (e.g., product defect, service issue, billing problem).
 * </p>
 *
 * <p>
 * Typically, this bean is populated from a database table
 * such as {@code COMPLIANT_TYPE}, and is referenced by {@link CompliantBean}.
 * </p>
 *
 * @author Akshaya Sathappan
 * @since 1.0
 */
public class CompliantTypeBean implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Unique identifier for the complaint type. */
    private Integer compliantTypeId;

    /** Human-readable name of the complaint type. */
    private String compliantTypeName;

    // --------------------------------------------------------------------
    // Getters and Setters
    // --------------------------------------------------------------------

    /**
     * Gets the complaint type identifier.
     * 
     * @return complaint type id
     */
    public Integer getCompliantTypeId() {
        return compliantTypeId;
    }

    /**
     * Sets the complaint type identifier.
     * 
     * @param compliantTypeId complaint type id
     */
    public void setCompliantTypeId(Integer compliantTypeId) {
        this.compliantTypeId = compliantTypeId;
    }

    /**
     * Gets the complaint type name.
     * 
     * @return complaint type name
     */
    public String getCompliantTypeName() {
        return compliantTypeName;
    }

    /**
     * Sets the complaint type name.
     * 
     * @param compliantTypeName descriptive name of complaint type
     */
    public void setCompliantTypeName(String compliantTypeName) {
        this.compliantTypeName = compliantTypeName;
    }

}
