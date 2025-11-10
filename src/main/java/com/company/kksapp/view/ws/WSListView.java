package com.company.kksapp.view.ws;

import com.company.kksapp.entity.WS;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "wses", layout = MainView.class)
@ViewController(id = "WS.list")
@ViewDescriptor(path = "ws-list-view.xml")
@LookupComponent("wsesDataGrid")
@DialogMode(width = "64em")
public class WSListView extends StandardListView<WS> {
}