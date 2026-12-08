package com.serendipity.ticketbankend.mapper;

import com.serendipity.ticketbankend.entity.Ticket;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@Mapper
public interface TicketMapper {
    /**查询当前页数据 */
    @Select("select * from t_ticket order by create_time desc ,id desc limit #{offset},#{pageSize}")
    List<Ticket> pageTickets(@Param("offset") int offset,@Param("pageSize") int pageSize);
    /**查询总数 */
    @Select("select count(*) from t_ticket")
    long countTickets();
    /** 插入新的工单数据 */
    @Insert("insert into t_ticket (title, description, fault_type, status,submitter_id)values (#{title},#{description},#{faultType},'PENDING',#{submitterId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int submitTicket(Ticket ticket);
}
