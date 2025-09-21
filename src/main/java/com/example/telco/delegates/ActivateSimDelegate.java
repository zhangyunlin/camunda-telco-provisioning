package com.example.telco.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("activateSimDelegate")
public class ActivateSimDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String msisdn = (String) execution.getVariable("msisdn");
        // Simulate network activation
        execution.setVariable("activationStatus", "ACTIVATED");
        log.info("ACTIVATION: msisdn={}, status={}", msisdn, "ACTIVATED");
    }
}
