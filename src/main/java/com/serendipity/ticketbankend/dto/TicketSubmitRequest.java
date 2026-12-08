package com.serendipity.ticketbankend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@Data
public class TicketSubmitRequest {
    @NotBlank(message = "标题不能为空")
    @Size(max=200)
    private String title;
    @NotBlank(message = "描述不能为空")
    private String description;
    /** 故障类型:network/hardware/software/acount */
    private String faultType;
}
