package com.company.kksapp.view.ws;

import com.company.kksapp.entity.WS;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "wses/:id", layout = MainView.class)
@ViewController(id = "WS.detail")
@ViewDescriptor(path = "ws-detail-view.xml")
@EditedEntityContainer("wSDc")
public class WSDetailView extends StandardDetailView<WS> {
}