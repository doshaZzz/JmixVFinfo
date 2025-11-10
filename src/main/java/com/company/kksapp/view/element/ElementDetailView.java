package com.company.kksapp.view.element;

import com.company.kksapp.entity.Element;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "elements/:id", layout = MainView.class)
@ViewController(id = "Element_.detail")
@ViewDescriptor(path = "element-detail-view.xml")
@EditedEntityContainer("elementDc")
public class ElementDetailView extends StandardDetailView<Element> {
}