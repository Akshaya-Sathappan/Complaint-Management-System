package com.company.learningmanagement.service;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.learningmanagement.business.bean.CompliantBean;
import com.company.learningmanagement.business.bean.CompliantTypeBean;
import com.company.learningmanagement.dao.CompliantDaoWrapper;

/**
 * Implementation of {@link CompliantService} interface.
 * <p>
 * Provides business logic for managing complaints, including
 * registration, retrieval by date, and fetching available complaint types.
 * </p>
 * <p>
 * This service uses {@link CompliantDaoWrapper} for persistence operations
 * and enforces business rules such as preventing duplicate complaints by
 * the same customer for the same complaint type.
 * </p>
 * 
 * @author Akshaya Sathappan 
 * @since 1.0
 */
@Service
@Transactional(value = "txManager")
public class CompliantServiceImpl implements CompliantService {

    @Autowired
    private CompliantDaoWrapper compliantDaoWrapper;

    // ------------------------------------------------------------------------
    // Service Methods
    // ------------------------------------------------------------------------

    /**
     * Registers a new complaint after checking for duplicates.
     * 
     * @param compliantBean the complaint details
     * @throws Exception if the customer already submitted a complaint with the same type
     */
    @Override
    public void registerCompliantDetails(CompliantBean compliantBean) throws Exception {
        int status = compliantDaoWrapper.getCustomerByCompliantType(
                compliantBean.getCustomerName(),
                compliantBean.getCompliantTypeId());

        if (status == 1) {
            throw new Exception("Hi " + compliantBean.getCustomerName() +
                    ", you already submitted a complaint with the same complaint type");
        }

        compliantDaoWrapper.registerCompliantDetails(compliantBean);
    }

    /**
     * Retrieves complaints recorded within the specified date range.
     * 
     * @param fromDate start date (inclusive)
     * @param toDate   end date (inclusive)
     * @return list of {@link CompliantBean}
     */
    @Override
    @Transactional(readOnly = true)
    public List<CompliantBean> getCompliantDetailsByDate(Date fromDate, Date toDate) {
        return compliantDaoWrapper.getCompliantDetailsByDate(fromDate, toDate);
    }

    /**
     * Retrieves all available complaint types as a map of ID → Name.
     * 
     * @return map of complaint type IDs to descriptive names
     */
    @Override
    @Transactional(readOnly = true)
    public Map<Integer, String> getAllCompliantTypes() {
        List<CompliantTypeBean> typeList = compliantDaoWrapper.getAllCompliantTypes();
        return typeList.stream()
                .collect(Collectors.toMap(
                        CompliantTypeBean::getCompliantTypeId,
                        CompliantTypeBean::getCompliantTypeName
                ));
    }

}
