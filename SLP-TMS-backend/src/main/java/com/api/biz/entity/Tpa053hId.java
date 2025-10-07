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
public class Tpa053hId implements java.io.Serializable {
    private static final long serialVersionUID = -5993417056904988401L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "lg_seq_no", nullable = false)
    private Long lgSeqNo;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa053hId entity = (Tpa053hId) o;
        return Objects.equals(this.lgSeqNo, entity.lgSeqNo) &&
                Objects.equals(this.houseCd, entity.houseCd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lgSeqNo, houseCd);
    }

}