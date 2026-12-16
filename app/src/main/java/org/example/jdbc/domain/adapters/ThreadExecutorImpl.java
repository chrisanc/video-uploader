package org.example.jdbc.domain.adapters;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.example.jdbc.domain.ports.ThreadExecutor;

public class ThreadExecutorImpl implements ThreadExecutor {
    private final ThreadPoolExecutor poolExecutor;

    public ThreadExecutorImpl(int n) {
        // Maximum 10 threads, minimum 2. 10 sec timeout.
        // The queue is for the pending jobs to execute
        this.poolExecutor = new ThreadPoolExecutor(
            2, n, 10, TimeUnit.SECONDS, new ArrayBlockingQueue<>(n)
        );
    }

    @Override
    public void execute(Runnable runnable) {
        this.poolExecutor.execute(runnable);
    }

    @Override
    public void shutdown() {
        this.poolExecutor.shutdown();
    }
}
