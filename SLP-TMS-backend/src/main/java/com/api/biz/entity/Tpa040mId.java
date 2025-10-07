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
public class Tpa040mId implements java.io.Serializable {
    private static final long serialVersionUID = -3250069825499914715L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "com_id", nullable = false, length = 10)
    private String comId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa040mId entity = (Tpa040mId) o;
        return Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.comId, entity.comId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(houseCd, comId);
    }

}