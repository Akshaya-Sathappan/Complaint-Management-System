package com.company.learningmanagement.business.bean;

import java.util.Date;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;

import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * Represents a complaint record in the Learning Management System (LMS).
 * <p>
 * This bean is used for form binding, validation, and data transfer
 * between controller and persistence layers.
 * </p>
 *
 * <p>
 * Validation annotations ensure data integrity:
 * <ul>
 *   <li>{@code @NotBlank} for required strings</li>
 *   <li>{@code @NotNull} for mandatory fields</li>
 *   <li>{@code @Past} to enforce past dates</li>
 *   <li>{@code @DateTimeFormat} for date binding</li>
 * </ul>
 * </p>
 *
 * @author Akshaya Sathappan
 * @since 1.0
 */
public class CompliantBean {

    /** Unique identifier for the complaint. */
    private Integer compliantId;

    /** Name of the customer filing the complaint. */
    @NotBlank(message = "Please Enter Customer Name")
    private String customerName;

    /** Optional description of the complaint. */
    private String description;

    /** 
     * Date on which the incident occurred. 
     * Must be a past date, formatted as {@code dd-MM-yyyy}.
     */
    @NotNull(message = "Please Enter Date of Incidence")
    @Past(message = "Date of Incidence must be past date")
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private Date dateOfIncidence;

    /** Financial loss amount due to the incident. */
    @NotNull(message = "Please mention total amount of loss you have suffered through this incident")
    private Double amount;

    /** Complaint type identifier (foreign key reference). */
    @NotNull(message = "Please Enter Customer Type")
    private Integer compliantTypeId;

    // --------------------------------------------------------------------
    // Getters and Setters
    // --------------------------------------------------------------------

    /**
     * Gets the complaint identifier.
     * @return complaint id
     */
    public Integer getCompliantId() {
        return compliantId;
    }

    /**
     * Sets the complaint identifier.
     * @param compliantId complaint id
     */
    public void setCompliantId(Integer compliantId) {
        this.compliantId = compliantId;
    }

    /**
     * Gets the customer name.
     * @return customer name
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * Sets the customer name.
     * @param customerName name of the customer
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * Gets the description of the complaint.
     * @return description text
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the complaint.
     * @param description complaint description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the date of incidence.
     * @return date of incidence
     */
    public Date getDateOfIncidence() {
        return dateOfIncidence;
    }

    /**
     * Sets the date of incidence.
     * @param dateOfIncidence date when incident occurred
     */
    public void setDateOfIncidence(Date dateOfIncidence) {
        this.dateOfIncidence = dateOfIncidence;
    }

    /**
     * Gets the financial loss amount.
     * @return amount lost
     */
    public Double getAmount() {
        return amount;
    }

    /**
     * Sets the financial loss amount.
     * @param amount loss amount
     */
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    /**
     * Gets the complaint type identifier.
     * @return complaint type id
     */
    public Integer getCompliantTypeId() {
        return compliantTypeId;
    }

    /**
     * Sets the complaint type identifier.
     * @param compliantTypeId complaint type id
     */
    public void setCompliantTypeId(Integer compliantTypeId) {
        this.compliantTypeId = compliantTypeId;
    }

}
