package com.claude.common.util;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.IdUtil;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class SnowFlake {

    private Snowflake snowflake;

    @PostConstruct
    public void init() {
        long workerId = NetUtil.ipv4ToLong(NetUtil.getLocalhostStr()) >> 16 & 31;
        snowflake = IdUtil.getSnowflake(workerId, 1);
    }

    public long nextId() {
        return snowflake.nextId();
    }
}