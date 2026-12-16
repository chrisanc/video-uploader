package org.example.jdbc.domain.adapters;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

import org.example.jdbc.domain.ports.ConnectionPool;

public class ConnectionPoolImpl implements ConnectionPool {
    // Total concurrent operations allowed
    private final BlockingQueue<Connection> queue;
    private final Semaphore semaphore;

    public ConnectionPoolImpl(Map<String, String> env, int n) throws SQLException {
        this.semaphore = new Semaphore(n);
        this.queue = new ArrayBlockingQueue<>(n);

        // Eagerly load the connections into the queue (no matter if we're not using them yet)
        while (this.queue.remainingCapacity() > 0) {
            queue.add(
                DriverManager.getConnection(
                    env.get("DATABASE_URL"),
                    env.get("DATABASE_USER"),
                    env.get("DATABASE_PWD")
                )
            );
        }
    }

    @Override
    public Connection getConnection() throws InterruptedException {
        semaphore.acquire();
        Connection value = queue.poll();
        return value;
    }

    @Override
    public void setConnection(Connection conn) {
        queue.add(conn);
        semaphore.release();
    }

    @Override
    public void close() throws Exception {
        while (!queue.isEmpty()) {
            queue.poll().close();
        }
    }
}
