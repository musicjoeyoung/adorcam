package org.jdesktop.application.session;

/* JADX INFO: loaded from: classes2.dex */
public class TableState {
    private int[] a;

    public TableState() {
        this.a = new int[0];
    }

    public TableState(int[] iArr) {
        this.a = new int[0];
        this.a = a(iArr);
    }

    private int[] a(int[] iArr) {
        if (iArr == null) {
            throw new IllegalArgumentException("invalid columnWidths");
        }
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public int[] a() {
        return a(this.a);
    }
}
