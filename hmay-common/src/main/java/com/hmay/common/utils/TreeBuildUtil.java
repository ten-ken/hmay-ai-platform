package com.hmay.common.utils;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TreeBuildUtil {
    public static <T> List<T> build(List<T> list, Function<T, Long> idFn, Function<T, Long> pidFn, Function<T, List<T>> childrenFn) {
        Map<Long, T> map = list.stream().collect(Collectors.toMap(idFn, Function.identity()));
        List<T> roots = new ArrayList<>();
        for (T item : list) {
            Long pid = pidFn.apply(item);
            if (pid == null || pid == 0) { roots.add(item); }
            else { T parent = map.get(pid); if (parent != null) { List<T> c = childrenFn.apply(parent); if (c == null) { c = new ArrayList<>(); } c.add(item); } }
        }
        return roots;
    }
}
