package com.yunji.cup.entity.po.common;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

@Data
public class BaseDelPO extends BasePO{

    @TableLogic
    private Integer delFlag;

}
