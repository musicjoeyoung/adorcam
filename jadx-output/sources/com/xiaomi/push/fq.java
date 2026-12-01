package com.xiaomi.push;

import com.google.firebase.messaging.Constants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public class fq {
    private XmlPullParser a;

    fq() {
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.a = xmlPullParserNewPullParser;
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    gn a(byte[] bArr, fw fwVar) throws XmlPullParserException, gh, IOException {
        String name;
        String str;
        this.a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.a.next();
        int eventType = this.a.getEventType();
        String name2 = this.a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name2.equals("message")) {
            return gv.a(this.a);
        }
        if (name2.equals("iq")) {
            return gv.a(this.a, fwVar);
        }
        if (name2.equals("presence")) {
            return gv.m931a(this.a);
        }
        if (this.a.getName().equals("stream")) {
            return null;
        }
        if (this.a.getName().equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
            throw new gh(gv.m932a(this.a));
        }
        if (this.a.getName().equals("warning")) {
            this.a.next();
            name = this.a.getName();
            str = "multi-login";
        } else {
            name = this.a.getName();
            str = "bind";
        }
        name.equals(str);
        return null;
    }
}
