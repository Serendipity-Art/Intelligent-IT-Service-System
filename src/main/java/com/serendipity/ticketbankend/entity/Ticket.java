package com.serendipity.ticketbankend.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@Data
public class Ticket {
    /** 工单ID*/
    private Integer id;
    /** 标题*/
    private String title;
    /** 描述*/
    private String description;
    /** 故障类型:network/hardwork/software/account*/
    private String faultType;
    /** 状态:PENDING/PROCESSING/RESOLVED/CLOSED*/
    private String status;
    /** 提交人*/
    private Long submitterId;
    /** 处理人*/
    private Long assigneeId;
    /** Agent的初步建议(JSON)*/
    private String aiSuggestion;
    /** 相似历史工单*/
    private String similarTicket;
    /** 知识库参考(JSON)*/
    private String similarKnowledge;
    /** 最终处理结果*/
    private String resolution;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
