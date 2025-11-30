package com.senseOfCode.springAi.entity;

import java.util.List;

public class MathsSolutionFormat {
	// in all the cases
	private String question;
	//if it is using one
	private String formula;
	// if question is related to geometry
	private String diagram;
	//explain the steps to reach the answer in step by step format as step 1 step 2 and so on
	private List<String> explanation;
	//just the answer key
	private String answer;
	
	public String getQuestion() {
		return question;
	}
	public void setQuestion(String question) {
		this.question = question;
	}
	public String getFormula() {
		return formula;
	}
	public void setFormula(String formula) {
		this.formula = formula;
	}
	public String getDiagram() {
		return diagram;
	}
	public void setDiagram(String  diagram) {
		this.diagram = diagram;
	}
	public List<String> getExplanation() {
		return explanation;
	}
	public void setExplanation(List<String> explanation) {
		this.explanation = explanation;
	}
	public String getAnswer() {
		return answer;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
	}
	
	@Override
	public String toString() {
		return "MathsSolutionFormat [question=" + question + ", formula=" + formula + ", diagram=" + diagram
				+ ", explanation=" + explanation + ", answer=" + answer + "]";
	}
}
