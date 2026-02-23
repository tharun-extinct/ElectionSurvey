package com.service;

import java.util.ArrayList;
import com.model.Survey;

//use appropriate annotation to configure SurveyService as a Service
public class SurveyService {
	private ArrayList<Survey> surveyList = new ArrayList<Survey>();

	// add survey object into the surveyList
	public boolean submitSurvey(Survey survey) {

		// fill the code
		return false;
	}

	public Survey viewReport() {
		// fill the code
		return null;
	}

	public ArrayList<Survey> getSurveyList() {
		return surveyList;
	}

	public void setSurveyList(ArrayList<Survey> surveyList) {
		this.surveyList = surveyList;
	}

}
