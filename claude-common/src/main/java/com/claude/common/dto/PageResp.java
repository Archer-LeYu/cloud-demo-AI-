package com.claude.common.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class PageResp<T> implements Serializable {
    private Long total;
    private Long pages;
    private List<T> records;

    public static <T> PageResp<T> of(Long total, Long pages, List<T> records) {
        PageResp<T> resp = new PageResp<>();
        resp.setTotal(total);
        resp.setPages(pages);
        resp.setRecords(records);
        return resp;
    }
}