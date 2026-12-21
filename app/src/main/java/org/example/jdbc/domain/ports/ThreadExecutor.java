package org.example.jdbc.domain.ports;

import java.util.concurrent.Executor;

public interface ThreadExecutor extends AutoCloseable, Executor {
    @Override
    void execute(Runnable runnable);
}
