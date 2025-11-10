package com.company.kksapp.view.coordinates;

import com.company.kksapp.entity.Coordinates;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "coordinateses/:id", layout = MainView.class)
@ViewController(id = "Coordinates.detail")
@ViewDescriptor(path = "coordinates-detail-view.xml")
@EditedEntityContainer("coordinatesDc")
public class CoordinatesDetailView extends StandardDetailView<Coordinates> {
}