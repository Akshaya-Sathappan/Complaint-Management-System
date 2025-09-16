package com.company.learningmanagement.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.company.learningmanagement.business.bean.CompliantBean;

/**
 * Service interface for managing complaints in the system.
 * <p>
 * Provides methods for registering complaints, retrieving complaints
 * within a date range, and fetching available complaint types.
 * </p>
 * 
 * <p>
 * Implementations should handle transaction management, validation,
 * and any business rules associated with complaints.
 * </p>
 * 
 * @author Akshaya Sathappan
 * @since 1.0
 */
public interface CompliantService {

    /**
     * Registers a new complaint in the system.
     * <p>
     * This method should perform any necessary validation and persist
     * the complaint using the DAO layer.
     * </p>
     * 
     * @param compliantBean the complaint details to register
     * @throws Exception if registration fails due to validation or persistence errors
     */
    void registerCompliantDetails(CompliantBean compliantBean) throws Exception;

    /**
     * Retrieves a list of complaints recorded between the specified dates.
     * 
     * @param fromDate start date (inclusive)
     * @param toDate   end date (inclusive)
     * @return list of {@link CompliantBean} objects matching the date range
     */
    List<CompliantBean> getCompliantDetailsByDate(Date fromDate, Date toDate);

    /**
     * Retrieves all available complaint types in the system.
     * 
     * @return a map of complaint type IDs to their descriptive names
     */
    Map<Integer, String> getAllCompliantTypes();
}
