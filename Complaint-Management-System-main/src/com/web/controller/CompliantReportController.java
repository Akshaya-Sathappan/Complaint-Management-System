package com.company.learningmanagement.web.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.company.learningmanagement.business.bean.CompliantBean;
import com.company.learningmanagement.business.bean.DateRangeBean;
import com.company.learningmanagement.service.CompliantService;

/**
 * Controller for generating complaint reports in the system.
 * <p>
 * Provides endpoints to load the report form, fetch complaints within
 * a specified date range, and handle exceptions at the controller level.
 * </p>
 * 
 * <p>
 * Delegates business logic to {@link CompliantService}.
 * </p>
 * 
 * @author Akshaya Sathappan
 * @since 1.0
 */
@Controller
public class CompliantReportController {

    @Autowired
    private CompliantService compliantService;

    // ------------------------------------------------------------------------
    // Load Complaint Report Form
    // ------------------------------------------------------------------------

    /**
     * Loads the complaint report form with empty date range.
     * 
     * @return ModelAndView pointing to "CompliantReport" with empty DateRangeBean
     */
    @RequestMapping(value = "/loadCompliantReport.html")
    public ModelAndView loadCompliantReport() {
        return new ModelAndView("CompliantReport", "dateRangeBean", new DateRangeBean());
    }

    // ------------------------------------------------------------------------
    // Fetch Complaint Details by Date Range
    // ------------------------------------------------------------------------

    /**
     * Retrieves complaints recorded within the specified date range.
     * 
     * @param dateRange the date range for filtering complaints
     * @return ModelAndView pointing to "ShowCompliantDetails" with complaint list
     */
    @RequestMapping(value = "/getDetails.html", method = RequestMethod.POST)
    public ModelAndView getCompliantDetailsByDate(@ModelAttribute("dateRangeBean") DateRangeBean dateRange) {
        List<CompliantBean> compliants = compliantService.getCompliantDetailsByDate(
                dateRange.getFromDate(), dateRange.getToDate());

        ModelAndView mv = new ModelAndView("ShowCompliantDetails");
        mv.addObject("compliants", compliants);
        return mv;
    }

    // ------------------------------------------------------------------------
    // Exception Handling
    // ------------------------------------------------------------------------

    /**
     * Handles all exceptions occurring in this controller.
     * 
     * @param exception the exception thrown
     * @return ModelAndView pointing to "GeneralizedExceptionHandlerPage"
     *         with exception details
     */
    @ExceptionHandler(value = Exception.class)
    public ModelAndView handleAllExceptions(Exception exception) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("GeneralizedExceptionHandlerPage");
        modelAndView.addObject("message", exception.getMessage());
        modelAndView.addObject("exception", exception);
        return modelAndView;
    }
}
