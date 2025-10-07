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
public class Tpa051dId implements java.io.Serializable {
    private static final long serialVersionUID = 2358782832713488820L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "usr_id", nullable = false, length = 50)
    private String usrId;

    @Column(name = "biz_fld_cd", nullable = false, length = 5)
    private String bizFldCd;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa051dId entity = (Tpa051dId) o;
        return Objects.equals(this.bizFldCd, entity.bizFldCd) &&
                Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.usrId, entity.usrId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bizFldCd, houseCd, usrId);
    }

}