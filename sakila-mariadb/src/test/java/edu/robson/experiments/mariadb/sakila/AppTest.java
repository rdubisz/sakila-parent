package edu.robson.experiments.mariadb.sakila;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Unit test for simple App. */
public class AppTest {

  private static final Logger log = LoggerFactory.getLogger(AppTest.class);

  /** Rigorous Test :-) */
  @Test
  public void shouldAnswerWithTrue() {
    log.info("Hello world");
    assertTrue(true);
  }
}
