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

package com.milanking.mlk12306.base;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Singleton {

    private static final ConcurrentMap<String, Object> SINGLE_OBJECT_POOL = new ConcurrentHashMap<>();

    /**
     * 根据key获取单例对象
     */
    public static <T> T get(String key){
        Object object = (T) SINGLE_OBJECT_POOL.get(key);
        return object == null ? null : (T) object;
    }

    /**
     * 根据key获取单例对象
     *
     * <p> 如果单例对象不存在，则根据supplier创建单例对象
     */
    public static <T> T get(String key, Supplier<T> supplier){
        Object result = SINGLE_OBJECT_POOL.get(key);
        if(result == null && (result = supplier.get()) != null){
            SINGLE_OBJECT_POOL.put(key, result);
        }
        return result == null ? null : (T) result;
    }

    /**
     * 对象放入容器
     */
    public static void put(Object object) {
        SINGLE_OBJECT_POOL.put(object.getClass().getName(), object);
    }

    /**
     * 对象放入容器
     */
    public static void put(String key, Object object) {
        SINGLE_OBJECT_POOL.put(key, object);
    }
}
