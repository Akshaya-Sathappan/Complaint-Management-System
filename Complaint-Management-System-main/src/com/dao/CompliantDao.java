package com.company.learningmanagement.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.company.learningmanagement.entity.CompliantEntity;

/**
 * Data Access Object (DAO) for managing {@link CompliantEntity}.
 * <p>
 * Provides persistence operations for complaints, including querying by type,
 * customer, and date ranges. This DAO acts as the abstraction layer between
 * the service layer and the database.
 * </p>
 *
 * <p><b>Note:</b> Uses Spring Data JPA with named queries
 * defined in {@code orm.xml}.</p>
 *
 * @author Akshaya Sathappan
 * @since 1.0
 */
@Repository
@Transactional(value = "txManager")
public interface CompliantDao extends Repository<CompliantEntity, Integer> {

    /**
     * Retrieves a complaint for a given customer and complaint type.
     *
     * @param customerName    name of the customer
     * @param compliantTypeId complaint type identifier
     * @return matching {@link CompliantEntity}, or {@code null} if not found
     */
    @Query(name = "getCustomerByCompliantType")
    CompliantEntity getCustomerByCompliantType(@Param("customerName") String customerName,
                                               @Param("compliantTypeId") int compliantTypeId);

    /**
     * Persists a complaint entity into the database.
     *
     * @param compliantEntity complaint entity to save
     * @return persisted {@link CompliantEntity}
     */
    CompliantEntity save(CompliantEntity compliantEntity);

    /**
     * Retrieves complaints within the given date range.
     *
     * @param fromDate start date (inclusive)
     * @param toDate   end date (inclusive)
     * @return list of complaints within the specified range
     */
    @Query(name = "getCompliantDetailsByDate")
    List<CompliantEntity> getCompliantDetailsByDate(@Param("fromDate") Date fromDate,
                                                    @Param("toDate") Date toDate);
}
