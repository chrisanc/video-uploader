package org.example.jdbc.domain.ports;

public interface ThreadExecutor extends AutoCloseable {
    void execute(Runnable runnable);
}
