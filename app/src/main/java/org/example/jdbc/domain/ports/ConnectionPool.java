package org.example.jdbc.domain.ports;

import java.sql.Connection;

public interface ConnectionPool {
    Connection getConnection() throws InterruptedException;
    void setConnection(Connection conn);
}
