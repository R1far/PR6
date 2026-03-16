package org.example;

public class ExecutionProfiler {
    // Хранит время начала отсчета
    private long startTime;

    public void start() {
        startTime = System.currentTimeMillis();
    }

    // Рассчитывает разницу между временем вызова start() и текущим моментом
    public void stopAndReport(String taskName) {
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("[PROFILER] " + taskName + " заняло " + duration + " мс.");
    }
}