package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;

/* JADX INFO: loaded from: classes.dex */
public interface BoxParser {
    Box a(DataSource dataSource, Container container);
}
