package br.com.joingreen.dto;

import jakarta.validation.constraints.NotBlank;

public class FeedbackDTO {

    @NotBlank
    private String feedback;

    public FeedbackDTO() {
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}
