package com.milanking.mlk12306.ticketservice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.milanking.mlk12306.base.ApplicationContextHolder;
import com.milanking.mlk12306.ticketservice.dao.entity.TicketDO;
import com.milanking.mlk12306.ticketservice.dao.mapper.TicketMapper;
import com.milanking.mlk12306.ticketservice.dto.req.TicketPageQueryReqDTO;
import com.milanking.mlk12306.ticketservice.dto.resp.TicketPageQueryRespDTO;
import com.milanking.mlk12306.ticketservice.service.TicketService;
import org.springframework.boot.CommandLineRunner;

public class TicketServiceImpl extends ServiceImpl<TicketMapper, TicketDO> implements TicketService, CommandLineRunner {

    private TicketService ticketService;

    @Override
    public TicketPageQueryRespDTO pageListTicketQueryV1(TicketPageQueryReqDTO requestParam) {


    }

    @Override
    public void run(String... args) throws Exception {
        ticketService = ApplicationContextHolder.getBean(TicketService.class);
    }
}
