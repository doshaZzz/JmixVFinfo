package com.company.kksapp.view.element;

import com.company.kksapp.entity.Element;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "elements", layout = MainView.class)
@ViewController(id = "Element_.list")
@ViewDescriptor(path = "element-list-view.xml")
@LookupComponent("elementsDataGrid")
@DialogMode(width = "64em")
public class ElementListView extends StandardListView<Element> {
}