package com.example.telco.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("chargePaymentDelegate")
public class ChargePaymentDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        // Simulate payment auth/charge
        execution.setVariable("paymentStatus", "AUTHORIZED");
        log.info("PAYMENT: orderId={}, status={}", orderId, "AUTHORIZED");
    }
}
