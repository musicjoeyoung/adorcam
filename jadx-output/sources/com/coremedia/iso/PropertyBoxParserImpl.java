package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class PropertyBoxParserImpl extends AbstractBoxParser {
    static String[] h = new String[0];
    Properties c;
    Pattern d = Pattern.compile("(.*)\\((.*?)\\)");
    StringBuilder e = new StringBuilder();
    String f;
    String[] g;

    public PropertyBoxParserImpl(String... strArr) {
        InputStream resourceAsStream = getClass().getResourceAsStream("/isoparser-default.properties");
        try {
            Properties properties = new Properties();
            this.c = properties;
            try {
                properties.load(resourceAsStream);
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                Enumeration<URL> resources = (contextClassLoader == null ? ClassLoader.getSystemClassLoader() : contextClassLoader).getResources("isoparser-custom.properties");
                while (resources.hasMoreElements()) {
                    InputStream inputStreamOpenStream = resources.nextElement().openStream();
                    try {
                        this.c.load(inputStreamOpenStream);
                        inputStreamOpenStream.close();
                    } catch (Throwable th) {
                        inputStreamOpenStream.close();
                        throw th;
                    }
                }
                for (String str : strArr) {
                    this.c.load(getClass().getResourceAsStream(str));
                }
                try {
                    resourceAsStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } catch (Throwable th2) {
            try {
                resourceAsStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            throw th2;
        }
    }

    @Override // com.coremedia.iso.AbstractBoxParser
    public Box a(String str, byte[] bArr, String str2) {
        b(str, bArr, str2);
        try {
            Class<?> cls = Class.forName(this.f);
            String[] strArr = this.g;
            if (strArr.length <= 0) {
                return (Box) cls.newInstance();
            }
            Class<?>[] clsArr = new Class[strArr.length];
            Object[] objArr = new Object[strArr.length];
            int i = 0;
            while (true) {
                String[] strArr2 = this.g;
                if (i >= strArr2.length) {
                    return (Box) cls.getConstructor(clsArr).newInstance(objArr);
                }
                if ("userType".equals(strArr2[i])) {
                    objArr[i] = bArr;
                    clsArr[i] = byte[].class;
                } else if ("type".equals(this.g[i])) {
                    objArr[i] = str;
                    clsArr[i] = String.class;
                } else {
                    if (!"parent".equals(this.g[i])) {
                        throw new InternalError("No such param: " + this.g[i]);
                    }
                    objArr[i] = str2;
                    clsArr[i] = String.class;
                }
                i++;
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException(e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    public void b(String str, byte[] bArr, String str2) {
        String property;
        if (bArr == null) {
            property = this.c.getProperty(str);
            if (property == null) {
                StringBuilder sb = this.e;
                sb.append(str2);
                sb.append('-');
                sb.append(str);
                String string = sb.toString();
                this.e.setLength(0);
                property = this.c.getProperty(string);
            }
        } else {
            if (!"uuid".equals(str)) {
                throw new RuntimeException("we have a userType but no uuid box type. Something's wrong");
            }
            property = this.c.getProperty("uuid[" + Hex.a(bArr).toUpperCase() + "]");
            if (property == null) {
                property = this.c.getProperty(String.valueOf(str2) + "-uuid[" + Hex.a(bArr).toUpperCase() + "]");
            }
            if (property == null) {
                property = this.c.getProperty("uuid");
            }
        }
        if (property == null) {
            property = this.c.getProperty("default");
        }
        if (property == null) {
            throw new RuntimeException("No box object found for " + str);
        }
        if (!property.endsWith(")")) {
            this.g = h;
            this.f = property;
            return;
        }
        Matcher matcher = this.d.matcher(property);
        if (!matcher.matches()) {
            throw new RuntimeException("Cannot work with that constructor: " + property);
        }
        this.f = matcher.group(1);
        if (matcher.group(2).length() == 0) {
            this.g = h;
        } else {
            this.g = matcher.group(2).length() > 0 ? matcher.group(2).split(Constants.ACCEPT_TIME_SEPARATOR_SP) : new String[0];
        }
    }
}
