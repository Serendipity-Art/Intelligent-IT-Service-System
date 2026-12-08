package com.serendipity.ticketbankend.service;

import com.serendipity.ticketbankend.common.PageData;
import com.serendipity.ticketbankend.dto.TicketResponse;
import com.serendipity.ticketbankend.dto.TicketSubmitRequest;
import com.serendipity.ticketbankend.entity.Ticket;

import java.util.List;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
public interface TicketService {
     PageData<TicketResponse> getTicketList(int pageNum,int pageSize);
     Ticket insertTicket(TicketSubmitRequest ticketSubmitRequest);
}
