package org.talis.pojo;

import lombok.Data;

@Data
public class StudentQueryParam {
    private String name;
    private Integer degree;
    private Integer classId;
    private Integer page=1;
    private Integer pageSize=10;
    private Integer start=0;
}
