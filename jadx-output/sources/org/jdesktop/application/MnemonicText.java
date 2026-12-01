package org.jdesktop.application;

import java.text.StringCharacterIterator;
import javax.swing.AbstractButton;
import javax.swing.JLabel;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
class MnemonicText {
    private MnemonicText() {
    }

    private static int a(char c) {
        return (c < 'a' || c > 'z') ? c : c - ' ';
    }

    private static int a(String str, char c) {
        if (str != null && str.length() >= 2) {
            StringCharacterIterator stringCharacterIterator = new StringCharacterIterator(str);
            int iIndexOf = 0;
            while (iIndexOf != -1) {
                iIndexOf = str.indexOf(c, iIndexOf);
                if (iIndexOf != -1) {
                    stringCharacterIterator.setIndex(iIndexOf);
                    char cPrevious = stringCharacterIterator.previous();
                    stringCharacterIterator.setIndex(iIndexOf);
                    char next = stringCharacterIterator.next();
                    boolean z = cPrevious == '\'' && next == '\'';
                    boolean zIsWhitespace = Character.isWhitespace(next);
                    if (!z && !zIsWhitespace && next != 65535) {
                        return iIndexOf;
                    }
                }
                if (iIndexOf != -1) {
                    iIndexOf++;
                }
            }
        }
        return -1;
    }

    public static void a(Object obj, String str) {
        int iA = a(str, Typography.amp);
        int i = -1;
        if (iA == -1) {
            iA = a(str, '_');
        }
        int iA2 = 0;
        if (iA != -1) {
            String str2 = str.substring(0, iA) + str.substring(iA + 1);
            iA2 = a(new StringCharacterIterator(str, iA).next());
            str = str2;
            i = iA;
        }
        if (obj instanceof javax.swing.Action) {
            a((javax.swing.Action) obj, str, iA2, i);
            return;
        }
        if (obj instanceof AbstractButton) {
            a((AbstractButton) obj, str, iA2, i);
        } else if (obj instanceof JLabel) {
            a((JLabel) obj, str, iA2, i);
        } else {
            throw new IllegalArgumentException("unrecognized target type " + obj);
        }
    }

    private static void a(AbstractButton abstractButton, String str, int i, int i2) {
        abstractButton.setText(str);
        if (i != 0) {
            abstractButton.setMnemonic(i);
        }
        if (i2 != -1) {
            abstractButton.setDisplayedMnemonicIndex(i2);
        }
    }

    private static void a(javax.swing.Action action, String str, int i, int i2) {
        action.putValue("Name", str);
        if (i != 0) {
            action.putValue("MnemonicKey", Integer.valueOf(i));
        }
        if (i2 != -1) {
            action.putValue("SwingDisplayedMnemonicIndexKey", Integer.valueOf(i2));
        }
    }

    private static void a(JLabel jLabel, String str, int i, int i2) {
        jLabel.setText(str);
        if (i != 0) {
            jLabel.setDisplayedMnemonic(i);
        }
        if (i2 != -1) {
            jLabel.setDisplayedMnemonicIndex(i2);
        }
    }
}
