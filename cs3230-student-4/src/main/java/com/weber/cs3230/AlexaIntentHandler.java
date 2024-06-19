package com.weber.cs3230;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlexaIntentHandler {
    private final Logger log = LoggerFactory.getLogger(this.getClass());
    private MetricsRecorder metricsRecorder;

    @Autowired
    public AlexaIntentHandler(MetricsRecorder metricsRecorder) {
        this.metricsRecorder = metricsRecorder;
    }

    public String handleIntent(String intentName) throws NoAvailableAnswerException {
        log.info("Received intent: " + intentName);
        AlexaIntent intent = AlexaIntent.fromString(intentName);
        if (intent == null) {
            log.warn("Could not find matching enum for intent: " + intentName);
            return null;
        }

        log.info("Found matching enum for intent: " + intent);
        metricsRecorder.recordEvent(intentName);

        String answer = intent.getAnswerGenerator().generateAnswer();
        if (answer == null) {
            throw new NoAvailableAnswerException(intent);
        }

        return answer;
    }
}