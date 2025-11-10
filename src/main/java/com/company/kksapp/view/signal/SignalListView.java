package com.company.kksapp.view.signal;

import com.company.kksapp.entity.Signal;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "signals", layout = MainView.class)
@ViewController(id = "Signal_.list")
@ViewDescriptor(path = "signal-list-view.xml")
@LookupComponent("signalsDataGrid")
@DialogMode(width = "64em")
public class SignalListView extends StandardListView<Signal> {
}