package com.example.application.company.ui.component;

import com.vaadin.flow.component.button.Button;

public class CompanyButton extends Button {

    public CompanyButton() {}

    public CompanyButton(String text) {
        setText(text);
        getStyle().setBorder("1px solid purple").setBorderRadius("5px");
    }

    public void setVariant(String variant) {
        addClassName(variant);
        if ("danger".equals(variant)) {
            getStyle().setColor("red");
        }
    }

}
