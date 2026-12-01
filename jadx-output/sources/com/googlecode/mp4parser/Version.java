package com.googlecode.mp4parser;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class Version {
    private static final Logger a = Logger.getLogger(Version.class.getName());

    static {
        try {
            new LineNumberReader(new InputStreamReader(Version.class.getResourceAsStream("/version.txt"))).readLine();
        } catch (IOException e) {
            a.warning(e.getMessage());
        }
    }
}
