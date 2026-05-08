package com.milanking.mlk12306.ticketservice.service.handler.ticket.filter.query;

import com.milanking.mlk12306.designpattern.chain.AbstractChainHandler;
import com.milanking.mlk12306.ticketservice.common.enums.TicketChainMarkEnum;
import com.milanking.mlk12306.ticketservice.dto.req.TicketPageQueryReqDTO;

/**
 * 列车车票查询过滤器
 * 公众号：马丁玩编程，回复：加群，添加马哥微信（备注：12306）获取项目资料
 */
public interface TrainTicketQueryChainFilter<T extends TicketPageQueryReqDTO> extends AbstractChainHandler<TicketPageQueryReqDTO> {

    @Override
    default String mark() {
        return TicketChainMarkEnum.TRAIN_QUERY_FILTER.name();
    }
}
