package lu.apwbd.april26.utils;

import java.util.ArrayList;
import java.util.List;

public class Paginator<T> {
    private final List<T> list;
    private final int pageSize;

    public Paginator(List<T> list, int pageSize) {
        if (pageSize < 1) {
            throw new IllegalStateException("Page size %d cannot be smaller than 1".formatted(pageSize));
        }

        this.list = list != null ? list : List.of();
        this.pageSize = pageSize;
    }

    public List<T> getPage(int page) {
        if (page < 0) return List.of();

        int start = page * pageSize;
        if (start >= list.size()) return List.of();
        int end = Math.min(start + pageSize, list.size());

        return list.subList(start, end);
    }

    public List<List<T>> getAllPages() {
        List<List<T>> pages = new ArrayList<>();
        for (int i = 0; i < getMaxPages(); i++) pages.add(getPage(i));
        return pages;
    }

    public int getMaxPages() {
        return (int) Math.ceil((double) list.size() / pageSize);
    }
}