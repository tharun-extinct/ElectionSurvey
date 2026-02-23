package com.model;

//USe appropriate annotation
public class Survey {
	// fill the code
	private String name;
//fill the code
	private String emailId;
	private float ratingForBKJ;
	private float ratingForCFG;
	private float ratingForOthers;

	public String getName() {
		return name;
	}

	public float getRatingForBKJ() {
		return ratingForBKJ;
	}

	public void setRatingForBKJ(float ratingForBKJ) {
		this.ratingForBKJ = ratingForBKJ;
	}

	public float getRatingForCFG() {
		return ratingForCFG;
	}

	public void setRatingForCFG(float ratingForCFG) {
		this.ratingForCFG = ratingForCFG;
	}

	public float getRatingForOthers() {
		return ratingForOthers;
	}

	public void setRatingForOthers(float ratingForOthers) {
		this.ratingForOthers = ratingForOthers;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

}
