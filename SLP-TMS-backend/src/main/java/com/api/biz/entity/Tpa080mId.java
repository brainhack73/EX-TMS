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
public class Tpa080mId implements java.io.Serializable {
    private static final long serialVersionUID = 8986063567683513902L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "com_cd", nullable = false, length = 10)
    private String comCd;

    @Column(name = "pg_id", nullable = false, length = 20)
    private String pgId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa080mId entity = (Tpa080mId) o;
        return Objects.equals(this.comCd, entity.comCd) &&
                Objects.equals(this.pgId, entity.pgId) &&
                Objects.equals(this.houseCd, entity.houseCd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comCd, pgId, houseCd);
    }

}