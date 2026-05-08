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

package com.milanking.mlk12306.user.toolkit;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.milanking.mlk12306.user.core.UserInfoDTO;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static com.milanking.mlk12306.base.constant.UserConstant.*;


/**
 * @author milanking
 * JWT工具类
 */
@Slf4j
public class JWTUtil {
    private static final long EXPIRATION = 86400L;
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String ISS = "index12306";
    public static final String SECRET = "SecretKey039245678901232039487623456783092349288901402967890140939827";

    /**
     * 生成用户Token
     * @param userInfoDTO 信息
     * @return 用户Token
     */
    public static String generateAccessToken(UserInfoDTO userInfoDTO){
        Map<String,Object> customerUserMap = new HashMap<>();
        customerUserMap.put(USER_ID_KEY,userInfoDTO.getUserId());
        customerUserMap.put(USER_NAME_KEY,userInfoDTO.getUsername());
        customerUserMap.put(REAL_NAME_KEY,userInfoDTO.getRealName());
        String jwtToken = Jwts.builder().
                signWith(SignatureAlgorithm.HS512, SECRET).
                setIssuedAt(new Date()).
                setIssuer(ISS).
                setSubject(JSON.toJSONString(customerUserMap)).
                setExpiration(new Date(System.currentTimeMillis() + EXPIRATION * 1000)).
                compact();
        return TOKEN_PREFIX + jwtToken;
    }

    /**
     * 解析JWTToken
     */
    public static UserInfoDTO parseJwtToken(String jwtToken){
        if(StringUtils.hasText(jwtToken)){
            jwtToken = jwtToken.replace(TOKEN_PREFIX,"");
            try{
                Claims claims = Jwts.parser().setSigningKey(SECRET).parseClaimsJws(jwtToken).getBody();
                Date expriation = claims.getExpiration();
                if(expriation.after(new Date())){
                    String subject = claims.getSubject();
                    return JSON.parseObject(subject, UserInfoDTO.class);
                }
            }catch (ExpiredJwtException e){
            } catch (Exception ex){
                log.error("JWT token解析失败,请检查", ex);
            }
        }
        return null;
    }


}
