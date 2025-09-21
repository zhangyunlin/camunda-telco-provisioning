package com.example.telco.web;

import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.history.HistoricActivityInstance;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/process")
@RequiredArgsConstructor
public class ProcessController {

    private final RuntimeService runtimeService;
    private final HistoryService historyService;

    @PostMapping("/start")
    public ResponseEntity<Map<String, Object>> start(@RequestBody Map<String, Object> payload) {
        String businessKey = (String) payload.getOrDefault("orderId", "ORDER-" + System.currentTimeMillis());
        var pi = runtimeService.startProcessInstanceByKey("telco-plan-provisioning", businessKey, payload);
        return ResponseEntity.ok(Map.of(
                "processInstanceId", pi.getProcessInstanceId(),
                "businessKey", businessKey
        ));
    }

    @GetMapping("/{processInstanceId}/history")
    public ResponseEntity<List<HistoricActivityInstance>> history(@PathVariable String processInstanceId) {
        var list = historyService.createHistoricActivityInstanceQuery()
                .processInstanceId(processInstanceId)
                .orderByHistoricActivityInstanceStartTime().asc()
                .list();
        return ResponseEntity.ok(list);
    }
}
