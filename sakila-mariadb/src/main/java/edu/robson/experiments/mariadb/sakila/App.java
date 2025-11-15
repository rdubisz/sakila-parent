package edu.robson.experiments.mariadb.sakila;

import edu.robson.experiments.mariadb.sakila.query.DictionaryQueries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * MariaDB test app.
 */
public class App {

    public static final String APP_NAME = "mariadb-app";

    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        log.info("Starting {}", APP_NAME);

        var db = new EmbeddedMariaDb();
        db.start();

        // Do something
        DictionaryQueries queries = new DictionaryQueries(db.ctx);
        queries.listCategory().forEach(c -> log.info("" + c));

        log.info("Closing {}", APP_NAME);
        db.stop();

        log.info("Finished {}", APP_NAME);
        System.exit(0);
    }

}
