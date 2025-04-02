package com.yunji.cup.entity.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author : peter-zhu
 * @date : 2025/2/17 16:50
 * @description : TODO
 **/
@Data
public class UpGradeFileDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long infoId;
    private String imei;
    private String filePath;

}
