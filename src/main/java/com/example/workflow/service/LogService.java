package com.example.workflow.service;

import com.example.workflow.core.model.LogEntry;
import com.example.workflow.repository.LogRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LogService {

    @Autowired
    private LogRepository logRepository;

    public void saveLog(final String processInstanceId, final String message) {
        final LogEntry entry = new LogEntry(processInstanceId, message);
        logRepository.save(entry);
        log.info("Log guardado en MongoDB: {}", message);
    }
}
