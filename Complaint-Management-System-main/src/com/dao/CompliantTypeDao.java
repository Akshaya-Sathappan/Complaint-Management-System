package com.company.learningmanagement.dao;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.Repository;

import com.company.learningmanagement.entity.CompliantTypeEntity;

/**
 * Data Access Object (DAO) for managing {@link CompliantTypeEntity}.
 * <p>
 * Provides methods to fetch complaint type information from the database.
 * Typically used to populate dropdowns or reference data in forms.
 * </p>
 * 
 * Transactional behavior is read-only as this DAO is for query operations.
 * 
 * @author Akshaya Sathappan 
 * @since 1.0
 */
@Repository
@Transactional(value = "txManager", readOnly = true)
public interface CompliantTypeDao extends Repository<CompliantTypeEntity, Integer> {

    /**
     * Retrieves all complaint types from the database.
     * 
     * @return list of {@link CompliantTypeEntity}
     */
    List<CompliantTypeEntity> findAll();

}
