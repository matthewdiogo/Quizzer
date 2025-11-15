package database2.quizproject.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import javax.sql.DataSource;

import org.postgresql.ds.PGSimpleDataSource;

public class DbConnection {
  private DataSource ds;

  public DbConnection() {
    try {
      ds = createDataSource();
    }
    catch (IOException ioe) {
      throw new RuntimeException(ioe);
    }
  }

  private Properties initProperties() throws IOException {
    try (FileInputStream fis = new FileInputStream("db.properties")) {
      Properties authProps = new Properties();
      authProps.load(fis);
      return authProps;
    }
  }

  private DataSource createDataSource() throws IOException {
    Properties authProps = initProperties();

    PGSimpleDataSource pgds = new PGSimpleDataSource();
    pgds.setUrl(authProps.getProperty("dburl"));
    pgds.setUser(authProps.getProperty("username"));
    pgds.setPassword(authProps.getProperty("password"));

    return pgds;
  }

  public Connection getConnection() throws SQLException { // changed to public from protected
    return ds.getConnection();
  }




}
