package com.googlecode.mp4parser.util;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class Path {
    static Pattern a = Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");

    private Path() {
    }

    public static Box a(Container container, String str) {
        List<Box> listA = a(container, str, true);
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    public static Box a(AbstractContainerBox abstractContainerBox, String str) {
        List<Box> listA = a(abstractContainerBox, str, true);
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    public static String a(Box box) {
        return a(box, "");
    }

    private static String a(Box box, String str) {
        Container containerE = box.e();
        int i = 0;
        for (Box box2 : containerE.g()) {
            if (box2.c().equals(box.c())) {
                if (box2 == box) {
                    break;
                }
                i++;
            }
        }
        String str2 = String.valueOf(String.format("/%s[%d]", box.c(), Integer.valueOf(i))) + str;
        return containerE instanceof Box ? a((Box) containerE, str2) : str2;
    }

    private static List<Box> a(Box box, String str, boolean z) {
        return a((Object) box, str, z);
    }

    private static List<Box> a(Container container, String str, boolean z) {
        return a((Object) container, str, z);
    }

    private static List<Box> a(AbstractContainerBox abstractContainerBox, String str, boolean z) {
        return a((Object) abstractContainerBox, str, z);
    }

    private static List<Box> a(Object obj, String str, boolean z) {
        String strSubstring;
        if (str.startsWith("/")) {
            String strSubstring2 = str.substring(1);
            while (obj instanceof Box) {
                obj = ((Box) obj).e();
            }
            str = strSubstring2;
        }
        if (str.length() == 0) {
            if (obj instanceof Box) {
                return Collections.singletonList((Box) obj);
            }
            throw new RuntimeException("Result of path expression seems to be the root container. This is not allowed!");
        }
        int i = 0;
        if (str.contains("/")) {
            strSubstring = str.substring(str.indexOf(47) + 1);
            str = str.substring(0, str.indexOf(47));
        } else {
            strSubstring = "";
        }
        Matcher matcher = a.matcher(str);
        if (!matcher.matches()) {
            throw new RuntimeException(String.valueOf(str) + " is invalid path.");
        }
        String strGroup = matcher.group(1);
        if ("..".equals(strGroup)) {
            return obj instanceof Box ? a(((Box) obj).e(), strSubstring, z) : Collections.emptyList();
        }
        if (!(obj instanceof Container)) {
            return Collections.emptyList();
        }
        int i2 = matcher.group(2) != null ? Integer.parseInt(matcher.group(3)) : -1;
        LinkedList linkedList = new LinkedList();
        for (Box box : ((Container) obj).g()) {
            if (box.c().matches(strGroup)) {
                if (i2 == -1 || i2 == i) {
                    linkedList.addAll(a(box, strSubstring, z));
                }
                i++;
            }
            if (z || i2 >= 0) {
                if (!linkedList.isEmpty()) {
                    return linkedList;
                }
            }
        }
        return linkedList;
    }

    public static Box b(Box box, String str) {
        List<Box> listA = a(box, str, true);
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    public static List<Box> b(Container container, String str) {
        return a(container, str, false);
    }

    public static List<Box> c(Box box, String str) {
        return a(box, str, false);
    }
}
