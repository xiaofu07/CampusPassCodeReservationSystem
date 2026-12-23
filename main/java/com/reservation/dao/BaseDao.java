package com.reservation.dao;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;

public class BaseDao {
    protected final DataSource dataSource;

    public BaseDao() {
        DataSource resolvedDataSource;
        try {
            Context context = new InitialContext();
            resolvedDataSource = (DataSource) context.lookup("java:comp/env/jdbc/myDB");
        } catch (NamingException ne) {
            throw new IllegalStateException("Unable to find JNDI data source java:comp/env/jdbc/myDB", ne);
        }
        dataSource = resolvedDataSource;
    }

    public Connection getConnection() throws Exception {
        return dataSource.getConnection();
    }
}
