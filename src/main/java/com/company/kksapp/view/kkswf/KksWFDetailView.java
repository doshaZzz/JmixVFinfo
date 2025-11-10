package com.company.kksapp.view.kkswf;

import com.company.kksapp.entity.KksWF;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "kksWFs/:id", layout = MainView.class)
@ViewController(id = "KksWF.detail")
@ViewDescriptor(path = "kks-wf-detail-view.xml")
@EditedEntityContainer("kksWFDc")
public class KksWFDetailView extends StandardDetailView<KksWF> {
}