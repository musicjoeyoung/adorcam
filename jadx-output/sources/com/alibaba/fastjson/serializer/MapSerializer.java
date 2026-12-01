package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
    public static MapSerializer instance = new MapSerializer();
    private static final int NON_STRINGKEY_AS_STRING = SerializerFeature.of(new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure});

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0154 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0158 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0160 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x017f A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[PHI: r1
      0x0022: PHI (r1v63 java.util.Map<java.lang.String, java.lang.Object>) = 
      (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
      (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
      (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
      (r1v1 java.util.Map<java.lang.String, java.lang.Object>)
     binds: [B:16:0x0030, B:18:0x0034, B:21:0x003d, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x018e A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0196 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x01b2 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x01bc A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x01c4 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x01e0 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x01e9 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x021c A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0237 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x024f A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0254 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x025f A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0266 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0268 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0273 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x027b A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0291 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x029e A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x02a6 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:193:0x02b7 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:202:0x02de A[Catch: all -> 0x030d, TRY_LEAVE, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x0249 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ec A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f0 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0120 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0124 A[Catch: all -> 0x030d, TryCatch #1 {all -> 0x030d, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:41:0x007f, B:43:0x0090, B:44:0x00a0, B:46:0x00a6, B:48:0x00b8, B:51:0x00c0, B:54:0x00c5, B:56:0x00cf, B:58:0x00d3, B:61:0x00de, B:64:0x00ec, B:66:0x00f0, B:69:0x00f8, B:72:0x00fd, B:74:0x0107, B:76:0x010b, B:79:0x0116, B:82:0x0120, B:84:0x0124, B:87:0x012c, B:90:0x0131, B:92:0x013b, B:94:0x013f, B:97:0x014a, B:100:0x0154, B:102:0x0158, B:105:0x0160, B:108:0x0165, B:110:0x016f, B:112:0x0173, B:115:0x017f, B:118:0x018a, B:120:0x018e, B:123:0x0196, B:126:0x019b, B:128:0x01a5, B:130:0x01a9, B:131:0x01b2, B:132:0x01b8, B:134:0x01bc, B:137:0x01c4, B:140:0x01c9, B:142:0x01d3, B:144:0x01d7, B:145:0x01e0, B:148:0x01e9, B:151:0x01ee, B:153:0x01f2, B:156:0x01f7, B:161:0x0237, B:164:0x0249, B:166:0x024f, B:168:0x0254, B:169:0x0257, B:171:0x025f, B:172:0x0262, B:185:0x0291, B:187:0x029e, B:189:0x02a6, B:191:0x02ad, B:193:0x02b7, B:195:0x02bb, B:197:0x02bf, B:199:0x02ca, B:201:0x02d0, B:202:0x02de, B:174:0x0268, B:175:0x026b, B:177:0x0273, B:182:0x0287, B:183:0x028a, B:179:0x027b, B:181:0x027f, B:158:0x021c, B:38:0x0078), top: B:217:0x0055 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws IOException {
        Map<String, Object> treeMap;
        boolean z2;
        List<PropertyPreFilter> list;
        List<PropertyFilter> list2;
        List<PropertyFilter> list3;
        List<NameFilter> list4;
        List<NameFilter> list5;
        String str;
        String str2;
        boolean z3;
        Object objProcessValue;
        Object obj3;
        ?? r0;
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        ObjectSerializer objectSerializer;
        Type type2;
        obj = obj;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj == null) {
            serializeWriter.writeNull();
            return;
        }
        Map<String, Object> innerMap = (Map) obj;
        int i2 = SerializerFeature.MapSortField.mask;
        if ((serializeWriter.features & i2) == 0 && (i2 & i) == 0) {
            treeMap = innerMap;
        } else {
            if (innerMap instanceof JSONObject) {
                innerMap = ((JSONObject) innerMap).getInnerMap();
            }
            if ((innerMap instanceof SortedMap) || (innerMap instanceof LinkedHashMap)) {
                treeMap = innerMap;
            } else {
                try {
                    treeMap = new TreeMap(innerMap);
                } catch (Exception unused) {
                    treeMap = innerMap;
                }
            }
        }
        if (jSONSerializer.containsReference(obj)) {
            jSONSerializer.writeReference(obj);
            return;
        }
        SerialContext serialContext = jSONSerializer.context;
        jSONSerializer.setContext(serialContext, obj, obj2, 0);
        if (!z) {
            try {
                serializeWriter.write(123);
            } catch (Throwable th) {
                jSONSerializer.context = serialContext;
                throw th;
            }
        }
        jSONSerializer.incrementIndent();
        if (serializeWriter.isEnabled(SerializerFeature.WriteClassName)) {
            String str3 = jSONSerializer.config.typeKey;
            Class<?> cls4 = treeMap.getClass();
            if ((cls4 == JSONObject.class || cls4 == HashMap.class || cls4 == LinkedHashMap.class) && treeMap.containsKey(str3)) {
                z2 = true;
            } else {
                serializeWriter.writeFieldName(str3);
                serializeWriter.writeString(obj.getClass().getName());
                z2 = false;
            }
        } else {
            z2 = true;
        }
        boolean z4 = z2;
        Class<?> cls5 = null;
        ObjectSerializer objectWriter = null;
        for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            List<PropertyPreFilter> list6 = jSONSerializer.propertyPreFilters;
            if (list6 != null && list6.size() > 0) {
                if (key == null || (key instanceof String)) {
                    if (applyName(jSONSerializer, obj, key)) {
                        list = this.propertyPreFilters;
                        if (list == null) {
                            list2 = jSONSerializer.propertyFilters;
                            if (list2 == null) {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!apply(jSONSerializer, obj, key, value)) {
                                        }
                                    } else if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                str = key;
                                if (str != null) {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                } else {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                }
                                if (obj3 == null) {
                                }
                                if (str2 instanceof String) {
                                    String str4 = str2;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str4, r0);
                                } else {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    } else {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 == null) {
                                    serializeWriter.writeNull();
                                    cls5 = cls5;
                                } else {
                                    cls = obj3.getClass();
                                    cls2 = cls5;
                                    if (cls != cls2) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls);
                                        cls3 = cls;
                                    } else {
                                        cls3 = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    }
                                    cls5 = cls3;
                                }
                                z4 = false;
                            } else {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!apply(jSONSerializer, obj, key, value)) {
                                        }
                                    } else if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                str = key;
                                if (str != null) {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                } else {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                }
                                if (obj3 == null) {
                                }
                                if (str2 instanceof String) {
                                    String str5 = str2;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str5, r0);
                                } else {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    } else {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 == null) {
                                    serializeWriter.writeNull();
                                    cls5 = cls5;
                                } else {
                                    cls = obj3.getClass();
                                    cls2 = cls5;
                                    if (cls != cls2) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls);
                                        cls3 = cls;
                                    } else {
                                        cls3 = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    }
                                    cls5 = cls3;
                                }
                                z4 = false;
                            }
                        } else {
                            list2 = jSONSerializer.propertyFilters;
                            if (list2 == null) {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!apply(jSONSerializer, obj, key, value)) {
                                        }
                                    } else if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                str = key;
                                if (str != null) {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                } else {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                }
                                if (obj3 == null) {
                                }
                                if (str2 instanceof String) {
                                    String str6 = str2;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str6, r0);
                                } else {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    } else {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 == null) {
                                    serializeWriter.writeNull();
                                    cls5 = cls5;
                                } else {
                                    cls = obj3.getClass();
                                    cls2 = cls5;
                                    if (cls != cls2) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls);
                                        cls3 = cls;
                                    } else {
                                        cls3 = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    }
                                    cls5 = cls3;
                                }
                                z4 = false;
                            } else {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!apply(jSONSerializer, obj, key, value)) {
                                        }
                                    } else if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                str = key;
                                if (str != null) {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                } else {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                }
                                if (obj3 == null) {
                                }
                                if (str2 instanceof String) {
                                    String str7 = str2;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str7, r0);
                                } else {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    } else {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 == null) {
                                    serializeWriter.writeNull();
                                    cls5 = cls5;
                                } else {
                                    cls = obj3.getClass();
                                    cls2 = cls5;
                                    if (cls != cls2) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls);
                                        cls3 = cls;
                                    } else {
                                        cls3 = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    }
                                    cls5 = cls3;
                                }
                                z4 = false;
                            }
                        }
                    }
                } else if ((!key.getClass().isPrimitive() && !(key instanceof Number)) || applyName(jSONSerializer, obj, JSON.toJSONString(key))) {
                    list = this.propertyPreFilters;
                    if (list == null) {
                        list2 = jSONSerializer.propertyFilters;
                        if (list2 == null) {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                } else if (!apply(jSONSerializer, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            str = key;
                            if (str != null) {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            } else {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            }
                            if (obj3 == null) {
                            }
                            if (str2 instanceof String) {
                                String str8 = str2;
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer.println();
                                }
                                serializeWriter.writeFieldName(str8, r0);
                            } else {
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                } else {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                }
                                serializeWriter.write(58);
                            }
                            if (obj3 == null) {
                                serializeWriter.writeNull();
                                cls5 = cls5;
                            } else {
                                cls = obj3.getClass();
                                cls2 = cls5;
                                if (cls != cls2) {
                                    objectWriter = jSONSerializer.getObjectWriter(cls);
                                    cls3 = cls;
                                } else {
                                    cls3 = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                } else {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                }
                                cls5 = cls3;
                            }
                            z4 = false;
                        } else {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                } else if (!apply(jSONSerializer, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            str = key;
                            if (str != null) {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            } else {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            }
                            if (obj3 == null) {
                            }
                            if (str2 instanceof String) {
                                String str9 = str2;
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer.println();
                                }
                                serializeWriter.writeFieldName(str9, r0);
                            } else {
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                } else {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                }
                                serializeWriter.write(58);
                            }
                            if (obj3 == null) {
                                serializeWriter.writeNull();
                                cls5 = cls5;
                            } else {
                                cls = obj3.getClass();
                                cls2 = cls5;
                                if (cls != cls2) {
                                    objectWriter = jSONSerializer.getObjectWriter(cls);
                                    cls3 = cls;
                                } else {
                                    cls3 = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                } else {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                }
                                cls5 = cls3;
                            }
                            z4 = false;
                        }
                    } else {
                        list2 = jSONSerializer.propertyFilters;
                        if (list2 == null) {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                } else if (!apply(jSONSerializer, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            str = key;
                            if (str != null) {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            } else {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            }
                            if (obj3 == null) {
                            }
                            if (str2 instanceof String) {
                                String str10 = str2;
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer.println();
                                }
                                serializeWriter.writeFieldName(str10, r0);
                            } else {
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                } else {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                }
                                serializeWriter.write(58);
                            }
                            if (obj3 == null) {
                                serializeWriter.writeNull();
                                cls5 = cls5;
                            } else {
                                cls = obj3.getClass();
                                cls2 = cls5;
                                if (cls != cls2) {
                                    objectWriter = jSONSerializer.getObjectWriter(cls);
                                    cls3 = cls;
                                } else {
                                    cls3 = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                } else {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                }
                                cls5 = cls3;
                            }
                            z4 = false;
                        } else {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                } else if (!apply(jSONSerializer, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            str = key;
                            if (str != null) {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            } else {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            }
                            if (obj3 == null) {
                            }
                            if (str2 instanceof String) {
                                String str11 = str2;
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer.println();
                                }
                                serializeWriter.writeFieldName(str11, r0);
                            } else {
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                } else {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                }
                                serializeWriter.write(58);
                            }
                            if (obj3 == null) {
                                serializeWriter.writeNull();
                                cls5 = cls5;
                            } else {
                                cls = obj3.getClass();
                                cls2 = cls5;
                                if (cls != cls2) {
                                    objectWriter = jSONSerializer.getObjectWriter(cls);
                                    cls3 = cls;
                                } else {
                                    cls3 = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                } else {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                }
                                cls5 = cls3;
                            }
                            z4 = false;
                        }
                    }
                }
                cls5 = cls5;
                obj = obj;
                cls5 = cls5;
            } else {
                list = this.propertyPreFilters;
                if (list == null && list.size() > 0) {
                    if (key == null || (key instanceof String)) {
                        if (applyName(jSONSerializer, obj, key)) {
                            list2 = jSONSerializer.propertyFilters;
                            if (list2 == null) {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!apply(jSONSerializer, obj, key, value)) {
                                        }
                                    } else if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                str = key;
                                if (str != null) {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                } else {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                }
                                if (obj3 == null) {
                                }
                                if (str2 instanceof String) {
                                    String str12 = str2;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str12, r0);
                                } else {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    } else {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 == null) {
                                    serializeWriter.writeNull();
                                    cls5 = cls5;
                                } else {
                                    cls = obj3.getClass();
                                    cls2 = cls5;
                                    if (cls != cls2) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls);
                                        cls3 = cls;
                                    } else {
                                        cls3 = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    }
                                    cls5 = cls3;
                                }
                                z4 = false;
                            } else {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!apply(jSONSerializer, obj, key, value)) {
                                        }
                                    } else if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                str = key;
                                if (str != null) {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                } else {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                }
                                if (obj3 == null) {
                                }
                                if (str2 instanceof String) {
                                    String str13 = str2;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str13, r0);
                                } else {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    } else {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 == null) {
                                    serializeWriter.writeNull();
                                    cls5 = cls5;
                                } else {
                                    cls = obj3.getClass();
                                    cls2 = cls5;
                                    if (cls != cls2) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls);
                                        cls3 = cls;
                                    } else {
                                        cls3 = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    }
                                    cls5 = cls3;
                                }
                                z4 = false;
                            }
                        }
                    } else if ((!key.getClass().isPrimitive() && !(key instanceof Number)) || applyName(jSONSerializer, obj, JSON.toJSONString(key))) {
                        list2 = jSONSerializer.propertyFilters;
                        if (list2 == null) {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                } else if (!apply(jSONSerializer, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            str = key;
                            if (str != null) {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            } else {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            }
                            if (obj3 == null) {
                            }
                            if (str2 instanceof String) {
                                String str14 = str2;
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer.println();
                                }
                                serializeWriter.writeFieldName(str14, r0);
                            } else {
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                } else {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                }
                                serializeWriter.write(58);
                            }
                            if (obj3 == null) {
                                serializeWriter.writeNull();
                                cls5 = cls5;
                            } else {
                                cls = obj3.getClass();
                                cls2 = cls5;
                                if (cls != cls2) {
                                    objectWriter = jSONSerializer.getObjectWriter(cls);
                                    cls3 = cls;
                                } else {
                                    cls3 = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                } else {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                }
                                cls5 = cls3;
                            }
                            z4 = false;
                        } else {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                } else if (!apply(jSONSerializer, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            str = key;
                            if (str != null) {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            } else {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            }
                            if (obj3 == null) {
                            }
                            if (str2 instanceof String) {
                                String str15 = str2;
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer.println();
                                }
                                serializeWriter.writeFieldName(str15, r0);
                            } else {
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                } else {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                }
                                serializeWriter.write(58);
                            }
                            if (obj3 == null) {
                                serializeWriter.writeNull();
                                cls5 = cls5;
                            } else {
                                cls = obj3.getClass();
                                cls2 = cls5;
                                if (cls != cls2) {
                                    objectWriter = jSONSerializer.getObjectWriter(cls);
                                    cls3 = cls;
                                } else {
                                    cls3 = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                } else {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                }
                                cls5 = cls3;
                            }
                            z4 = false;
                        }
                    }
                    cls5 = cls5;
                    obj = obj;
                    cls5 = cls5;
                } else {
                    list2 = jSONSerializer.propertyFilters;
                    if (list2 == null && list2.size() > 0) {
                        if (key == null || (key instanceof String)) {
                            if (apply(jSONSerializer, obj, key, value)) {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!apply(jSONSerializer, obj, key, value)) {
                                        }
                                    } else if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    } else {
                                        key = processKey(jSONSerializer, obj, key, value);
                                    }
                                }
                                str = key;
                                if (str != null) {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                } else {
                                    str2 = str;
                                    z3 = true;
                                    objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                    obj3 = objProcessValue;
                                    r0 = z3;
                                }
                                if (obj3 == null) {
                                }
                                if (str2 instanceof String) {
                                    String str16 = str2;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str16, r0);
                                } else {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    } else {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 == null) {
                                    serializeWriter.writeNull();
                                    cls5 = cls5;
                                } else {
                                    cls = obj3.getClass();
                                    cls2 = cls5;
                                    if (cls != cls2) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls);
                                        cls3 = cls;
                                    } else {
                                        cls3 = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    }
                                    cls5 = cls3;
                                }
                                z4 = false;
                            }
                        } else if ((!key.getClass().isPrimitive() && !(key instanceof Number)) || apply(jSONSerializer, obj, JSON.toJSONString(key), value)) {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!apply(jSONSerializer, obj, key, value)) {
                                    }
                                } else if (!apply(jSONSerializer, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = processKey(jSONSerializer, obj, key, value);
                                } else {
                                    key = processKey(jSONSerializer, obj, key, value);
                                }
                            }
                            str = key;
                            if (str != null) {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            } else {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                                obj3 = objProcessValue;
                                r0 = z3;
                            }
                            if (obj3 == null) {
                            }
                            if (str2 instanceof String) {
                                String str17 = str2;
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer.println();
                                }
                                serializeWriter.writeFieldName(str17, r0);
                            } else {
                                if (!z4) {
                                    serializeWriter.write(44);
                                }
                                if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                } else {
                                    jSONSerializer.write(JSON.toJSONString(str2));
                                }
                                serializeWriter.write(58);
                            }
                            if (obj3 == null) {
                                serializeWriter.writeNull();
                                cls5 = cls5;
                            } else {
                                cls = obj3.getClass();
                                cls2 = cls5;
                                if (cls != cls2) {
                                    objectWriter = jSONSerializer.getObjectWriter(cls);
                                    cls3 = cls;
                                } else {
                                    cls3 = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                } else {
                                    objectWriter = objectSerializer;
                                    objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                }
                                cls5 = cls3;
                            }
                            z4 = false;
                        }
                        cls5 = cls5;
                        obj = obj;
                        cls5 = cls5;
                    } else {
                        list3 = this.propertyFilters;
                        if (list3 != null && list3.size() > 0) {
                            if (key != null || (key instanceof String)) {
                                if (!apply(jSONSerializer, obj, key, value)) {
                                    cls5 = cls5;
                                    obj = obj;
                                    cls5 = cls5;
                                }
                            } else if ((key.getClass().isPrimitive() || (key instanceof Number)) && !apply(jSONSerializer, obj, JSON.toJSONString(key), value)) {
                                cls5 = cls5;
                                obj = obj;
                                cls5 = cls5;
                            }
                        }
                        list4 = jSONSerializer.nameFilters;
                        if (list4 != null && list4.size() > 0) {
                            if (key != null || (key instanceof String)) {
                                key = processKey(jSONSerializer, obj, key, value);
                            } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                key = processKey(jSONSerializer, obj, JSON.toJSONString(key), value);
                            }
                        }
                        list5 = this.nameFilters;
                        if (list5 != null && list5.size() > 0) {
                            if (key != null || (key instanceof String)) {
                                key = processKey(jSONSerializer, obj, key, value);
                            } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                key = processKey(jSONSerializer, obj, JSON.toJSONString(key), value);
                            }
                        }
                        str = key;
                        if (str != null || (str instanceof String)) {
                            str2 = str;
                            z3 = true;
                            objProcessValue = processValue(jSONSerializer, null, obj, str2, value, i);
                        } else {
                            if ((str instanceof Map) || (str instanceof Collection)) {
                                str2 = str;
                                cls5 = cls5;
                                r0 = 1;
                                obj3 = value;
                            } else {
                                str2 = str;
                                z3 = true;
                                objProcessValue = processValue(jSONSerializer, null, obj, JSON.toJSONString(str), value, i);
                            }
                            if (obj3 == null || SerializerFeature.isEnabled(serializeWriter.features, i, SerializerFeature.WriteMapNullValue)) {
                                if (str2 instanceof String) {
                                    String str18 = str2;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str18, r0);
                                } else {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if ((!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING) || SerializerFeature.isEnabled(i, SerializerFeature.WriteNonStringKeyAsString)) && !(str2 instanceof Enum)) {
                                        jSONSerializer.write(JSON.toJSONString(str2));
                                    } else {
                                        jSONSerializer.write((Object) str2);
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 == null) {
                                    serializeWriter.writeNull();
                                    cls5 = cls5;
                                } else {
                                    cls = obj3.getClass();
                                    cls2 = cls5;
                                    if (cls != cls2) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls);
                                        cls3 = cls;
                                    } else {
                                        cls3 = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName) && (objectSerializer instanceof JavaBeanSerializer)) {
                                        if (type instanceof ParameterizedType) {
                                            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                            if (actualTypeArguments.length == 2) {
                                                type2 = actualTypeArguments[r0];
                                            } else {
                                                type2 = null;
                                            }
                                        } else {
                                            type2 = null;
                                        }
                                        objectWriter = objectSerializer;
                                        ((JavaBeanSerializer) objectSerializer).writeNoneASM(jSONSerializer, obj3, str2, type2, i);
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str2, null, i);
                                    }
                                    cls5 = cls3;
                                }
                                z4 = false;
                            } else {
                                obj = obj;
                                cls5 = cls5;
                            }
                        }
                        obj3 = objProcessValue;
                        r0 = z3;
                        if (obj3 == null) {
                        }
                        if (str2 instanceof String) {
                            String str19 = str2;
                            if (!z4) {
                                serializeWriter.write(44);
                            }
                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                jSONSerializer.println();
                            }
                            serializeWriter.writeFieldName(str19, r0);
                        } else {
                            if (!z4) {
                                serializeWriter.write(44);
                            }
                            if (!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                jSONSerializer.write(JSON.toJSONString(str2));
                            } else {
                                jSONSerializer.write(JSON.toJSONString(str2));
                            }
                            serializeWriter.write(58);
                        }
                        if (obj3 == null) {
                            serializeWriter.writeNull();
                            cls5 = cls5;
                        } else {
                            cls = obj3.getClass();
                            cls2 = cls5;
                            if (cls != cls2) {
                                objectWriter = jSONSerializer.getObjectWriter(cls);
                                cls3 = cls;
                            } else {
                                cls3 = cls2;
                            }
                            objectSerializer = objectWriter;
                            if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName)) {
                                objectWriter = objectSerializer;
                                objectWriter.write(jSONSerializer, obj3, str2, null, i);
                            } else {
                                objectWriter = objectSerializer;
                                objectWriter.write(jSONSerializer, obj3, str2, null, i);
                            }
                            cls5 = cls3;
                        }
                        z4 = false;
                    }
                }
            }
        }
        jSONSerializer.context = serialContext;
        jSONSerializer.decrementIdent();
        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat) && treeMap.size() > 0) {
            jSONSerializer.println();
        }
        if (z) {
            return;
        }
        serializeWriter.write(125);
    }
}
