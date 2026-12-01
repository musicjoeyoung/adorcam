package org.yaml.snakeyaml.error;

import org.yaml.snakeyaml.scanner.Constant;

/* JADX INFO: loaded from: classes.dex */
public final class Mark {
    private String buffer;
    private int column;
    private int index;
    private int line;
    private String name;
    private int pointer;

    public Mark(String str, int i, int i2, int i3, String str2, int i4) {
        this.name = str;
        this.index = i;
        this.line = i2;
        this.column = i3;
        this.buffer = str2;
        this.pointer = i4;
    }

    private boolean isLineBreak(char c) {
        return Constant.NULL_OR_LINEBR.has(c);
    }

    public String get_snippet(int i, int i2) {
        String str;
        String str2;
        if (this.buffer == null) {
            return null;
        }
        float f = (i2 / 2) - 1;
        int i3 = this.pointer;
        while (true) {
            str = " ... ";
            if (i3 <= 0 || isLineBreak(this.buffer.charAt(i3 - 1))) {
                str2 = "";
                break;
            }
            int i4 = i3 - 1;
            if (this.pointer - i4 > f) {
                i3 += 4;
                str2 = " ... ";
                break;
            }
            i3 = i4;
        }
        int i5 = this.pointer;
        while (true) {
            if (i5 >= this.buffer.length() || isLineBreak(this.buffer.charAt(i5))) {
                str = "";
                break;
            }
            int i6 = i5 + 1;
            if (i6 - this.pointer > f) {
                i5 -= 4;
                break;
            }
            i5 = i6;
        }
        String strSubstring = this.buffer.substring(i3, i5);
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < i; i7++) {
            sb.append(" ");
        }
        sb.append(str2);
        sb.append(strSubstring);
        sb.append(str);
        sb.append("\n");
        for (int i8 = 0; i8 < ((this.pointer + i) - i3) + str2.length(); i8++) {
            sb.append(" ");
        }
        sb.append("^");
        return sb.toString();
    }

    public String get_snippet() {
        return get_snippet(4, 75);
    }

    public String toString() {
        String str = get_snippet();
        StringBuilder sb = new StringBuilder(" in ");
        sb.append(this.name);
        sb.append(", line ");
        sb.append(this.line + 1);
        sb.append(", column ");
        sb.append(this.column + 1);
        if (str != null) {
            sb.append(":\n");
            sb.append(str);
        }
        return sb.toString();
    }

    public String getName() {
        return this.name;
    }

    public int getLine() {
        return this.line;
    }

    public int getColumn() {
        return this.column;
    }

    public int getIndex() {
        return this.index;
    }
}
