package com.techpixe.ehr.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamResultDto {
    @JsonProperty("Decision")
    private String Decision;

    @JsonProperty("Justification")
    private String Justification;

    @JsonProperty("OverallPercentage")
    private String OverallPercentage;

    @JsonProperty("QuestionScores")
    private Map<String, Integer> QuestionScores;

    @JsonProperty("answers")
    private List<String> answers;

	public String getDecision() {
		return Decision;
	}

	public void setDecision(String decision) {
		Decision = decision;
	}

	public String getJustification() {
		return Justification;
	}

	public void setJustification(String justification) {
		Justification = justification;
	}

	public String getOverallPercentage() {
		return OverallPercentage;
	}

	public void setOverallPercentage(String overallPercentage) {
		OverallPercentage = overallPercentage;
	}

	public Map<String, Integer> getQuestionScores() {
		return QuestionScores;
	}

	public void setQuestionScores(Map<String, Integer> questionScores) {
		QuestionScores = questionScores;
	}

	public List<String> getAnswers() {
		return answers;
	}

	public void setAnswers(List<String> answers) {
		this.answers = answers;
	}
    
    
}
