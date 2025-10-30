package com.example.application.company.ui.component;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class CompanyButtonBar extends HorizontalLayout {

    private HorizontalLayout left =  new HorizontalLayout();
    private HorizontalLayout right = new HorizontalLayout();

    public CompanyButtonBar() {
        add(left, right);
        setWidthFull();
        setPadding(true);
        setJustifyContentMode(JustifyContentMode.BETWEEN);
        getStyle().setBorder("1px solid purple").setBorderRadius("5px");
    }

    public void addLeft(Component left) {
    }

    public void addRight(Component right) {
    }

    public void setLeft(Component... components) {
        left.removeAll();
        left.add(components);
    }

    public void setRight(Component... components) {
        right.removeAll();
        right.add(components);
    }

}
