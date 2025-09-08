package edu.rutmiit.demo.springai.dtos;

public class PredictionResponseDto {

    private double predictedPrice;

    public PredictionResponseDto(double predictedPrice) {
        this.predictedPrice = predictedPrice;
    }

    public PredictionResponseDto() {}

    public double getPredictedPrice() {
        return predictedPrice;
    }

    public void setPredictedPrice(double predictedPrice) {
        this.predictedPrice = predictedPrice;
    }
}
