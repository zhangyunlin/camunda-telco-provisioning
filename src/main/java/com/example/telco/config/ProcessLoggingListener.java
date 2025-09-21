package com.example.telco.config;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.camunda.bpm.engine.impl.history.event.HistoricActivityEvent;
import org.springframework.stereotype.Component;

@Slf4j
@Component("processLoggingListener")
public class ProcessLoggingListener implements ExecutionListener {
    @Override
    public void notify(DelegateExecution execution) {
        log.info("PROCESS_EVENT: phase={}, processInstanceId={}, activityId={}, activityName={}, businessKey={}, vars={}",
                execution.getEventName(),
                execution.getProcessInstanceId(),
                execution.getCurrentActivityId(),
                execution.getCurrentActivityName(),
                execution.getProcessBusinessKey(),
                execution.getVariables());
    }
}
