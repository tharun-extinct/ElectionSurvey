package com.service;

import java.util.ArrayList;
import org.springframework.stereotype.Service;
import com.model.Survey;

@Service
public class SurveyService {
	private ArrayList<Survey> surveyList = new ArrayList<Survey>();

	// add survey object into the surveyList
	public boolean submitSurvey(Survey survey) {
		surveyList.add(survey);
		return true;
	}

	public Survey viewReport() {
		if (surveyList != null && !surveyList.isEmpty()) {
			return surveyList.get(surveyList.size() - 1);
		}
		return null;
	}

	public ArrayList<Survey> getSurveyList() {
		return surveyList;
	}

	public void setSurveyList(ArrayList<Survey> surveyList) {
		this.surveyList = surveyList;
	}

}
