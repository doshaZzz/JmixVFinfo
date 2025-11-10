package com.company.kksapp.view.signal;

import com.company.kksapp.entity.Signal;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "signals/:id", layout = MainView.class)
@ViewController(id = "Signal_.detail")
@ViewDescriptor(path = "signal-detail-view.xml")
@EditedEntityContainer("signalDc")
public class SignalDetailView extends StandardDetailView<Signal> {
}