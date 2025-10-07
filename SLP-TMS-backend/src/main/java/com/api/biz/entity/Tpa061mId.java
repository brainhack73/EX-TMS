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
public class Tpa061mId implements java.io.Serializable {
    private static final long serialVersionUID = -2099908385958067780L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "com_cd", nullable = false, length = 10)
    private String comCd;

    @Column(name = "usr_id", nullable = false, length = 50)
    private String usrId;

    @Column(name = "mn_id", nullable = false, length = 20)
    private String mnId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa061mId entity = (Tpa061mId) o;
        return Objects.equals(this.comCd, entity.comCd) &&
                Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.usrId, entity.usrId) &&
                Objects.equals(this.mnId, entity.mnId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comCd, houseCd, usrId, mnId);
    }

}