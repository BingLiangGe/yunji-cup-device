package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.util.Date;

@TableName("t_upgrade_file")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpgradeFilePO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String fileName;
    private String fileCode;
    private String factoryBrand;
    private String modelType;
    private String version;
    private String chipType;
    private byte[] pack;
    private String packSize;
    private Integer delFlag;
    private Long creator;
    private String createName;
    private Date createTime;
    private Long updater;
    private String updateName;
    private Date updateTime;
    @Override
    public String toString() {
        return "UpgradeFilePO{" +
                "modelType='" + modelType + '\'' +
                ", id=" + id +
                ", fileName='" + fileName + '\'' +
                ", fileCode='" + fileCode + '\'' +
                ", factoryBrand='" + factoryBrand + '\'' +
                ", chipType='" + chipType + '\'' +
                '}';
    }
}