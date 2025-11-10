package com.company.kksapp.view.kkswf;

import com.company.kksapp.entity.KksWF;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "kksWFs", layout = MainView.class)
@ViewController(id = "KksWF.list")
@ViewDescriptor(path = "kks-wf-list-view.xml")
@LookupComponent("kksWFsDataGrid")
@DialogMode(width = "64em")
public class KksWFListView extends StandardListView<KksWF> {
}