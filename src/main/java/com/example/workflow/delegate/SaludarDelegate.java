package com.example.workflow.delegate;

import com.example.workflow.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component("saludarDelegate")
public class SaludarDelegate implements JavaDelegate {

    @Autowired
    private LogService logService;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String taskName = execution.getCurrentActivityName();
        String message = "Actividad ejecutada: " + taskName;
        log.info("Procesando: {}", message);

        try {
            logService.saveLog(execution.getProcessInstanceId(), message);
        } catch (Exception e) {
            log.error("ERROR AL GUARDAR EN MONGO: {}", e.getMessage());
        }
    }
}
