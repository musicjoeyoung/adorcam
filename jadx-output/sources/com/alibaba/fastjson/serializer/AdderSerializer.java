package com.alibaba.fastjson.serializer;

import com.blankj.utilcode.util.AppUtils$$ExternalSyntheticApiModelOutline0;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class AdderSerializer implements ObjectSerializer {
    public static final AdderSerializer instance = new AdderSerializer();

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (AppUtils$$ExternalSyntheticApiModelOutline0.m$4(obj)) {
            serializeWriter.writeFieldValue('{', "value", AppUtils$$ExternalSyntheticApiModelOutline0.m290m(obj).longValue());
            serializeWriter.write(125);
        } else if (AppUtils$$ExternalSyntheticApiModelOutline0.m$5(obj)) {
            serializeWriter.writeFieldValue('{', "value", AppUtils$$ExternalSyntheticApiModelOutline0.m289m(obj).doubleValue());
            serializeWriter.write(125);
        }
    }
}
