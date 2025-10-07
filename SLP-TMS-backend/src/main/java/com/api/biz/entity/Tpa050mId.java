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
public class Tpa050mId implements java.io.Serializable {
    private static final long serialVersionUID = 3558950039409354456L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "usr_id", nullable = false, length = 50)
    private String usrId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa050mId entity = (Tpa050mId) o;
        return Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.usrId, entity.usrId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(houseCd, usrId);
    }

}