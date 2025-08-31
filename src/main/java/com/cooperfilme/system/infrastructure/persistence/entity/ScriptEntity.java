package com.cooperfilme.system.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "scripts")
@Builder
public class ScriptEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", referencedColumnName = "id")
    private ClientUserEntity clientUser;

    @Column(name = "submission_date", updatable = false, nullable = false)
    private Instant submissionDate;

    private String justification;

    @Column(name = "approval_votes")
    private Integer approvalYesVotes;

    @Column(name = "not_approval_votes")
    private Integer approvalNoVotes;

}
