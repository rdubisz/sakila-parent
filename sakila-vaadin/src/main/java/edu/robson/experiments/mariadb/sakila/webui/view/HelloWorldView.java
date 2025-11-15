package edu.robson.experiments.mariadb.sakila.webui.view;

import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;

@PageTitle("Hello World")
@Route(value = "hello", layout = MainView.class)
public class HelloWorldView extends HorizontalLayout {

    private TextField input;
    private Button actionButton;

    public HelloWorldView() {
        input = new TextField("Notification second");
        actionButton = new Button("Notify second");
        actionButton.addClickListener(e -> Notification.show("Info: " + input.getValue()));
        actionButton.addClickShortcut(Key.ENTER);

        setMargin(true);
        setVerticalComponentAlignment(Alignment.END, input, actionButton);

        add(input, actionButton);
    }

}
