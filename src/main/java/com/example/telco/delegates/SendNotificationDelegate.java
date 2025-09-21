package com.example.telco.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("sendNotificationDelegate")
public class SendNotificationDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String contact = (String) execution.getVariable("contact");
        log.info("NOTIFY: contact={}, message={}", contact, "Your plan has been provisioned.");
    }
}
