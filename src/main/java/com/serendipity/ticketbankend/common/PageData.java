package com.serendipity.ticketbankend.common;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.util.List;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@Data
@JsonPropertyOrder({"total", "ticketList"})
public class PageData<T> {
    private Long total;
    private List<T> ticketList;
    public static <T> PageData<T> of(Long total, List<T> ticketList) {
        PageData<T> page = new PageData<>();
        page.setTotal(total);
        page.setTicketList(ticketList);
        return page;
    }
}
