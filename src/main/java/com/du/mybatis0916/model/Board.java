package com.du.mybatis0916.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter
@Setter
@ToString
public class Board {
    private Integer id;
    private String title;
    private String content;
    private Date createdAt;
}
