package com.api.biz.entity;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class Tpa012dId implements java.io.Serializable {
    private static final long serialVersionUID = -7570895915847584241L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "if_id", nullable = false, length = 50)
    private String ifId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa012dId entity = (Tpa012dId) o;
        return Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.ifId, entity.ifId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(houseCd, ifId);
    }

}