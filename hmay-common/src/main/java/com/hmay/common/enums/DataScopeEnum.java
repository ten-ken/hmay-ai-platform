package com.hmay.common.enums;
public enum DataScopeEnum { ALL(1,"全部数据"), CUSTOM(2,"自定义"), DEPT(3,"本部门"), SELF(4,"本人");
    public final int code; public final String desc;
    DataScopeEnum(int code, String desc) { this.code = code; this.desc = desc; }
}
