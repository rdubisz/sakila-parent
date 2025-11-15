package edu.robson.experiments.mariadb.sakila.webui;

import com.vaadin.flow.component.dependency.NpmPackage;
import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Service entry point
 */
@SpringBootApplication
@Theme(value = "sakilaui")
@NpmPackage(value = "line-awesome", version = "1.3.0")
public class SakilaWebUiApp implements AppShellConfigurator {

    private static final Logger log = LoggerFactory.getLogger(SakilaWebUiApp.class);

    public static void main(String[] args) {
        log.info("SakilaWebUi starting");
        SpringApplication.run(SakilaWebUiApp.class);
    }
}
