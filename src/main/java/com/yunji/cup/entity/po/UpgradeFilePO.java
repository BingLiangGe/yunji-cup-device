package com.yunji.cup.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.cup.entity.po.common.BaseDelPO;
import lombok.*;

@TableName("t_upgrade_file")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpgradeFilePO extends BaseDelPO {

    @TableId(type = IdType.AUTO)
    private Long fileId;
    private String fileName;
    private String fileCode;
    private String factoryBrand;
    private String modelType;
    private String version;
    private String chipType;
    private byte[] pack;
    private String packSize;

    @Override
    public String toString() {
        return "UpgradeFilePO{" +
                "modelType='" + modelType + '\'' +
                ", fileId=" + fileId +
                ", fileName='" + fileName + '\'' +
                ", fileCode='" + fileCode + '\'' +
                ", factoryBrand='" + factoryBrand + '\'' +
                ", chipType='" + chipType + '\'' +
                '}';
    }
}