package com.company.kksapp.entity;

import com.company.kksapp.services.UUIDAdapter;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.util.List;
import java.util.UUID;

@JmixEntity
@Table(name = "WS")
@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.NONE)
public class WS {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    @XmlJavaTypeAdapter(UUIDAdapter.class)
    private UUID id;

    @XmlElement
    @Column(name = "KKS_WS")
    private String kksWS;

    @JoinTable(name = "VF_WS_LINK",
            joinColumns = @JoinColumn(name = "W_S_ID"),
            inverseJoinColumns = @JoinColumn(name = "V_F_ID"))

    @XmlTransient // чтобы избежать цикличности
    @ManyToMany
    private List<VF> vFs;

    public List<VF> getVFs() {
        return vFs;
    }

    public void setVFs(List<VF> vFs) {
        this.vFs = vFs;
    }

    public String getKksWS() {
        return kksWS;
    }

    public void setKksWS(String kksWS) {
        this.kksWS = kksWS;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}