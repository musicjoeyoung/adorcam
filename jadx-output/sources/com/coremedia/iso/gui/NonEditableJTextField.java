package com.coremedia.iso.gui;

import javax.swing.JTextField;
import javax.swing.text.Document;

/* JADX INFO: loaded from: classes.dex */
public class NonEditableJTextField extends JTextField {
    public NonEditableJTextField() {
    }

    public NonEditableJTextField(String str) {
        this(null, str, 0);
    }

    public NonEditableJTextField(Document document, String str, int i) {
        super(document, str, i);
        setEditable(false);
    }
}
