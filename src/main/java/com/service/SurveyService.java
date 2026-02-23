package com.service;

import java.util.ArrayList;
import org.springframework.stereotype.Service;
import com.exception.InvalidSurveyException;
import com.model.Survey;

@Service
public class SurveyService {
	private ArrayList<Survey> surveyList = new ArrayList<Survey>();

	// add survey object into the surveyList
	public boolean submitSurvey(Survey survey) throws InvalidSurveyException {
		boolean status = false;
		for (Survey s : surveyList) {
			if (s.getEmailId().equalsIgnoreCase(survey.getEmailId())) {
				throw new InvalidSurveyException("Survey already submitted for " + survey.getEmailId());
			}
		}
		surveyList.add(survey);
		status = true;
		return status;
	}

	public Survey viewReport() {
		Survey result = null;
		if (surveyList != null && !surveyList.isEmpty()) {
			result = surveyList.get(surveyList.size() - 1);
		}
		return result;
	}

	public ArrayList<Survey> getSurveyList() {
		return surveyList;
	}

	public void setSurveyList(ArrayList<Survey> surveyList) {
		this.surveyList = surveyList;
	}

}
