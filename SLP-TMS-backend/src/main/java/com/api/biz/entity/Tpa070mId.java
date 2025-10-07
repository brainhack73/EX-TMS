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
public class Tpa070mId implements java.io.Serializable {
    private static final long serialVersionUID = -1225855358684830763L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "com_cd", nullable = false, length = 10)
    private String comCd;

    @Column(name = "log_seq_no", nullable = false)
    private Long logSeqNo;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa070mId entity = (Tpa070mId) o;
        return Objects.equals(this.comCd, entity.comCd) &&
                Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.logSeqNo, entity.logSeqNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comCd, houseCd, logSeqNo);
    }

}