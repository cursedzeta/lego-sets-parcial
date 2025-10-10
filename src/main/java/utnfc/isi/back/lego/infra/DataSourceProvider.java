package utnfc.isi.back.lego.infra;

import javax.sql.DataSource;
import org.h2.jdbcx.JdbcDataSource;

public final class DataSourceProvider {

    private static final String URL = "jdbc:h2:mem:legos;DB_CLOSE_DELAY=-1;MODE=LEGACY";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private static DataSource dataSource;

    private DataSourceProvider() {
    }

    public static DataSource getDataSource() {
        if (dataSource == null) {
            JdbcDataSource ds = new JdbcDataSource();
            ds.setURL(URL);
            ds.setUser(USER);
            ds.setPassword(PASSWORD);
            dataSource = ds;
        }
        return dataSource;
    }
}