package edu.robson.experiments.mariadb.sakila.webui.view;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;

@PageTitle("About")
@Route(value = "about", layout = MainView.class)
@RouteAlias(value = "", layout = MainView.class)
public class AboutView extends VerticalLayout {

    private H1 title;
    private Label description;

    public AboutView() {
        title = new H1("About");
        description = new Label("Sakila UI app");

        setMargin(true);
        setHorizontalComponentAlignment(Alignment.CENTER, title, description);

        add(title, description);
    }

}
