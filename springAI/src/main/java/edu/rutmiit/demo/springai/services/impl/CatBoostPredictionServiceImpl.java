package edu.rutmiit.demo.springai.services.impl;

import ai.catboost.CatBoostError;
import ai.catboost.CatBoostModel;
import ai.catboost.CatBoostPredictions;
import edu.rutmiit.demo.springai.dtos.PredictionRequestDto;
import edu.rutmiit.demo.springai.dtos.PredictionResponseDto;
import edu.rutmiit.demo.springai.services.PredictionService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class CatBoostPredictionServiceImpl implements PredictionService {

    private static final Logger logger = LoggerFactory.getLogger(CatBoostPredictionServiceImpl.class);
    private CatBoostModel model;
    private final String modelPath = "/catboost_mexico_housing_improved.cbm";

    @PostConstruct
    public void init() {
        try {
            model = CatBoostModel.loadModel(getClass().getResourceAsStream(modelPath));
        } catch (IOException e) {
            throw new RuntimeException("Could not load CatBoost model from " + modelPath, e);
        } catch (CatBoostError e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public PredictionResponseDto predict(PredictionRequestDto requestDto) {
        // Категориальные признаки
        String[] catFeatures = new String[] {
                requestDto.getProperty_type(),
                requestDto.getPlaces(),
                requestDto.getCurrency()
        };

        // Числовые признаки
        float[] numFeatures = new float[] {
                (float) requestDto.getSurface_total_in_m2(),
                (float) requestDto.getSurface_covered_in_m2(),
                (float) requestDto.getPrice_aprox_usd(),
                (float) requestDto.getPrice_aprox_local_currency()
        };

        try {
            CatBoostPredictions prediction = model.predict(numFeatures, catFeatures);
            double predictedValue = prediction.get(0, 0);
            logger.info("Model returned prediction: {}", predictedValue);
            return new PredictionResponseDto(predictedValue);
        } catch (Exception e) {
            throw new RuntimeException("Failed to get prediction", e);
        }
    }
}
