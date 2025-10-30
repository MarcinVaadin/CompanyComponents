package com.example.application.company.ui;

import com.example.application.company.ui.component.CompanyButton;
import com.example.application.company.ui.component.CompanyButtonBar;
import com.example.application.company.ui.component.CompanyPanel;
import com.example.application.company.ui.component.CompanyTextField;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.LumoUtility;

@Route("")
@Menu
public class CompanyView extends VerticalLayout {

    public CompanyView() {
        add(new H1("Company View"));

VerticalLayout verticallayout = new VerticalLayout();
verticallayout.addClassNames(LumoUtility.Gap.MEDIUM);
verticallayout.getElement().getThemeList().add("spacing");
CompanyPanel companypanel2 = new CompanyPanel();
companypanel2.addClassNames(LumoUtility.AlignSelf.STRETCH);
CompanyTextField firstName2 = new CompanyTextField();
firstName2.setValue("Marc");
firstName2.setLabel("First name");
firstName2.addClassNames(LumoUtility.Flex.GROW);
companypanel2.add(firstName2);
CompanyTextField lastName2 = new CompanyTextField();
lastName2.setValue("value");
lastName2.setLabel("Last name");
lastName2.addClassNames(LumoUtility.Flex.GROW);
companypanel2.add(lastName2);
CompanyTextField department2 = new CompanyTextField();
department2.setValue("value");
department2.setLabel("Department");
department2.addClassNames(LumoUtility.Flex.GROW);
companypanel2.add(department2);
CompanyTextField role2 = new CompanyTextField();
role2.setValue("value");
role2.setLabel("Role");
role2.addClassNames(LumoUtility.Flex.GROW);
companypanel2.add(role2);
CompanyTextField email2 = new CompanyTextField();
email2.setValue("value");
email2.setLabel("Email");
email2.addClassNames(LumoUtility.Flex.GROW);
companypanel2.add(email2);
CompanyTextField phone2 = new CompanyTextField();
phone2.setValue("value");
phone2.setLabel("Phone");
phone2.addClassNames(LumoUtility.Flex.GROW);
companypanel2.add(phone2);
verticallayout.add(companypanel2);
CompanyPanel companypanel3 = new CompanyPanel();
companypanel3.addClassNames(LumoUtility.AlignSelf.STRETCH);
CompanyTextField streetAddress = new CompanyTextField();
streetAddress.setValue("value");
streetAddress.setLabel("Street address");
streetAddress.addClassNames(LumoUtility.Flex.GROW);
companypanel3.add(streetAddress);
CompanyTextField zip = new CompanyTextField();
zip.setValue("value");
zip.setLabel("Zip");
zip.addClassNames(LumoUtility.Flex.GROW);
companypanel3.add(zip);
CompanyTextField city = new CompanyTextField();
city.setValue("value");
city.setLabel("City");
city.addClassNames(LumoUtility.Flex.GROW);
companypanel3.add(city);
CompanyTextField country = new CompanyTextField();
country.setValue("value");
country.setLabel("Country");
companypanel3.add(country);
verticallayout.add(companypanel3);
CompanyButtonBar companybuttonbar = new CompanyButtonBar();
CompanyButton cancel = new CompanyButton("Cancel");
cancel.setVariant("Default");
companybuttonbar.setLeft(cancel);
CompanyButton save = new CompanyButton("Save");
save.setVariant("Default");
companybuttonbar.setRight(save);
companybuttonbar.addClassNames(LumoUtility.AlignSelf.STRETCH);
verticallayout.add(companybuttonbar);
add(verticallayout);
    }



}
