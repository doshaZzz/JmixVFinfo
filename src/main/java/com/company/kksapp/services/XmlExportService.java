package com.company.kksapp.services;

import com.company.kksapp.entity.VF;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import org.springframework.stereotype.Service;

import java.io.StringWriter;

@Service
public class XmlExportService {
    public String exportVFtoXML(VF vf) {
        try {
            JAXBContext context = JAXBContext.newInstance(VF.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            StringWriter stringWriter = new StringWriter();
            marshaller.marshal(vf, stringWriter);
            return stringWriter.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "<error>Failed to generate XML: " + e.getMessage() + "</error>";
        }
    }
}
