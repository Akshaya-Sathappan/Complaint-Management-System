package com.company.learningmanagement.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

/**
 * JPA Entity representing a Complaint record in the system.
 * <p>
 * Maps to the "Compliant" table in the database. Used for persistence
 * operations and integration with the DAO layer.
 * </p>
 * <p>
 * Each complaint references a complaint type via {@link CompliantTypeEntity}.
 * </p>
 * 
 * @author Akshaya Sathappan 
 * @since 1.0
 */
@Entity
@Table(name = "Compliant")
public class CompliantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Unique identifier for the complaint. Auto-generated. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer compliantId;

    /** Name of the customer filing the complaint. */
    private String customerName;

    /** Description of the complaint. */
    private String description;

    /** Date of the incident. Only date part is persisted. */
    @Temporal(TemporalType.DATE)
    private Date dateOfIncidence;

    /** Amount lost due to the incident. */
    private Double amount;

    /** Complaint type identifier (foreign key reference). */
    private Integer compliantTypeId;

    // ------------------------------------------------------------------------
    // Getters and Setters
    // ------------------------------------------------------------------------

    public Integer getCompliantId() {
        return compliantId;
    }

    public void setCompliantId(Integer compliantId) {
        this.compliantId = compliantId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDateOfIncidence() {
        return dateOfIncidence;
    }

    public void setDateOfIncidence(Date dateOfIncidence) {
        this.dateOfIncidence = dateOfIncidence;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Integer getCompliantTypeId() {
        return compliantTypeId;
    }

    public void setCompliantTypeId(Integer compliantTypeId) {
        this.compliantTypeId = compliantTypeId;
    }

}
