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
public class Tpa054hId implements java.io.Serializable {
    private static final long serialVersionUID = 6259220535511823601L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "usr_id", nullable = false, length = 50)
    private String usrId;

    @Column(name = "seq", nullable = false)
    private Integer seq;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa054hId entity = (Tpa054hId) o;
        return Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.usrId, entity.usrId) &&
                Objects.equals(this.seq, entity.seq);
    }

    @Override
    public int hashCode() {
        return Objects.hash(houseCd, usrId, seq);
    }

}