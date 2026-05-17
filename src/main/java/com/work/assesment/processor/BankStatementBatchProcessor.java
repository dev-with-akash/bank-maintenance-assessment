package com.work.assesment.processor;

import com.work.assesment.model.StatementRecord;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class BankStatementBatchProcessor {
    // FIX: processedCount++ is not thread-safe in multi-threaded execution
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records) {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);

                // FIX: AtomicInteger provides thread-safe increment
                processedCount.incrementAndGet();
            });
        }
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.MINUTES);
        } catch (InterruptedException e) {

            // FIX: Restore interrupted thread state
            Thread.currentThread().interrupt();
        }
    }
    public int getProcessedCount() {
        return processedCount.get();
    }
    // Existing method in original implementation
    private void processRecord(StatementRecord record) {
    }
}