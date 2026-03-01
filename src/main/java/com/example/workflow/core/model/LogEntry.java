package com.example.workflow.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "process_logs")
@Data
public class LogEntry {
    @Id
    private String id;
    private String processInstanceId;
    private String message;
    private LocalDateTime timestamp;

    public LogEntry() {}

    public LogEntry(String processInstanceId, String message) {
        this.processInstanceId = processInstanceId;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}
