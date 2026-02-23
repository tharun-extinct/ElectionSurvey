package com.controller;

import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import com.model.Survey;
import com.service.SurveyService;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.ModelAndView;

//use appropriate annotation to configure SponserController as Controller
public class SurveyController {

	// use appropriate annotation
	private SurveyService service;

	// invoke the service class - submitSurvey method.
	public String submitSurvey(@ModelAttribute("survey") Survey survey, BindingResult result, ModelMap model) {
		// fill the code
		return null;
	}

	// invoke the service class - viewReport method.
	public String viewReport(ModelMap model) {
		// fill the code
		return null;

	}

	// use appropriate annotation
	public ModelAndView exceptionHandler(Exception e) {

		// fill the code
		return null;
	}

}
