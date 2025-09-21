package com.example.telco.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("checkEligibilityDelegate")
public class CheckEligibilityDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String customerId = (String) execution.getVariable("customerId");
        String planCode = (String) execution.getVariable("planCode");
        // Simple mock rule: block "BLACKLIST" customer or plan "INVALID"
        boolean eligible = customerId != null && !customerId.startsWith("BLACKLIST") && !"INVALID".equals(planCode);
        execution.setVariable("eligible", eligible);
        log.info("ELIGIBILITY: customerId={}, planCode={}, eligible={}", customerId, planCode, eligible);
    }
}
