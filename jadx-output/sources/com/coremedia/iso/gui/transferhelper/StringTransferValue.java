package com.coremedia.iso.gui.transferhelper;

import com.coremedia.iso.boxes.Box;
import java.lang.reflect.Method;
import javax.swing.JTextField;

/* JADX INFO: loaded from: classes.dex */
public class StringTransferValue implements TransferValue {
    Box a;

    public StringTransferValue(JTextField jTextField, Box box, Method method) {
        this.a = box;
    }
}
