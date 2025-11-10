package com.company.kksapp.entity;

import com.company.kksapp.services.UUIDAdapter;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.util.UUID;

@JmixEntity
@Table(name = "KKS_WF")
@XmlRootElement
@XmlAccessorType(XmlAccessType.NONE)
@Entity
public class KksWF {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    @XmlJavaTypeAdapter(UUIDAdapter.class)
    private UUID id;

    @XmlElement
    @Column(name = "KKS_WS")
    private String kksWS;

    @XmlElement
    @Column(name = "AGR_CODE")
    private String agrCode;

    @XmlElement
    @Column(name = "LVL")
    private String lvl;

    @XmlTransient // не сериализуем ссылку на родителя
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "kksVF")
    private VF vF;

    @InstanceName
    @DependsOnProperties({"kksWS", "agrCode", "lvl"})
    public String getInstanceName() {
        return kksWS + agrCode + lvl;
    }

    public VF getVF() {
        return vF;
    }

    public void setVF(VF vF) {
        this.vF = vF;
    }

    public String getLvl() {
        return lvl;
    }

    public void setLvl(String lvl) {
        this.lvl = lvl;
    }

    public String getAgrCode() {
        return agrCode;
    }

    public void setAgrCode(String agrCode) {
        this.agrCode = agrCode;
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