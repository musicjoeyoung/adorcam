package org.jdesktop.application.utils;

/* JADX INFO: loaded from: classes2.dex */
public enum PlatformType {
    DEFAULT("Default", "", new String[0]),
    SOLARIS("Solaris", "sol", "solaris"),
    FREE_BSD("FreeBSD", "bsd", "FreeBSD"),
    LINUX("Linux", "lin", "linux"),
    OS_X("Mac OS X", "osx", "mac os x"),
    WINDOWS("Windows", "win", "windows");

    private final String a;
    private final String b;
    private final String[] c;

    PlatformType(String str, String str2, String... strArr) {
        this.a = str;
        this.b = str2;
        this.c = strArr;
    }

    public String[] a() {
        return (String[]) this.c.clone();
    }

    public String b() {
        return this.b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
