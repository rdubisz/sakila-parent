package edu.robson.experiments.mariadb.sakila;

import edu.robson.experiments.mariadb.entity.sakila.tables.pojos.Category;
import edu.robson.experiments.mariadb.sakila.query.DictionaryQueries;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EmbeddedMariaDbTest {

    private final EmbeddedMariaDb db = new EmbeddedMariaDb();

    @Before
    public void setUp() throws Exception {
        db.start();
    }

    @After
    public void tearDown() throws Exception {
        db.stop();
    }

    @Test
    public void testListCategory() {
        final DictionaryQueries queries = new DictionaryQueries(db.ctx);
        List<Category> categories = queries.listCategory();
        assertNotNull(categories);
        assertEquals(16, categories.size());
        //Returns sorted results, so it will be consistent
        Category category0 = categories.getFirst();
        assertEquals("Action", category0.name());
    }

}