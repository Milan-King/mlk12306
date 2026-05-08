/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.milanking.mlk12306.designpattern.strategy;

import com.milanking.mlk12306.base.ApplicationContextHolder;
import com.milanking.mlk12306.base.init.ApplicationInitializingEvent;
import com.milanking.mlk12306.convention.exception.ServiceException;
import org.springframework.context.ApplicationListener;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * @author milanking
 * 策略选择器
 */
public class AbstractStrategyChoose implements ApplicationListener<ApplicationInitializingEvent> {

    /**
     * 执行策略集合
     */
    private final Map<String, AbstractExecuteStrategy> abstractExecuteStrategyMap = new HashMap<>();

    /**
     * 根据mark选择执行策略
     * @param mark
     * @param predicateFlag
     * @return 时机执行策略
     */
    public AbstractExecuteStrategy choose(String mark,Boolean predicateFlag) {
        if(predicateFlag != null && predicateFlag){
            // 正则匹配模式：遍历所有策略，找到 patternMatchMark() 能匹配 mark 的
            return abstractExecuteStrategyMap.values().stream()
                    .filter(each -> StringUtils.hasText(each.patternMatchMark()))
                    .filter(each -> Pattern.compile(each.patternMatchMark()).matcher(mark).matches())
                    .findFirst()
                    .orElseThrow(() -> new ServiceException("策略未定义"));
        }
        // 精确匹配模式：直接用 mark 作为 key 查找
        return Optional.ofNullable(abstractExecuteStrategyMap.get(mark))
                .orElseThrow(() -> new ServiceException(String.format("[%s] 策略未定义",mark)));
    }

    /**
     * 根据mark选择执行策略并执行
     * @param mark
     * @param requestParam
     * @param <REQUEST>
     */
    public <REQUEST> void chooseAndExecute(String mark,REQUEST requestParam){
        AbstractExecuteStrategy executeStrategy = choose(mark, null);
        executeStrategy.execute(requestParam);
    }

    /**
     * 根据mark查询具体策略并执行
     * @param mark
     * @param requestParam
     * @param predicateFlag
     * @param <REQUEST>
     */
    public <REQUEST> void chooseAndExecute(String mark,REQUEST requestParam,boolean predicateFlag) {
        AbstractExecuteStrategy executeStrategy = choose(mark, predicateFlag);
        executeStrategy.execute(requestParam);
    }

    /**
     * 根据mark选择执行策略并执行，带返回结果
     * @param mark
     * @param requestParam
     * @return
     * @param <REQUEST>
     * @param <RESPONSE>
     */
    public <REQUEST,RESPONSE> RESPONSE chooseAndExecuteResp(String mark,REQUEST requestParam){
        AbstractExecuteStrategy executeStrategy = choose(mark, null);
        return (RESPONSE) executeStrategy.executeResp(requestParam);
    }


    @Override
    public void onApplicationEvent(ApplicationInitializingEvent event) {
        Map<String, AbstractExecuteStrategy> actual = ApplicationContextHolder.getBeansOfType(AbstractExecuteStrategy.class);
        actual.forEach((beanName,bean) -> {
            AbstractExecuteStrategy beanExit = abstractExecuteStrategyMap.get(bean.mark());
            if(beanExit != null){
                throw new RuntimeException(String.format("[%s] Duplicate execution policy", bean.mark()));
            }
            abstractExecuteStrategyMap.put(bean.mark(),bean);
        });
    }
}
