package com.example.task.dto;

public class TaskStatisticsResponse {
    private final long total;
    private final long todo;
    private final long inProgress;
    private final long completed;

    public TaskStatisticsResponse(long total, long todo, long inProgress, long completed) {
        this.total = total;
        this.todo = todo;
        this.inProgress = inProgress;
        this.completed = completed;
    }

    public long getTotal() { return total; }
    public long getTodo() { return todo; }
    public long getInProgress() { return inProgress; }
    public long getCompleted() { return completed; }
}
