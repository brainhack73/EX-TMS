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
public class Tpa041dId implements java.io.Serializable {
    private static final long serialVersionUID = 3008095024230910574L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "com_id", nullable = false, length = 10)
    private String comId;

    @Column(name = "biz_fld_cd", nullable = false, length = 5)
    private String bizFldCd;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa041dId entity = (Tpa041dId) o;
        return Objects.equals(this.bizFldCd, entity.bizFldCd) &&
                Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.comId, entity.comId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bizFldCd, houseCd, comId);
    }

}