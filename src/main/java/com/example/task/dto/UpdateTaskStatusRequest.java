package com.example.task.dto;

import com.example.task.entity.TaskStatus;
import javax.validation.constraints.NotNull;

public class UpdateTaskStatusRequest {
    @NotNull(message = "状态不能为空")
    private TaskStatus status;

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
}
