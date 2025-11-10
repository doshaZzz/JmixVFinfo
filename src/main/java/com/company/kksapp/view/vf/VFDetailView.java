package com.company.kksapp.view.vf;

import com.company.kksapp.entity.VF;
import com.company.kksapp.services.XmlExportService;
import com.company.kksapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.model.InstanceContainer;
import io.jmix.flowui.view.*;
import io.jmix.flowui.component.textarea.JmixTextArea;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "vFs/:id", layout = MainView.class)
@ViewController(id = "VF.detail")
@ViewDescriptor(path = "vf-detail-view.xml")
@EditedEntityContainer("vFDc")
public class VFDetailView extends StandardDetailView<VF> {

    @Autowired
    private XmlExportService xmlExportService;

    @ViewComponent
    private InstanceContainer<VF> vFDc;

    @ViewComponent
    private JmixTextArea xmlTextArea;

    @Subscribe
    public void onReady(final ReadyEvent event) {
        VF vf = vFDc.getItemOrNull(); // безопасно: не будет эксепшена, если нет данных
        if (vf != null) {
            String xml = xmlExportService.exportVFtoXML(vf);
            xmlTextArea.setValue(xml);
        } else {
            xmlTextArea.setValue(""); // дефолтное значение, если нет объекта
        }
    }
}