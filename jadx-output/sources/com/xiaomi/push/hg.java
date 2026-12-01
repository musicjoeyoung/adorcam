package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes3.dex */
final class hg {

    static class a {
        fh a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f448a;

        a() {
        }
    }

    static a a(Exception exc) {
        m940a(exc);
        boolean z = exc instanceof gh;
        Throwable thA = exc;
        if (z) {
            gh ghVar = (gh) exc;
            thA = exc;
            if (ghVar.a() != null) {
                thA = ghVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        int iA = fy.a(thA);
        if (iA != 0) {
            aVar.a = fh.a(fh.GSLB_REQUEST_SUCCESS.a() + iA);
        }
        if (aVar.a == null) {
            aVar.a = fh.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.a == fh.GSLB_TCP_ERR_OTHER) {
            aVar.f448a = str;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m940a(Exception exc) {
        exc.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    static a b(Exception exc) {
        fh fhVar;
        Throwable cause;
        m940a(exc);
        boolean z = exc instanceof gh;
        Throwable thA = exc;
        if (z) {
            gh ghVar = (gh) exc;
            thA = exc;
            if (ghVar.a() != null) {
                thA = ghVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        int iA = fy.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA != 0) {
            aVar.a = fh.a(fh.CONN_SUCCESS.a() + iA);
            if (aVar.a == fh.CONN_BOSH_ERR && (cause = thA.getCause()) != null && (cause instanceof UnknownHostException)) {
                fhVar = fh.CONN_BOSH_UNKNOWNHOST;
            }
            if (aVar.a != fh.CONN_TCP_ERR_OTHER || aVar.a == fh.CONN_XMPP_ERR || aVar.a == fh.CONN_BOSH_ERR) {
                aVar.f448a = str;
            }
            return aVar;
        }
        fhVar = fh.CONN_XMPP_ERR;
        aVar.a = fhVar;
        if (aVar.a != fh.CONN_TCP_ERR_OTHER) {
            aVar.f448a = str;
        } else {
            aVar.f448a = str;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    static a c(Exception exc) {
        fh fhVar;
        m940a(exc);
        boolean z = exc instanceof gh;
        Throwable thA = exc;
        if (z) {
            gh ghVar = (gh) exc;
            thA = exc;
            if (ghVar.a() != null) {
                thA = ghVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        int iA = fy.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA == 105) {
            fhVar = fh.BIND_TCP_READ_TIMEOUT;
        } else if (iA == 199) {
            fhVar = fh.BIND_TCP_ERR;
        } else {
            if (iA == 499) {
                aVar.a = fh.BIND_BOSH_ERR;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    fhVar = fh.BIND_BOSH_ITEM_NOT_FOUND;
                }
                if (aVar.a != fh.BIND_TCP_ERR || aVar.a == fh.BIND_XMPP_ERR || aVar.a == fh.BIND_BOSH_ERR) {
                    aVar.f448a = str;
                }
                return aVar;
            }
            if (iA != 109) {
                fhVar = iA != 110 ? fh.BIND_XMPP_ERR : fh.BIND_TCP_BROKEN_PIPE;
            } else {
                fhVar = fh.BIND_TCP_CONNRESET;
            }
        }
        aVar.a = fhVar;
        if (aVar.a != fh.BIND_TCP_ERR) {
            aVar.f448a = str;
        } else {
            aVar.f448a = str;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    static a d(Exception exc) {
        fh fhVar;
        m940a(exc);
        boolean z = exc instanceof gh;
        Throwable thA = exc;
        if (z) {
            gh ghVar = (gh) exc;
            thA = exc;
            if (ghVar.a() != null) {
                thA = ghVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        int iA = fy.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA == 105) {
            fhVar = fh.CHANNEL_TCP_READTIMEOUT;
        } else if (iA == 199) {
            fhVar = fh.CHANNEL_TCP_ERR;
        } else {
            if (iA == 499) {
                aVar.a = fh.CHANNEL_BOSH_EXCEPTION;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    fhVar = fh.CHANNEL_BOSH_ITEMNOTFIND;
                }
                if (aVar.a != fh.CHANNEL_TCP_ERR || aVar.a == fh.CHANNEL_XMPPEXCEPTION || aVar.a == fh.CHANNEL_BOSH_EXCEPTION) {
                    aVar.f448a = str;
                }
                return aVar;
            }
            if (iA != 109) {
                fhVar = iA != 110 ? fh.CHANNEL_XMPPEXCEPTION : fh.CHANNEL_TCP_BROKEN_PIPE;
            } else {
                fhVar = fh.CHANNEL_TCP_CONNRESET;
            }
        }
        aVar.a = fhVar;
        if (aVar.a != fh.CHANNEL_TCP_ERR) {
            aVar.f448a = str;
        } else {
            aVar.f448a = str;
        }
        return aVar;
    }
}
