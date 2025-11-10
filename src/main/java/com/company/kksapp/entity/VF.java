package com.company.kksapp.entity;

import com.company.kksapp.services.UUIDAdapter;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.util.List;
import java.util.UUID;

@JmixEntity
@Table(name = "VF", indexes = {
        @Index(name = "IDX_VF_KKS_VF", columnList = "KKS_VF_ID")
})

@XmlRootElement
@XmlAccessorType(XmlAccessType.NONE)
@Entity
public class VF {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    @XmlJavaTypeAdapter(UUIDAdapter.class)
    private UUID id;

    @XmlElementWrapper(name = "elements")
    @XmlElement(name = "element")
    @OneToMany(mappedBy = "vF")
    private List<Element> element;

    @XmlTransient
    @JoinColumn(name = "KKS_VF_ID")
    @OneToOne(fetch = FetchType.LAZY)
    private KksWF kksVF;

    @JoinTable(name = "VF_WS_LINK",
            joinColumns = @JoinColumn(name = "V_F_ID", referencedColumnName = "ID"),
            inverseJoinColumns = @JoinColumn(name = "W_S_ID", referencedColumnName = "ID"))

    @XmlElementWrapper(name = "wsList")
    @XmlElement(name = "ws")
    @ManyToMany
    private List<WS> ws;

    public List<Element> getElement() {
        return element;
    }

    public void setElement(List<Element> element) {
        this.element = element;
    }


    public void setWs(List<WS> ws) {
        this.ws = ws;
    }

    public List<WS> getWs() {
        return ws;
    }

    public void setKksVF(KksWF kksVF) {
        this.kksVF = kksVF;
    }

    public KksWF getKksVF() {
        return kksVF;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}