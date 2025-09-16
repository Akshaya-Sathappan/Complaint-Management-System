package com.company.learningmanagement.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.company.learningmanagement.business.bean.CompliantBean;
import com.company.learningmanagement.business.bean.CompliantTypeBean;
import com.company.learningmanagement.entity.CompliantEntity;
import com.company.learningmanagement.entity.CompliantTypeEntity;

/**
 * Wrapper DAO/Service class for managing complaints and complaint types.
 * <p>
 * Provides methods to register complaints, fetch complaints by date,
 * retrieve all complaint types, and check existence by customer/type.
 * Handles conversion between business beans and entity objects.
 * </p>
 * <p>
 * Transactional behavior is applied to all methods; queries are read-only
 * unless explicitly modifying the database.
 * </p>
 * 
 * @author Akshaya Sathappan 
 * @since 1.0
 */
@Repository
@Transactional(value = "txManager")
public class CompliantDaoWrapper {

    @Autowired
    private CompliantDao compliantDao;

    @Autowired
    private CompliantTypeDao compliantTypeDao;

    @PersistenceContext
    private EntityManager manager;

    // ------------------------------------------------------------------------
    // Public Methods
    // ------------------------------------------------------------------------

    /**
     * Registers a new complaint in the database.
     * 
     * @param compliantBean the complaint data to persist
     */
    public void registerCompliantDetails(CompliantBean compliantBean) {
        CompliantEntity compliantEntity = convertCompliantBeanToEntity(compliantBean);
        compliantDao.save(compliantEntity);
    }

    /**
     * Retrieves a list of complaints within the given date range.
     * 
     * @param fromDate start date (inclusive)
     * @param toDate   end date (inclusive)
     * @return list of {@link CompliantBean} matching the date range
     */
    @Transactional(readOnly = true)
    public List<CompliantBean> getCompliantDetailsByDate(Date fromDate, Date toDate) {
        List<CompliantEntity> compliantEntities = compliantDao.getCompliantDetailsByDate(fromDate, toDate);
        return compliantEntities.stream()
                .map(CompliantDaoWrapper::convertCompliantEntityToBean)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves all complaint types available in the system.
     * 
     * @return list of {@link CompliantTypeBean}
     */
    @Transactional(readOnly = true)
    public List<CompliantTypeBean> getAllCompliantTypes() {
        List<CompliantTypeEntity> typeEntities = compliantTypeDao.findAll();
        return typeEntities.stream()
                .map(CompliantDaoWrapper::convertTypeEntityToBean)
                .collect(Collectors.toList());
    }

    /**
     * Checks whether a customer exists with the given complaint type.
     * 
     * @param customerName    name of the customer
     * @param compliantTypeId complaint type id
     * @return 1 if exists, 0 otherwise
     */
    @Transactional(readOnly = true)
    public int getCustomerByCompliantType(String customerName, int compliantTypeId) {
        CompliantEntity compliantEntity = compliantDao.getCustomerByCompliantType(customerName, compliantTypeId);
        return (compliantEntity != null) ? 1 : 0;
    }

    // ------------------------------------------------------------------------
    // Utility Conversion Methods (Bean ↔ Entity)
    // ------------------------------------------------------------------------

    /**
     * Converts a {@link CompliantTypeEntity} to {@link CompliantTypeBean}.
     */
    public static CompliantTypeBean convertTypeEntityToBean(CompliantTypeEntity entity) {
        CompliantTypeBean bean = new CompliantTypeBean();
        BeanUtils.copyProperties(entity, bean);
        return bean;
    }

    /**
     * Converts a {@link CompliantTypeBean} to {@link CompliantTypeEntity}.
     */
    public static CompliantTypeEntity convertTypeBeanToEntity(CompliantTypeBean bean) {
        CompliantTypeEntity entity = new CompliantTypeEntity();
        BeanUtils.copyProperties(bean, entity);
        return entity;
    }

    /**
     * Converts a {@link CompliantEntity} to {@link CompliantBean}.
     */
    public static CompliantBean convertCompliantEntityToBean(CompliantEntity entity) {
        CompliantBean bean = new CompliantBean();
        BeanUtils.copyProperties(entity, bean);
        return bean;
    }

    /**
     * Converts a {@link CompliantBean} to {@link CompliantEntity}.
     */
    public static CompliantEntity convertCompliantBeanToEntity(CompliantBean bean) {
        CompliantEntity entity = new CompliantEntity();
        BeanUtils.copyProperties(bean, entity);
        return entity;
    }
}
