package org.jdesktop.application;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ResourceConverter {
    private static ResourceConverter[] b = {new BooleanResourceConverter("true", DebugKt.DEBUG_PROPERTY_VALUE_ON, "yes"), new IntegerResourceConverter(), new MessageFormatResourceConverter(), new FloatResourceConverter(), new DoubleResourceConverter(), new LongResourceConverter(), new ShortResourceConverter(), new ByteResourceConverter(), new URLResourceConverter(), new URIResourceConverter()};
    private static List<ResourceConverter> c = new ArrayList(Arrays.asList(b));
    protected final Class a;

    private static class BooleanResourceConverter extends ResourceConverter {
        private final String[] d;

        BooleanResourceConverter(String... strArr) {
            super(Boolean.class);
            this.d = strArr;
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) {
            String strTrim = str.trim();
            for (String str2 : this.d) {
                if (strTrim.equalsIgnoreCase(str2)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }

        @Override // org.jdesktop.application.ResourceConverter
        public boolean b(Class cls) {
            return cls.equals(Boolean.class) || cls.equals(Boolean.TYPE);
        }
    }

    private static class ByteResourceConverter extends INumberResourceConverter {
        ByteResourceConverter() {
            super(Byte.class, Byte.TYPE);
        }

        @Override // org.jdesktop.application.ResourceConverter.INumberResourceConverter
        protected Number a(String str, int i) {
            return Byte.valueOf(i == -1 ? Byte.decode(str).byteValue() : Byte.parseByte(str, i));
        }
    }

    private static class DoubleResourceConverter extends NumberResourceConverter {
        DoubleResourceConverter() {
            super(Double.class, Double.TYPE);
        }

        @Override // org.jdesktop.application.ResourceConverter.NumberResourceConverter
        protected Number a(String str) {
            return Double.valueOf(Double.parseDouble(str));
        }
    }

    private static class FloatResourceConverter extends NumberResourceConverter {
        FloatResourceConverter() {
            super(Float.class, Float.TYPE);
        }

        @Override // org.jdesktop.application.ResourceConverter.NumberResourceConverter
        protected Number a(String str) {
            return Float.valueOf(Float.parseFloat(str));
        }
    }

    private static abstract class INumberResourceConverter extends ResourceConverter {
        private final Class d;

        INumberResourceConverter(Class cls, Class cls2) {
            super(cls);
            this.d = cls2;
        }

        protected abstract Number a(String str, int i);

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverterException {
            try {
                String[] strArrSplit = str.split("&");
                return a(strArrSplit[0], strArrSplit.length == 2 ? Integer.parseInt(strArrSplit[1]) : -1);
            } catch (NumberFormatException e) {
                throw new ResourceConverterException("invalid " + this.a.getSimpleName(), str, e);
            }
        }

        @Override // org.jdesktop.application.ResourceConverter
        public boolean b(Class cls) {
            return cls.equals(this.a) || cls.equals(this.d);
        }
    }

    private static class IntegerResourceConverter extends INumberResourceConverter {
        IntegerResourceConverter() {
            super(Integer.class, Integer.TYPE);
        }

        @Override // org.jdesktop.application.ResourceConverter.INumberResourceConverter
        protected Number a(String str, int i) {
            return Integer.valueOf(i == -1 ? Integer.decode(str).intValue() : Integer.parseInt(str, i));
        }
    }

    private static class LongResourceConverter extends INumberResourceConverter {
        LongResourceConverter() {
            super(Long.class, Long.TYPE);
        }

        @Override // org.jdesktop.application.ResourceConverter.INumberResourceConverter
        protected Number a(String str, int i) {
            return Long.valueOf(i == -1 ? Long.decode(str).longValue() : Long.parseLong(str, i));
        }
    }

    private static class MessageFormatResourceConverter extends ResourceConverter {
        MessageFormatResourceConverter() {
            super(MessageFormat.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) {
            return new MessageFormat(str);
        }
    }

    private static abstract class NumberResourceConverter extends ResourceConverter {
        private final Class d;

        NumberResourceConverter(Class cls, Class cls2) {
            super(cls);
            this.d = cls2;
        }

        protected abstract Number a(String str);

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverterException {
            try {
                return a(str);
            } catch (NumberFormatException e) {
                throw new ResourceConverterException("invalid " + this.a.getSimpleName(), str, e);
            }
        }

        @Override // org.jdesktop.application.ResourceConverter
        public boolean b(Class cls) {
            return cls.equals(this.a) || cls.equals(this.d);
        }
    }

    public static class ResourceConverterException extends Exception {
        private final String a;

        public ResourceConverterException(String str, String str2) {
            super(str);
            this.a = a(str2);
        }

        public ResourceConverterException(String str, String str2, Throwable th) {
            super(str, th);
            this.a = a(str2);
        }

        private String a(String str) {
            int length = str.length();
            if (length < 128) {
                return str;
            }
            return str.substring(0, 128) + "...[" + (length - 128) + " more characters]";
        }

        @Override // java.lang.Throwable
        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(super.toString());
            stringBuffer.append(" string: \"");
            stringBuffer.append(this.a);
            stringBuffer.append("\"");
            return stringBuffer.toString();
        }
    }

    private static class ShortResourceConverter extends INumberResourceConverter {
        ShortResourceConverter() {
            super(Short.class, Short.TYPE);
        }

        @Override // org.jdesktop.application.ResourceConverter.INumberResourceConverter
        protected Number a(String str, int i) {
            return Short.valueOf(i == -1 ? Short.decode(str).shortValue() : Short.parseShort(str, i));
        }
    }

    private static class URIResourceConverter extends ResourceConverter {
        URIResourceConverter() {
            super(URI.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverterException {
            try {
                return new URI(str);
            } catch (URISyntaxException e) {
                throw new ResourceConverterException("invalid URI", str, e);
            }
        }
    }

    private static class URLResourceConverter extends ResourceConverter {
        URLResourceConverter() {
            super(URL.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverterException {
            try {
                return new URL(str);
            } catch (MalformedURLException e) {
                throw new ResourceConverterException("invalid URL", str, e);
            }
        }
    }

    private ResourceConverter() {
        this.a = null;
    }

    protected ResourceConverter(Class cls) {
        if (cls == null) {
            throw new IllegalArgumentException("null type");
        }
        this.a = cls;
    }

    public static ResourceConverter a(Class cls) {
        if (cls == null) {
            throw new IllegalArgumentException("null type");
        }
        for (ResourceConverter resourceConverter : c) {
            if (resourceConverter.b(cls)) {
                return resourceConverter;
            }
        }
        return null;
    }

    public static void a(ResourceConverter resourceConverter) {
        if (resourceConverter == null) {
            throw new IllegalArgumentException("null resourceConverter");
        }
        c.add(resourceConverter);
    }

    public abstract Object a(String str, ResourceMap resourceMap);

    public boolean b(Class cls) {
        return this.a.equals(cls);
    }
}
