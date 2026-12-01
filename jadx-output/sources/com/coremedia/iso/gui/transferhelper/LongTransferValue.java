package com.coremedia.iso.gui.transferhelper;

import com.coremedia.iso.boxes.Box;
import java.lang.reflect.Method;
import javax.swing.JFormattedTextField;

/* JADX INFO: loaded from: classes.dex */
public class LongTransferValue implements TransferValue {
    Box a;

    public LongTransferValue(JFormattedTextField jFormattedTextField, Box box, Method method) {
        this.a = box;
    }
}
