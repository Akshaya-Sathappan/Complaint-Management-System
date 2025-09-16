package com.company.learningmanagement.web.controller;

import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.company.learningmanagement.business.bean.CompliantBean;
import com.company.learningmanagement.service.CompliantService;

/**
 * Controller for handling complaint registration in the system.
 * <p>
 * Provides endpoints to load the complaint form, process submitted complaints,
 * populate complaint types for dropdowns, and handle exceptions at the controller level.
 * </p>
 * 
 * <p>
 * Validates complaint input and delegates business logic to {@link CompliantService}.
 * </p>
 * 
 * @author Akshaya Sathappan
 * @since 1.0
 */
@Controller
public class CompliantRegisterController {

    @Autowired
    private CompliantService compliantService;

    // ------------------------------------------------------------------------
    // Load Complaint Form
    // ------------------------------------------------------------------------

    /**
     * Loads the complaint registration form.
     * 
     * @return ModelAndView pointing to "CompliantPage" with an empty CompliantBean
     */
    @RequestMapping(value = "/loadCompliantForm.html")
    public ModelAndView loadCompliantForm() {
        return new ModelAndView("CompliantPage", "compliantBean", new CompliantBean());
    }

    // ------------------------------------------------------------------------
    // Process Complaint Form Submission
    // ------------------------------------------------------------------------

    /**
     * Processes the complaint form submission.
     * <p>
     * Validates the input, checks for duplicate complaints, and registers
     * the complaint if valid. Returns appropriate view based on validation/result.
     * </p>
     * 
     * @param bean   the submitted complaint bean
     * @param result binding result for validation errors
     * @return ModelAndView pointing to success page or back to the form
     * @throws Exception if a duplicate complaint exists or registration fails
     */
    @RequestMapping(value = "/processCompliantForm.html", method = RequestMethod.POST)
    public ModelAndView processCompliantForm(
            @ModelAttribute("compliantBean") @Valid CompliantBean bean,
            BindingResult result) throws Exception {

        ModelAndView mv = new ModelAndView();

        if (result.hasErrors()) {
            mv.setViewName("CompliantPage");
        } else {
            compliantService.registerCompliantDetails(bean);
            mv.setViewName("Success");
            mv.addObject("message", "Hi " + bean.getCustomerName() + ", your complaint was successfully registered.");
        }

        return mv;
    }

    // ------------------------------------------------------------------------
    // Model Attributes for Dropdowns
    // ------------------------------------------------------------------------

    /**
     * Populates all available complaint types for dropdowns in the JSP.
     * 
     * @return Map of complaint type IDs to descriptive names
     */
    @ModelAttribute("types")
    public Map<Integer, String> getAllCompliantTypes() {
        return compliantService.getAllCompliantTypes();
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
