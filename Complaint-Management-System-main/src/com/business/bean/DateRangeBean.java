package com.company.learningmanagement.business.bean;

import java.io.Serializable;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

/**
 * A utility bean representing a date range filter.
 * <p>
 * This bean is commonly used for searching or filtering complaint records,
 * reports, or transactions between two given dates.
 * </p>
 *
 * <p>
 * The dates are annotated with {@link DateTimeFormat} to allow
 * proper binding from web forms using the pattern {@code dd-MM-yyyy}.
 * </p>
 *
 * Example usage in a form:
 * <pre>
 *   From Date: 01-01-2025
 *   To Date:   15-01-2025
 * </pre>
 * 
 * @author Akshaya Sathappan 
 * @since 1.0
 */
public class DateRangeBean implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Start date of the range (inclusive). */
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private Date fromDate;

    /** End date of the range (inclusive). */
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private Date toDate;

    // --------------------------------------------------------------------
    // Getters and Setters
    // --------------------------------------------------------------------

    /**
     * Gets the start date of the range.
     *
     * @return fromDate starting date
     */
    public Date getFromDate() {
        return fromDate;
    }

    /**
     * Sets the start date of the range.
     *
     * @param fromDate starting date
     */
    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }

    /**
     * Gets the end date of the range.
     *
     * @return toDate ending date
     */
    public Date getToDate() {
        return toDate;
    }

    /**
     * Sets the end date of the range.
     *
     * @param toDate ending date
     */
    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }
}
