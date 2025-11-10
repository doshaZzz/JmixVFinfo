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
@Table(name = "ELEMENT_", indexes = {
        @Index(name = "IDX_ELEMENT__SIGNAL", columnList = "SIGNAL_ID"),
        @Index(name = "IDX_ELEMENT__COORDINATE", columnList = "COORDINATE_ID"),
        @Index(name = "IDX_ELEMENT__V_F", columnList = "V_F_ID")
})

@XmlRootElement
@XmlAccessorType(XmlAccessType.NONE)
@Entity(name = "Element_")
public class Element {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    @XmlJavaTypeAdapter(UUIDAdapter.class)
    private UUID id;

    @XmlElement
    @Column(name = "TYPE_EQ")
    private String typeEq;

    @XmlElement
    @JoinColumn(name = "SIGNAL_ID")
    @OneToOne(fetch = FetchType.LAZY)
    private Signal signal;

    @XmlTransient // чтобы не было циклической сериализации!
    @JoinColumn(name = "COORDINATE_ID")
    @OneToOne(fetch = FetchType.LAZY)
    private Coordinates coordinate;

    @XmlTransient // чтобы не было циклической сериализации!
    @JoinColumn(name = "V_F_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private VF vF;


    @InstanceName
    @DependsOnProperties({"typeEq", "signal", "coordinate", "vF"})
    public String getInstanceName() {
        return typeEq + " " +signal+ " " +coordinate+ " " +vF;
    }

    public VF getVF() {
        return vF;
    }

    public void setVF(VF vF) {
        this.vF = vF;
    }

    @JoinTable(name = "GROUPE_ELEMENT_ELEMENT_LINK",
            joinColumns = @JoinColumn(name = "ELEMENT_ID"),
            inverseJoinColumns = @JoinColumn(name = "GROUPE_ELEMENT_ID"))


    public Coordinates getCoordinate() {
        return coordinate;
    }

    public void setCoordinate(Coordinates coordinate) {
        this.coordinate = coordinate;
    }

    public Signal getSignal() {
        return signal;
    }

    public void setSignal(Signal signal) {
        this.signal = signal;
    }

    public String getTypeEq() {
        return typeEq;
    }

    public void setTypeEq(String typeEq) {
        this.typeEq = typeEq;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}