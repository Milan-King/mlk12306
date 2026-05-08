package com.milanking.mlk12306.ticketservice.controller;

import com.milanking.mlk12306.ticketservice.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

/**
 * 车票控制层
 * 公众号：马丁玩编程，回复：加群，添加马哥微信（备注：12306）获取项目资料
 */
@RestController
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;
}
