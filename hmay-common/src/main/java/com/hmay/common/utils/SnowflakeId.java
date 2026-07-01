package com.hmay.common.utils;
import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;

public class SnowflakeId {
    private static final Snowflake SNOWFLAKE = IdUtil.getSnowflake(1, 1);
    public static long nextId() { return SNOWFLAKE.nextId(); }
    public static String nextIdStr() { return String.valueOf(nextId()); }
}
