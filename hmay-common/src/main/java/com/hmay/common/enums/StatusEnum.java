package com.hmay.common.enums;
public enum StatusEnum { NORMAL(1,"正常"), DISABLED(0,"禁用");
    public final int code; public final String desc;
    StatusEnum(int code, String desc) { this.code = code; this.desc = desc; }
}
