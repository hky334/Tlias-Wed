package com.itheima.pojo;

import lombok.Data;

@Data
public class LogQueryParam {
    private Integer page;
    private Integer pageSize;
    private String queryString;
}
