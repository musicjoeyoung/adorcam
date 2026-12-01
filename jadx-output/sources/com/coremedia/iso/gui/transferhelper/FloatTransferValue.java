package com.coremedia.iso.gui.transferhelper;

import com.coremedia.iso.boxes.Box;
import java.lang.reflect.Method;
import javax.swing.JFormattedTextField;

/* JADX INFO: loaded from: classes.dex */
public class FloatTransferValue implements TransferValue {
    Box a;

    public FloatTransferValue(JFormattedTextField jFormattedTextField, Box box, Method method) {
        this.a = box;
    }
}
