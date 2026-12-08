package com.serendipity.ticketbankend.service.Impl;

import cn.dev33.satoken.stp.StpUtil;
import com.serendipity.ticketbankend.common.PageData;
import com.serendipity.ticketbankend.dto.TicketResponse;
import com.serendipity.ticketbankend.dto.TicketSubmitRequest;
import com.serendipity.ticketbankend.entity.Ticket;
import com.serendipity.ticketbankend.mapper.TicketMapper;
import com.serendipity.ticketbankend.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@Service
public class TicketServiceImpl implements TicketService {
    @Autowired
    TicketMapper ticketMapper;
    @Override
    public PageData<TicketResponse> getTicketList(int pageNum,int pageSize) {
        //1.参数兜底
        if (pageNum<1){pageNum=1;}
        if (pageSize<1){pageSize=10;}
        if (pageSize>100){pageSize=100;}
        //2.计算offset
        int offset=(pageNum-1)*pageSize;
        //3.查当前页+总数
        List<Ticket> tickets=ticketMapper.pageTickets(offset,pageSize);
        long total=ticketMapper.countTickets();
        //4.转DTO并封装分页
        return PageData.of(total,TicketResponse.formList(tickets));
        //TODO后续支持status/faultType/日期范围等查询
    }
    @Override
    public Ticket insertTicket(TicketSubmitRequest ticketSubmitRequest) {
        Ticket ticket=new Ticket();
        ticket.setTitle(ticketSubmitRequest.getTitle());
        ticket.setDescription(ticketSubmitRequest.getDescription());
        ticket.setFaultType(ticketSubmitRequest.getFaultType());
        ticket.setStatus("PENDING");
        ticket.setSubmitterId(Long.parseLong(StpUtil.getLoginId().toString()));
        ticket.setCreateTime(LocalDateTime.now());
        ticket.setUpdateTime(LocalDateTime.now());
        int rows = ticketMapper.submitTicket(ticket);
        if (rows != 1) {
            throw new RuntimeException("工单提交失败");
        }
        return ticket;
    }
}
