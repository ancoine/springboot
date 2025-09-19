package com.javaweb.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

public class ProcResultExec {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "proc_result_exec_id")
    private Integer procResultExecId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectEntity project;

    @Column(name = "decision_no", length = 50, nullable = false)
    private String decisionNo;

    @Column(name = "decision_date", nullable = false)
    private LocalDateTime decisionDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voucher_id")
    private VoucherEntity voucher;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id")
    private UnitEntity unit;


}
