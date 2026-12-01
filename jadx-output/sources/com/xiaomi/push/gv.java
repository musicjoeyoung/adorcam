package com.xiaomi.push;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.messaging.Constants;
import com.lzy.okgo.model.Progress;
import com.xm.adorcam.views.AlertView;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public class gv {
    private static XmlPullParser a;

    public static gk a(String str, String str2, XmlPullParser xmlPullParser) {
        Object objM929a = gu.a().m929a("all", "xm:chat");
        if (objM929a == null || !(objM929a instanceof com.xiaomi.push.service.g)) {
            return null;
        }
        return ((com.xiaomi.push.service.g) objM929a).b(xmlPullParser);
    }

    public static gl a(XmlPullParser xmlPullParser, fw fwVar) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", TypedValues.TransitionType.S_TO);
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        gl.a aVarA = gl.a.a(xmlPullParser.getAttributeValue("", "type"));
        HashMap map = new HashMap();
        boolean z = false;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            map.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        gl gxVar = null;
        gr grVarM933a = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    grVarM933a = m933a(xmlPullParser);
                } else {
                    gxVar = new gl();
                    gxVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (gxVar == null) {
            if (gl.a.a == aVarA || gl.a.b == aVarA) {
                gw gwVar = new gw();
                gwVar.k(attributeValue);
                gwVar.m(attributeValue3);
                gwVar.n(attributeValue2);
                gwVar.a(gl.a.d);
                gwVar.l(attributeValue4);
                gwVar.a(new gr(gr.a.e));
                fwVar.a(gwVar);
                com.xiaomi.channel.commonutils.logger.b.d("iq usage error. send packet in packet parser.");
                return null;
            }
            gxVar = new gx();
        }
        gxVar.k(attributeValue);
        gxVar.m(attributeValue2);
        gxVar.l(attributeValue4);
        gxVar.n(attributeValue3);
        gxVar.a(aVarA);
        gxVar.a(grVarM933a);
        gxVar.a(map);
        return gxVar;
    }

    public static gn a(XmlPullParser xmlPullParser) throws XmlPullParserException, gh, IOException {
        String attributeValue;
        boolean z = false;
        String strNextText = null;
        if ("1".equals(xmlPullParser.getAttributeValue("", "s"))) {
            String attributeValue2 = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue5 = xmlPullParser.getAttributeValue("", TypedValues.TransitionType.S_TO);
            String attributeValue6 = xmlPullParser.getAttributeValue("", "type");
            com.xiaomi.push.service.az.b bVarA = com.xiaomi.push.service.az.a().a(attributeValue2, attributeValue5);
            if (bVarA == null) {
                bVarA = com.xiaomi.push.service.az.a().a(attributeValue2, attributeValue4);
            }
            if (bVarA == null) {
                throw new gh("the channel id is wrong while receiving a encrypted message");
            }
            gn gnVarA = null;
            while (!z) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    if (!"s".equals(xmlPullParser.getName())) {
                        throw new gh("error while receiving a encrypted message with wrong format");
                    }
                    if (xmlPullParser.next() != 4) {
                        throw new gh("error while receiving a encrypted message with wrong format");
                    }
                    String text = xmlPullParser.getText();
                    if ("5".equals(attributeValue2) || "6".equals(attributeValue2)) {
                        gm gmVar = new gm();
                        gmVar.l(attributeValue2);
                        gmVar.b(true);
                        gmVar.n(attributeValue4);
                        gmVar.m(attributeValue5);
                        gmVar.k(attributeValue3);
                        gmVar.f(attributeValue6);
                        gk gkVar = new gk("s", null, null, null);
                        gkVar.m920a(text);
                        gmVar.a(gkVar);
                        return gmVar;
                    }
                    a(com.xiaomi.push.service.bi.a(com.xiaomi.push.service.bi.a(bVarA.h, attributeValue3), text));
                    a.next();
                    gnVarA = a(a);
                } else if (next == 3 && xmlPullParser.getName().equals("message")) {
                    z = true;
                }
            }
            if (gnVarA != null) {
                return gnVarA;
            }
            throw new gh("error while receiving a encrypted message with wrong format");
        }
        gm gmVar2 = new gm();
        String attributeValue7 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue7 == null) {
            attributeValue7 = "ID_NOT_AVAILABLE";
        }
        gmVar2.k(attributeValue7);
        gmVar2.m(xmlPullParser.getAttributeValue("", TypedValues.TransitionType.S_TO));
        gmVar2.n(xmlPullParser.getAttributeValue("", "from"));
        gmVar2.l(xmlPullParser.getAttributeValue("", "chid"));
        gmVar2.a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            attributeValue = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            attributeValue = null;
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                gmVar2.b(attributeValue8);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                gmVar2.c(attributeValue9);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue10)) {
                gmVar2.d(attributeValue10);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue11 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue11)) {
                gmVar2.e(attributeValue11);
            }
        } catch (Exception unused5) {
        }
        gmVar2.a(!TextUtils.isEmpty(attributeValue) && attributeValue.equalsIgnoreCase("true"));
        gmVar2.f(xmlPullParser.getAttributeValue("", "type"));
        String strB = b(xmlPullParser);
        if (strB == null || "".equals(strB.trim())) {
            gn.q();
        } else {
            gmVar2.j(strB);
        }
        while (!z) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals("subject")) {
                    b(xmlPullParser);
                    gmVar2.g(m934a(xmlPullParser));
                } else if (name.equals("body")) {
                    String attributeValue12 = xmlPullParser.getAttributeValue("", "encode");
                    String strM934a = m934a(xmlPullParser);
                    if (TextUtils.isEmpty(attributeValue12)) {
                        gmVar2.h(strM934a);
                    } else {
                        gmVar2.a(strM934a, attributeValue12);
                    }
                } else if (name.equals("thread")) {
                    if (strNextText == null) {
                        strNextText = xmlPullParser.nextText();
                    }
                } else if (name.equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    gmVar2.a(m933a(xmlPullParser));
                } else {
                    gmVar2.a(a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals("message")) {
                z = true;
            }
        }
        gmVar2.i(strNextText);
        return gmVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gp m931a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        gp.b bVarValueOf = gp.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVarValueOf = gp.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                System.err.println("Found invalid presence type " + attributeValue);
            }
        }
        gp gpVar = new gp(bVarValueOf);
        gpVar.m(xmlPullParser.getAttributeValue("", TypedValues.TransitionType.S_TO));
        gpVar.n(xmlPullParser.getAttributeValue("", "from"));
        gpVar.l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        gpVar.k(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    gpVar.a(xmlPullParser.nextText());
                } else if (name.equals(Progress.PRIORITY)) {
                    try {
                        gpVar.a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        gpVar.a(0);
                    }
                } else if (name.equals("show")) {
                    String strNextText = xmlPullParser.nextText();
                    try {
                        gpVar.a(gp.a.valueOf(strNextText));
                    } catch (IllegalArgumentException unused4) {
                        System.err.println("Found invalid presence mode " + strNextText);
                    }
                } else if (name.equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    gpVar.a(m933a(xmlPullParser));
                } else {
                    gpVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return gpVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gq m932a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        gq gqVar = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                gqVar = new gq(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                z = true;
            }
        }
        return gqVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gr m933a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        String attributeValue = "-1";
        boolean z = false;
        String attributeValue2 = null;
        String attributeValue3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals("code")) {
                attributeValue = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i).equals("type")) {
                attributeValue3 = xmlPullParser.getAttributeValue("", "type");
            }
            if (xmlPullParser.getAttributeName(i).equals("reason")) {
                attributeValue2 = xmlPullParser.getAttributeValue("", "reason");
            }
        }
        String str = null;
        String strNextText = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals("text")) {
                    strNextText = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str = name;
                    } else {
                        arrayList.add(a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    z = true;
                }
            } else if (next == 4) {
                strNextText = xmlPullParser.getText();
            }
        }
        return new gr(Integer.parseInt(attributeValue), attributeValue3 == null ? AlertView.CANCEL : attributeValue3, attributeValue2, str, strNextText, arrayList);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m934a(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String str = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    private static void a(byte[] bArr) throws XmlPullParserException {
        if (a == null) {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e) {
                e.printStackTrace();
            }
        }
        a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    private static String b(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }
}
