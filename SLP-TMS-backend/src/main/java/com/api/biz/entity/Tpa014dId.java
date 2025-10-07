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
public class Tpa014dId implements java.io.Serializable {
    private static final long serialVersionUID = -8739076226352960092L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "biz_fld_cd", nullable = false, length = 5)
    private String bizFldCd;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa014dId entity = (Tpa014dId) o;
        return Objects.equals(this.bizFldCd, entity.bizFldCd) &&
                Objects.equals(this.houseCd, entity.houseCd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bizFldCd, houseCd);
    }

}