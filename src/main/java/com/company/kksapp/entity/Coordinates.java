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
@Table(name = "COORDINATES")
@XmlRootElement
@XmlAccessorType(XmlAccessType.NONE)
@Entity
public class Coordinates {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    @XmlJavaTypeAdapter(UUIDAdapter.class)
    private UUID id;


    @XmlElement
    @Column(name = "X")
    private Float x;

    @XmlElement
    @Column(name = "Y")
    private Float y;

    @XmlTransient // не сериализуем ссылку на родителя
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "coordinate")
    private Element element;

    @InstanceName
    @DependsOnProperties({"x", "y"})
    public String getInstanceName() {
        return "x = " + x + "; y = " + y + ";";
    }

    public Element getElement() {
        return element;
    }

    public void setElement(Element element) {
        this.element = element;
    }

    public Float getY() {
        return y;
    }

    public void setY(Float y) {
        this.y = y;
    }

    public Float getX() {
        return x;
    }

    public void setX(Float x) {
        this.x = x;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}