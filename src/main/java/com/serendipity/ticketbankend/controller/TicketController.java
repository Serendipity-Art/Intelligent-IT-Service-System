package com.serendipity.ticketbankend.controller;

import com.serendipity.ticketbankend.common.PageData;
import com.serendipity.ticketbankend.common.Result;
import com.serendipity.ticketbankend.dto.TicketResponse;
import com.serendipity.ticketbankend.dto.TicketSubmitRequest;
import com.serendipity.ticketbankend.entity.Ticket;
import com.serendipity.ticketbankend.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@RestController
@RequestMapping("/ticket")
public class TicketController {
    @Autowired
    TicketService ticketService;
    @GetMapping()
    public Result<PageData<TicketResponse>> getTicket(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize
    ){
        return Result.success(ticketService.getTicketList(pageNum,pageSize));
    }
    @PostMapping("submit")
    public Result<Ticket> submit(@RequestBody TicketSubmitRequest ticketSubmitRequest){
        return Result.success(ticketService.insertTicket(ticketSubmitRequest));
    }
}
