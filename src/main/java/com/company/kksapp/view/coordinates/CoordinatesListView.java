package com.company.kksapp.view.coordinates;

import com.company.kksapp.entity.Coordinates;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "coordinateses", layout = MainView.class)
@ViewController(id = "Coordinates.list")
@ViewDescriptor(path = "coordinates-list-view.xml")
@LookupComponent("coordinatesesDataGrid")
@DialogMode(width = "64em")
public class CoordinatesListView extends StandardListView<Coordinates> {
}