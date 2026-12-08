package com.serendipity.ticketbankend.dto;

import com.serendipity.ticketbankend.entity.Ticket;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@Data
public class TicketResponse {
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
    public static TicketResponse form(Ticket ticket){
        TicketResponse ticketResponse=new TicketResponse();
        ticketResponse.id=ticket.getId();
        ticketResponse.title=ticket.getTitle();
        ticketResponse.status=ticket.getStatus();
        ticketResponse.faultType=ticket.getFaultType();
        ticketResponse.description=ticket.getDescription();
        ticketResponse.aiSuggestion=ticket.getAiSuggestion();
        ticketResponse.similarKnowledge=ticket.getSimilarKnowledge();
        ticketResponse.similarTicket=ticket.getSimilarTicket();
        ticketResponse.submitterId=ticket.getSubmitterId();
        ticketResponse.assigneeId=ticket.getAssigneeId();
        ticketResponse.resolution=ticket.getResolution();
        ticketResponse.createTime=ticket.getCreateTime();
        ticketResponse.updateTime=ticket.getUpdateTime();
        return ticketResponse;
    }
    /** 列表批量转换 */
    public static List<TicketResponse> formList(List<Ticket> tickets) {
        if (tickets == null || tickets.isEmpty()) {
            return Collections.emptyList();
        }
        return tickets.stream()
                .map(TicketResponse::form)
                .collect(Collectors.toList());
    }
}
