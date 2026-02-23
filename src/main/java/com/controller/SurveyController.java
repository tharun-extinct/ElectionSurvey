package com.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.exception.InvalidSurveyException;
import com.model.Survey;
import com.service.SurveyService;

@Controller
public class SurveyController {

	@Autowired
	private SurveyService service;

	@RequestMapping(value = { "/", "/index" })
	public String index() {
		return "index";
	}

	@RequestMapping(value = "/showPage", method = RequestMethod.GET)
	public String showPage(@ModelAttribute("survey") Survey survey) {
		return "showPage";
	}

	// invoke the service class - submitSurvey method.
	@RequestMapping(value = "/showPage", method = RequestMethod.POST)
	public String submitSurvey(@ModelAttribute("survey") @Valid Survey survey, BindingResult result, ModelMap model)
			throws InvalidSurveyException {
		String view = "showPage";
		if (!result.hasErrors()) {
			boolean status = service.submitSurvey(survey);
			model.addAttribute("status", status);
		}
		return view;
	}

	// invoke the service class - viewReport method.
	@RequestMapping(value = "/viewReport", method = RequestMethod.GET)
	public String viewReport(ModelMap model) {
		model.addAttribute("survey", service.viewReport());
		model.addAttribute("surveyList", service.getSurveyList());
		return "viewReport";
	}

	@ExceptionHandler(Exception.class)
	public ModelAndView exceptionHandler(Exception e) {
		ModelAndView mav = new ModelAndView("exceptionPage");
		mav.addObject("exception", e.getMessage());
		return mav;
	}

}
