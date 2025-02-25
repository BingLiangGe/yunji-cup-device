package com.yunji.hygiene.entity.domain.resp.report;

import io.netty.buffer.ByteBuf;
import lombok.Getter;
import lombok.Setter;

/**
 * @author : peter-zhu
 * @date : 2025/2/19 17:37
 * @description : TODO
 **/
@Setter
@Getter
public class OtaReadyResp extends ReportMsg {

    private String result;

    public OtaReadyResp(ByteBuf payload) {
        super(payload);
    }

    @Override
    public void parseBody() {
        super.parseBody();
        this.setResult(super.readAsciiByBytes(super.getPackageLength()));
    }

}
