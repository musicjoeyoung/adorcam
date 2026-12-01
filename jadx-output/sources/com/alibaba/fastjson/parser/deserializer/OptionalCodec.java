package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.util.TypeUtils;
import com.blankj.utilcode.util.AppUtils$$ExternalSyntheticApiModelOutline0;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

/* JADX INFO: loaded from: classes.dex */
public class OptionalCodec implements ObjectSerializer, ObjectDeserializer {
    public static OptionalCodec instance = new OptionalCodec();

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        if (type == AppUtils$$ExternalSyntheticApiModelOutline0.m275m()) {
            Integer numCastToInt = TypeUtils.castToInt(defaultJSONParser.parseObject((Class) Integer.class));
            if (numCastToInt == null) {
                return (T) OptionalInt.empty();
            }
            return (T) OptionalInt.of(numCastToInt.intValue());
        }
        if (type == AppUtils$$ExternalSyntheticApiModelOutline0.m300m$1()) {
            Long lCastToLong = TypeUtils.castToLong(defaultJSONParser.parseObject((Class) Long.class));
            if (lCastToLong == null) {
                return (T) OptionalLong.empty();
            }
            return (T) OptionalLong.of(lCastToLong.longValue());
        }
        if (type == AppUtils$$ExternalSyntheticApiModelOutline0.m$2()) {
            Double dCastToDouble = TypeUtils.castToDouble(defaultJSONParser.parseObject((Class) Double.class));
            if (dCastToDouble == null) {
                return (T) OptionalDouble.empty();
            }
            return (T) OptionalDouble.of(dCastToDouble.doubleValue());
        }
        Object object = defaultJSONParser.parseObject(TypeUtils.unwrapOptional(type));
        if (object == null) {
            return (T) Optional.empty();
        }
        return (T) Optional.of(object);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        if (obj == null) {
            jSONSerializer.writeNull();
            return;
        }
        if (AppUtils$$ExternalSyntheticApiModelOutline0.m$2(obj)) {
            Optional optionalM$1 = AppUtils$$ExternalSyntheticApiModelOutline0.m$1(obj);
            jSONSerializer.write(optionalM$1.isPresent() ? optionalM$1.get() : null);
            return;
        }
        if (AppUtils$$ExternalSyntheticApiModelOutline0.m294m(obj)) {
            OptionalDouble optionalDoubleM284m = AppUtils$$ExternalSyntheticApiModelOutline0.m284m(obj);
            if (optionalDoubleM284m.isPresent()) {
                jSONSerializer.write(Double.valueOf(optionalDoubleM284m.getAsDouble()));
                return;
            } else {
                jSONSerializer.writeNull();
                return;
            }
        }
        if (AppUtils$$ExternalSyntheticApiModelOutline0.m302m$1(obj)) {
            OptionalInt optionalIntM286m = AppUtils$$ExternalSyntheticApiModelOutline0.m286m(obj);
            if (optionalIntM286m.isPresent()) {
                jSONSerializer.out.writeInt(optionalIntM286m.getAsInt());
                return;
            } else {
                jSONSerializer.writeNull();
                return;
            }
        }
        if (AppUtils$$ExternalSyntheticApiModelOutline0.m$3(obj)) {
            OptionalLong optionalLongM288m = AppUtils$$ExternalSyntheticApiModelOutline0.m288m(obj);
            if (optionalLongM288m.isPresent()) {
                jSONSerializer.out.writeLong(optionalLongM288m.getAsLong());
                return;
            } else {
                jSONSerializer.writeNull();
                return;
            }
        }
        throw new JSONException("not support optional : " + obj.getClass());
    }
}
