package com.hmay.common.result;
import lombok.Data;
import java.util.List;
@Data
public class PageResult<T> {
    private long total; private List<T> rows;
    public static <T> PageResult<T> of(List<T> rows, long total) { var r = new PageResult<T>(); r.rows = rows; r.total = total; return r; }
}
