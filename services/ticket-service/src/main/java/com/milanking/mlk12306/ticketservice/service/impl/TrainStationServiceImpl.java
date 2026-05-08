package com.milanking.mlk12306.ticketservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.milanking.mlk12306.common.toolkit.BeanUtil;
import com.milanking.mlk12306.ticketservice.dao.entity.TrainStationDO;
import com.milanking.mlk12306.ticketservice.dao.mapper.TrainStationMapper;
import com.milanking.mlk12306.ticketservice.dto.resp.TrainStationQueryRespDTO;
import com.milanking.mlk12306.ticketservice.service.TrainStationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 列车站点接口实现层
 * 公众号：马丁玩编程，回复：加群，添加马哥微信（备注：12306）获取项目资料
 */
@Service
@RequiredArgsConstructor
public class TrainStationServiceImpl implements TrainStationService {

    private final TrainStationMapper trainStationMapper;

    @Override
    public List<TrainStationQueryRespDTO> listTrainStationQuery(String trainId) {
        LambdaQueryWrapper<TrainStationDO> queryWrapper = Wrappers.lambdaQuery(TrainStationDO.class)
                .eq(TrainStationDO::getTrainId, trainId);
        List<TrainStationDO> trainStationDOList = trainStationMapper.selectList(queryWrapper);
        return BeanUtil.convert(trainStationDOList,TrainStationQueryRespDTO.class);
    }
}
