package com.yunji.cup.entity.domain.req.trans;

import com.yunji.cup.entity.domain.req.jt808.TransMsg;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.nio.ByteBuffer;
/**
 * @author : peter-zhu
 * @date : 2025/1/13 10:05
 * @description : 操作不同类型的开柜关柜指令
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class OperateTransMsg extends TransMsg {

    private byte ordinal;
    private byte operateType;

    public OperateTransMsg() {
    }

    public byte[] getContentBytes() {
        // 堆内存 可以自动回收 不用担心内存泄漏
        ByteBuffer buffer = ByteBuffer.allocate(2);
        buffer.put(ordinal);
        buffer.put(operateType);
        return buffer.array();
    }
}
