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
public class Tpa060mId implements java.io.Serializable {
    private static final long serialVersionUID = -410452493105533294L;
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "com_cd", nullable = false, length = 10)
    private String comCd;

    @Column(name = "mn_id", nullable = false, length = 20)
    private String mnId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Tpa060mId entity = (Tpa060mId) o;
        return Objects.equals(this.comCd, entity.comCd) &&
                Objects.equals(this.houseCd, entity.houseCd) &&
                Objects.equals(this.mnId, entity.mnId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comCd, houseCd, mnId);
    }

}