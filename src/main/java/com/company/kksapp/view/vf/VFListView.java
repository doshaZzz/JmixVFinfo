package com.company.kksapp.view.vf;

import com.company.kksapp.entity.VF;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "vFs", layout = MainView.class)
@ViewController(id = "VF.list")
@ViewDescriptor(path = "vf-list-view.xml")
@LookupComponent("vFsDataGrid")
@DialogMode(width = "64em")
public class VFListView extends StandardListView<VF> {
}