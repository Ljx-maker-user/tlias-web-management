package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClazzBegin {

    private String name;
    private String begin;
    private String end;
    private Integer page;
    private Integer pageSize;
}
