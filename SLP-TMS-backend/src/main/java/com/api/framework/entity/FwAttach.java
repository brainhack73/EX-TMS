package com.api.framework.entity;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Builder
@Table(name = "fw_attach")
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
@AllArgsConstructor
public class FwAttach {
    @Id
    @Column(name = "file_key", nullable = false, length = 100)
    private String fileKey;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "com_cd", length = 10)
    private String comCd;

    @Column(name = "file_name", nullable = false, length = 100)
    private String fileName;

    @Column(name = "file_path", nullable = false, length = 100)
    private String filePath;

    @Column(name = "is_delete", nullable = false, length = 1)
    private String isDelete;

    @Column(name = "frst_rgst_dttm")
    @CreationTimestamp
    private LocalDateTime frstRgstDttm;

    @Column(name = "frst_usr_id", length = 20)
    private String frstUsrId;

    @Column(name = "lst_chg_dttm")
    @UpdateTimestamp
    private LocalDateTime lstChgDttm;

    @Column(name = "lst_chg_usr_id", length = 20)
    private String lstChgUsrId;

    @Column(name = "group_key",  length = 100)
    private String groupKey;

    @Column(name = "size")
    private Long size;



}