package edu.robson.experiments.mariadb.sakila;

import org.apache.commons.dbcp2.DriverManagerConnectionFactory;
import org.apache.commons.dbcp2.PoolableConnection;
import org.apache.commons.dbcp2.PoolableConnectionFactory;
import org.apache.commons.dbcp2.PoolingDataSource;
import org.apache.commons.pool2.impl.GenericObjectPool;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.flywaydb.core.Flyway;
import org.jooq.DSLContext;
import org.jooq.SQLDialect;
import org.jooq.impl.DefaultDSLContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testcontainers.containers.MariaDBContainer;

import javax.sql.DataSource;

public class EmbeddedMariaDb {

    public static final String DOCKER_IMAGE = "mariadb:12.0.2";
    public static final String DEFAULT_USER = "dbuser";
    public static final String DEFAULT_PASSWORD = "dbsecret";
    public static final String DEFAULT_DBNAME = "sakila";

    private static final Logger log = LoggerFactory.getLogger(EmbeddedMariaDb.class);

    private final String username;
    private final String password;
    private final String dbName;

    protected DataSource dataSource;
    protected GenericObjectPool<PoolableConnection> connectionPool;
    protected DSLContext ctx;
    private MariaDBContainer<?> mariadb;

    public EmbeddedMariaDb() {
        this(DEFAULT_USER, DEFAULT_PASSWORD, DEFAULT_DBNAME);
    }

    public EmbeddedMariaDb(
            final String username,
            final String password,
            final String dbName) {
        this.username = username;
        this.password = password;
        this.dbName = dbName;
    }

    public static GenericObjectPool<PoolableConnection> createObjectPool(
            final String url,
            final String username,
            final String password) {
        var connectionFactory = new DriverManagerConnectionFactory(url, username, password);

        var poolableConnectionFactory = new PoolableConnectionFactory(connectionFactory, null);
        poolableConnectionFactory.setValidationQuery("SELECT 1");

        final GenericObjectPoolConfig<PoolableConnection> config = new GenericObjectPoolConfig<>();
        config.setTestOnBorrow(true);
        config.setMaxTotal(10);

        var objectPool = new GenericObjectPool<>(poolableConnectionFactory, config);
        poolableConnectionFactory.setPool(objectPool);
        return objectPool;
    }

    public void start() {
        createEmbeddedMariaDb();
        schemaVersioning();
        jooqDslContext();
    }

    protected void createEmbeddedMariaDb() {
        try {
            mariadb = new MariaDBContainer<>(DOCKER_IMAGE)
                    .withUsername(username)
                    .withPassword(password)
                    .withDatabaseName(dbName);
            mariadb.start();
            log.info("MariaDB started: {} as {}", mariadb.getJdbcUrl(), username);

            connectionPool = createObjectPool(mariadb.getJdbcUrl(), mariadb.getUsername(), mariadb.getPassword());
            dataSource = new PoolingDataSource<>(connectionPool);
            log.debug("MariaDB pooling data source created");
        } catch (Exception e) {
            log.error("Could not start MariaDB", e);
        }
    }

    protected void schemaVersioning() {
        var fw = Flyway.configure()
                .dataSource(dataSource)
                .createSchemas(true)
                .load();

        var migrateResult = fw.migrate();
        log.info("Flyway success: {}, migrated: {}", migrateResult.success, migrateResult.migrationsExecuted);
    }

    protected void jooqDslContext() {
        ctx = new DefaultDSLContext(dataSource, SQLDialect.MARIADB);
    }

    public void stop() {
        if (mariadb != null && mariadb.isRunning())
            mariadb.stop();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getDbName() {
        return dbName;
    }

    public String getJdbcUrl() {
        return mariadb != null ? mariadb.getJdbcUrl() : null;
    }

    public String getContainerIp() {
        return mariadb != null ? mariadb.getHost() : null;
    }

    public DataSource getDataSource() {
        return dataSource;
    }

    public GenericObjectPool<PoolableConnection> getConnectionPool() {
        return connectionPool;
    }
}
