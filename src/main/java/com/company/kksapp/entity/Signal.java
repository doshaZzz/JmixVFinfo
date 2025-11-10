package com.company.kksapp.entity;

import com.company.kksapp.services.UUIDAdapter;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.util.UUID;

@JmixEntity
@Table(name = "SIGNAL_")
@Entity(name = "Signal_")
@XmlRootElement
@XmlAccessorType(XmlAccessType.NONE)
public class Signal {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    @XmlJavaTypeAdapter(UUIDAdapter.class)
    private UUID id;

    @XmlElement
    @Column(name = "KKS")
    private String kks;

    @XmlElement
    @Column(name = "TYPE_SIGNAL")
    private String typeSignal;

    @XmlElement
    @Column(name = "GATE")
    private Integer gate;

    @XmlElement
    @Column(name = "PRIORITY_GROUPE")
    private String priorityGroupe;

    @XmlTransient // чтобы избежать цикличности
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "signal")
    private Element element;

    @InstanceName
    public String getInstanceName() {
        return kks;
    }

    public String getKks() {
        return kks;
    }

    public void setKks(String kks) {
        this.kks = kks;
    }

    public Element getElement() {
        return element;
    }

    public void setElement(Element element) {
        this.element = element;
    }

    public String getPriorityGroupe() {
        return priorityGroupe;
    }

    public void setPriorityGroupe(String priorityGroupe) {
        this.priorityGroupe = priorityGroupe;
    }

    public Integer getGate() {
        return gate;
    }

    public void setGate(Integer gate) {
        this.gate = gate;
    }

    public String getTypeSignal() {
        return typeSignal;
    }

    public void setTypeSignal(String typeSignal) {
        this.typeSignal = typeSignal;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}