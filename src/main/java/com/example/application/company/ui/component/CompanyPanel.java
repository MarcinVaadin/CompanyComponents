package com.example.application.company.ui.component;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasLabel;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.shared.SlotUtils;

public class CompanyPanel extends FormLayout {

    public CompanyPanel() {
        getStyle().setBorder("1px solid purple").setBorderRadius("5px");
    }

    @Override
    public void add(Component... components) {
        for (Component c : components) {
            FormItem formItem = new FormItem(new Component[]{c});
            if (c instanceof HasLabel withLabel) {
                SlotUtils.addToSlot(this, "label", new NativeLabel(withLabel.getLabel()));
            }
            super.add(new Component[]{formItem});
        }
    }
}
