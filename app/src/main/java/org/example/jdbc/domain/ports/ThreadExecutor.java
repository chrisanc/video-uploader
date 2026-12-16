package org.example.jdbc.domain.ports;

public interface ThreadExecutor {
    void execute(Runnable runnable);
    void shutdown();
}
