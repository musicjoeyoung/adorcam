package org.jdesktop.application;

import com.xiaomi.mipush.sdk.Constants;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.AbstractButton;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.KeyStroke;
import javax.swing.border.EmptyBorder;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.jdesktop.application.utils.PlatformType;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceMap {
    private static Logger j = Logger.getLogger(ResourceMap.class.getName());
    private static final Object k = "null resource";
    private final ClassLoader a;
    private final ResourceMap b;
    private final List<String> c;
    private final String d;
    private Map<String, Object> e = null;
    private Locale f = Locale.getDefault();
    private Set<String> g = null;
    private boolean h = false;
    private PlatformType i;

    private static class ColorStringConverter extends ResourceConverter {
        ColorStringConverter() {
            super(Color.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverter.ResourceConverterException {
            if (!str.startsWith(MqttTopic.MULTI_LEVEL_WILDCARD)) {
                String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit.length < 3 || strArrSplit.length > 4) {
                    throw new ResourceConverter.ResourceConverterException("invalid R, G, B[, A] color string", str);
                }
                try {
                    return strArrSplit.length == 4 ? new Color(Integer.parseInt(strArrSplit[0].trim()), Integer.parseInt(strArrSplit[1].trim()), Integer.parseInt(strArrSplit[2].trim()), Integer.parseInt(strArrSplit[3].trim())) : new Color(Integer.parseInt(strArrSplit[0].trim()), Integer.parseInt(strArrSplit[1].trim()), Integer.parseInt(strArrSplit[2].trim()));
                } catch (NumberFormatException e) {
                    throw new ResourceConverter.ResourceConverterException("invalid R, G, B[, A] color string", str, e);
                }
            }
            int length = str.length();
            if (length == 7) {
                return Color.decode(str);
            }
            if (length != 9) {
                throw new ResourceConverter.ResourceConverterException("invalid #RRGGBB or #AARRGGBB color string", str);
            }
            return new Color(Integer.decode(MqttTopic.MULTI_LEVEL_WILDCARD + str.substring(3)).intValue() | (Integer.decode(str.substring(0, 3)).intValue() << 24), true);
        }
    }

    private static class DimensionStringConverter extends ResourceConverter {
        DimensionStringConverter() {
            super(Dimension.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverter.ResourceConverterException {
            List listB = ResourceMap.b(str, 2, "invalid x,y Dimension string");
            Dimension dimension = new Dimension();
            dimension.setSize(((Double) listB.get(0)).doubleValue(), ((Double) listB.get(1)).doubleValue());
            return dimension;
        }
    }

    private static class EmptyBorderStringConverter extends ResourceConverter {
        EmptyBorderStringConverter() {
            super(EmptyBorder.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverter.ResourceConverterException {
            List listB = ResourceMap.b(str, 4, "invalid top,left,bottom,right EmptyBorder string");
            return new EmptyBorder(((Double) listB.get(0)).intValue(), ((Double) listB.get(1)).intValue(), ((Double) listB.get(2)).intValue(), ((Double) listB.get(3)).intValue());
        }
    }

    private static class FontStringConverter extends ResourceConverter {
        FontStringConverter() {
            super(Font.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) {
            return Font.decode(str);
        }
    }

    private static class IconStringConverter extends ResourceConverter {
        IconStringConverter() {
            super(Icon.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) {
            return ResourceMap.b(str, resourceMap);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public boolean b(Class cls) {
            return cls.equals(Icon.class) || cls.equals(ImageIcon.class);
        }
    }

    private static class ImageStringConverter extends ResourceConverter {
        ImageStringConverter() {
            super(Image.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) {
            return ResourceMap.b(str, resourceMap).getImage();
        }
    }

    public static class InjectFieldException extends RuntimeException {
        private final Object a;

        public InjectFieldException(String str, Field field, Object obj, String str2) {
            super(String.format("%s: resource %s, field %s, target %s", str, str2, field, obj));
            this.a = obj;
        }
    }

    private static class InsetsStringConverter extends ResourceConverter {
        InsetsStringConverter() {
            super(Insets.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverter.ResourceConverterException {
            List listB = ResourceMap.b(str, 4, "invalid top,left,bottom,right Insets string");
            return new Insets(((Double) listB.get(0)).intValue(), ((Double) listB.get(1)).intValue(), ((Double) listB.get(2)).intValue(), ((Double) listB.get(3)).intValue());
        }
    }

    private static class KeyStrokeStringConverter extends ResourceConverter {
        private static final String d;
        private static final Pattern e;

        static {
            d = Toolkit.getDefaultToolkit().getMenuShortcutKeyMask() == 4 ? "meta" : "control";
            e = Pattern.compile("shortcut");
        }

        KeyStrokeStringConverter() {
            super(KeyStroke.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) {
            if (str.contains("shortcut")) {
                Toolkit.getDefaultToolkit().getMenuShortcutKeyMask();
                str = e.matcher(str).replaceFirst(d);
            }
            return KeyStroke.getKeyStroke(str);
        }
    }

    public static class LookupException extends RuntimeException {
        public LookupException(String str, String str2, Class cls) {
            super(String.format("%s: resource %s, type %s", str, str2, cls));
        }
    }

    private static class PointStringConverter extends ResourceConverter {
        PointStringConverter() {
            super(Point.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverter.ResourceConverterException {
            List listB = ResourceMap.b(str, 2, "invalid x,y Point string");
            Point point = new Point();
            point.setLocation(((Double) listB.get(0)).doubleValue(), ((Double) listB.get(1)).doubleValue());
            return point;
        }
    }

    public static class PropertyInjectionException extends RuntimeException {
        public PropertyInjectionException(String str, String str2, Component component, String str3) {
            super(String.format("%s: resource %s, property %s, component %s", str, str2, str3, component));
        }
    }

    private static class RectangleStringConverter extends ResourceConverter {
        RectangleStringConverter() {
            super(Rectangle.class);
        }

        @Override // org.jdesktop.application.ResourceConverter
        public Object a(String str, ResourceMap resourceMap) throws ResourceConverter.ResourceConverterException {
            List listB = ResourceMap.b(str, 4, "invalid x,y,width,height Rectangle string");
            Rectangle rectangle = new Rectangle();
            rectangle.setFrame(((Double) listB.get(0)).doubleValue(), ((Double) listB.get(1)).doubleValue(), ((Double) listB.get(2)).doubleValue(), ((Double) listB.get(3)).doubleValue());
            return rectangle;
        }
    }

    static {
        ResourceConverter[] resourceConverterArr = {new ColorStringConverter(), new IconStringConverter(), new ImageStringConverter(), new FontStringConverter(), new KeyStrokeStringConverter(), new DimensionStringConverter(), new PointStringConverter(), new RectangleStringConverter(), new InsetsStringConverter(), new EmptyBorderStringConverter()};
        for (int i = 0; i < 10; i++) {
            ResourceConverter.a(resourceConverterArr[i]);
        }
    }

    public ResourceMap(ResourceMap resourceMap, ClassLoader classLoader, List<String> list) {
        if (classLoader == null) {
            throw new IllegalArgumentException("null ClassLoader");
        }
        if (list == null || list.size() == 0) {
            throw new IllegalArgumentException("no bundle specified");
        }
        for (String str : list) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("invalid bundleName: \"" + str + "\"");
            }
        }
        String strA = a(list.get(0));
        for (String str2 : list) {
            if (!strA.equals(a(str2))) {
                throw new IllegalArgumentException("bundles not colocated: \"" + str2 + "\" != \"" + strA + "\"");
            }
        }
        this.b = resourceMap;
        this.a = classLoader;
        this.c = Collections.unmodifiableList(new ArrayList(list));
        this.d = strA.replace(".", "/") + "/";
    }

    private String a(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        return iLastIndexOf == -1 ? "" : str.substring(0, iLastIndexOf);
    }

    private synchronized Map<String, Object> a() {
        Locale locale = Locale.getDefault();
        if (this.f != locale) {
            this.h = false;
            this.f = locale;
        }
        if (!this.h) {
            String strB = e().b();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (int size = this.c.size() - 1; size >= 0; size--) {
                a(this.c.get(size), (Map<String, Object>) concurrentHashMap);
                if (!strB.isEmpty()) {
                    a(this.c.get(size) + "_" + strB, (Map<String, Object>) concurrentHashMap);
                }
            }
            this.e = concurrentHashMap;
            this.h = true;
        }
        return this.e;
    }

    private void a(Component component, PropertyDescriptor propertyDescriptor, String str) {
        Method writeMethod = propertyDescriptor.getWriteMethod();
        Class propertyType = propertyDescriptor.getPropertyType();
        if (writeMethod == null || propertyType == null || !c(str)) {
            if (propertyType != null) {
                throw new PropertyInjectionException("no value specified for resource", str, component, propertyDescriptor.getName());
            }
            if (writeMethod == null) {
                throw new PropertyInjectionException("can't set read-only property", str, component, propertyDescriptor.getName());
            }
            return;
        }
        Object objA = a(str, propertyType);
        String name = propertyDescriptor.getName();
        try {
            if ((!"text".equals(name) || !(component instanceof AbstractButton)) && (!"text".equals(name) || !(component instanceof JLabel))) {
                writeMethod.invoke(component, objA);
                return;
            }
            MnemonicText.a(component, (String) objA);
        } catch (Exception e) {
            PropertyInjectionException propertyInjectionException = new PropertyInjectionException("property setter failed", str, component, propertyDescriptor.getName());
            propertyInjectionException.initCause(e);
            throw propertyInjectionException;
        }
    }

    private void a(String str, Map<String, Object> map) {
        try {
            ResourceBundle bundle = ResourceBundle.getBundle(str, this.f, this.a);
            Enumeration<String> keys = bundle.getKeys();
            while (keys.hasMoreElements()) {
                String strNextElement = keys.nextElement();
                map.put(strNextElement, bundle.getObject(strNextElement));
            }
        } catch (MissingResourceException unused) {
        }
    }

    private void a(Field field, Object obj, String str) {
        Class<?> type = field.getType();
        if (!type.isArray()) {
            Object objA = a(str, (Class) type);
            if (objA != null) {
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                try {
                    field.set(obj, objA);
                    return;
                } catch (Exception e) {
                    InjectFieldException injectFieldException = new InjectFieldException("unable to set field's value", field, obj, str);
                    injectFieldException.initCause(e);
                    throw injectFieldException;
                }
            }
            return;
        }
        Class<?> componentType = type.getComponentType();
        Pattern patternCompile = Pattern.compile(str + "\\[([\\d]+)\\]");
        for (String str2 : h()) {
            Matcher matcher = patternCompile.matcher(str2);
            if (matcher.matches()) {
                Object objA2 = a(str2, (Class) componentType);
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                try {
                    Array.set(field.get(obj), Integer.parseInt(matcher.group(1)), objA2);
                } catch (Exception e2) {
                    InjectFieldException injectFieldException2 = new InjectFieldException("unable to set array element", field, obj, str);
                    injectFieldException2.initCause(e2);
                    throw injectFieldException2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<Double> b(String str, int i, String str2) throws ResourceConverter.ResourceConverterException {
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP, i + 1);
        if (strArrSplit.length != i) {
            throw new ResourceConverter.ResourceConverterException(str2, str);
        }
        ArrayList arrayList = new ArrayList(i);
        for (String str3 : strArrSplit) {
            try {
                arrayList.add(Double.valueOf(str3));
            } catch (NumberFormatException e) {
                throw new ResourceConverter.ResourceConverterException(str2, str, e);
            }
        }
        return arrayList;
    }

    private synchronized Set<String> b() {
        if (this.g == null) {
            HashSet hashSet = new HashSet(f());
            ResourceMap resourceMapD = d();
            if (resourceMapD != null) {
                hashSet.addAll(resourceMapD.h());
            }
            this.g = Collections.unmodifiableSet(hashSet);
        }
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImageIcon b(String str, ResourceMap resourceMap) throws ResourceConverter.ResourceConverterException {
        String strC = c(str, resourceMap);
        if (strC == null) {
            throw new ResourceConverter.ResourceConverterException(String.format("invalid image/icon path \"%s\"", str), str);
        }
        URL resource = resourceMap.c().getResource(strC);
        if (resource != null) {
            return new ImageIcon(resource);
        }
        throw new ResourceConverter.ResourceConverterException(String.format("couldn't find Icon resource \"%s\"", str), str);
    }

    private void b(Component component) {
        String name = component.getName();
        if (name != null) {
            for (String str : h()) {
                int iLastIndexOf = str.lastIndexOf(".");
                if (iLastIndexOf != -1 && name.equals(str.substring(0, iLastIndexOf))) {
                    try {
                        PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(component.getClass()).getPropertyDescriptors();
                        if (propertyDescriptors == null || propertyDescriptors.length <= 0) {
                            return;
                        }
                        for (String str2 : h()) {
                            int iLastIndexOf2 = str2.lastIndexOf(".");
                            if (name.equals(iLastIndexOf2 == -1 ? null : str2.substring(0, iLastIndexOf2))) {
                                int i = iLastIndexOf2 + 1;
                                if (i == str2.length()) {
                                    j.warning("component resource lacks property name suffix");
                                    return;
                                }
                                String strSubstring = str2.substring(i);
                                int length = propertyDescriptors.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        j.warning(String.format("[resource %s] component named %s doesn't have a property named %s", str2, name, strSubstring));
                                        break;
                                    }
                                    PropertyDescriptor propertyDescriptor = propertyDescriptors[i2];
                                    if (propertyDescriptor.getName().equals(strSubstring)) {
                                        a(component, propertyDescriptor, str2);
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                        return;
                    } catch (IntrospectionException e) {
                        PropertyInjectionException propertyInjectionException = new PropertyInjectionException("introspection failed", null, component, null);
                        propertyInjectionException.initCause(e);
                        throw propertyInjectionException;
                    }
                }
            }
        }
    }

    private void b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null key");
        }
    }

    private static String c(String str, ResourceMap resourceMap) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("/")) {
            if (str.length() > 1) {
                return str.substring(1);
            }
            return null;
        }
        return resourceMap.g() + str;
    }

    private String e(String str) {
        int i;
        if (str.trim().equals("${null}")) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = 0;
        while (true) {
            int iIndexOf = str.indexOf("${", i2);
            if (iIndexOf == -1) {
                stringBuffer.append(str.substring(i2));
                return stringBuffer.toString();
            }
            if (iIndexOf == 0 || (iIndexOf > 0 && str.charAt(iIndexOf - 1) != '\\')) {
                int iIndexOf2 = str.indexOf("}", iIndexOf);
                if (iIndexOf2 == -1 || iIndexOf2 <= (i = iIndexOf + 2)) {
                    throw new LookupException(String.format("no closing brace in \"%s\"", str), "<not found>", String.class);
                }
                String strSubstring = str.substring(i, iIndexOf2);
                String strA = a(strSubstring, new Object[0]);
                stringBuffer.append(str.substring(i2, iIndexOf));
                if (strA == null) {
                    throw new LookupException(String.format("no value for \"%s\" in \"%s\"", strSubstring, str), strSubstring, String.class);
                }
                stringBuffer.append(strA);
                i2 = iIndexOf2 + 1;
            } else {
                stringBuffer.append(str.substring(i2, iIndexOf - 1));
                stringBuffer.append("${");
                i2 = iIndexOf + 2;
            }
        }
    }

    public Object a(String str, Class cls) {
        Object objE;
        b(str);
        if (cls == null) {
            throw new IllegalArgumentException("null type");
        }
        if (cls.isPrimitive()) {
            if (cls == Boolean.TYPE) {
                cls = Boolean.class;
            } else if (cls == Character.TYPE) {
                cls = Character.class;
            } else if (cls == Byte.TYPE) {
                cls = Byte.class;
            } else if (cls == Short.TYPE) {
                cls = Short.class;
            } else if (cls == Integer.TYPE) {
                cls = Integer.class;
            } else if (cls == Long.TYPE) {
                cls = Long.class;
            } else if (cls == Float.TYPE) {
                cls = Float.class;
            } else if (cls == Double.TYPE) {
                cls = Double.class;
            }
        }
        ResourceMap resourceMapD = this;
        while (true) {
            if (resourceMapD == null) {
                objE = null;
                break;
            }
            if (resourceMapD.d(str)) {
                objE = resourceMapD.k(str);
                break;
            }
            resourceMapD = resourceMapD.d();
        }
        if (objE instanceof String) {
            String str2 = (String) objE;
            if (str2.contains("${")) {
                objE = e(str2);
                resourceMapD.a(str, objE);
            }
        }
        if (objE == null || cls.isAssignableFrom(objE.getClass())) {
            return objE;
        }
        if (!(objE instanceof String)) {
            throw new LookupException("named resource has wrong type", str, cls);
        }
        ResourceConverter resourceConverterA = ResourceConverter.a(cls);
        if (resourceConverterA == null) {
            throw new LookupException("no StringConverter for required type", str, cls);
        }
        try {
            Object objA = resourceConverterA.a((String) objE, resourceMapD);
            resourceMapD.a(str, objA);
            return objA;
        } catch (ResourceConverter.ResourceConverterException e) {
            LookupException lookupException = new LookupException("string conversion failed", str, cls);
            lookupException.initCause(e);
            throw lookupException;
        }
    }

    public String a(String str, Object... objArr) {
        if (objArr.length == 0) {
            return (String) a(str, String.class);
        }
        String str2 = (String) a(str, String.class);
        if (str2 == null) {
            return null;
        }
        return String.format(str2, objArr);
    }

    public void a(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("null target");
        }
        b(component);
    }

    public void a(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("null target");
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            throw new IllegalArgumentException("array target");
        }
        String str = cls.getSimpleName() + ".";
        for (Field field : cls.getDeclaredFields()) {
            Resource resource = (Resource) field.getAnnotation(Resource.class);
            if (resource != null) {
                String strKey = resource.key();
                if (strKey.length() <= 0) {
                    strKey = str + field.getName();
                }
                a(field, obj, strKey);
            }
        }
    }

    protected void a(String str, Object obj) {
        b(str);
        if ("platform".equals(str)) {
            a((PlatformType) obj);
            return;
        }
        Map<String, Object> mapA = a();
        if (mapA != null) {
            if (obj == null) {
                obj = k;
            }
            mapA.put(str, obj);
        }
    }

    public void a(PlatformType platformType) {
        if (platformType == null) {
            throw new IllegalArgumentException("Platform could not be null.");
        }
        if (this.i != null) {
            throw new IllegalStateException("The platform attribute is already set for this resource map.");
        }
        this.i = platformType;
    }

    public ClassLoader c() {
        return this.a;
    }

    public void c(Component component) {
        a(component);
        int i = 0;
        if (component instanceof JMenu) {
            Component[] menuComponents = ((JMenu) component).getMenuComponents();
            int length = menuComponents.length;
            while (i < length) {
                c(menuComponents[i]);
                i++;
            }
            return;
        }
        if (component instanceof Container) {
            Component[] components = ((Container) component).getComponents();
            int length2 = components.length;
            while (i < length2) {
                c(components[i]);
                i++;
            }
        }
    }

    public boolean c(String str) {
        b(str);
        if (d(str)) {
            return true;
        }
        ResourceMap resourceMapD = d();
        return resourceMapD != null && resourceMapD.c(str);
    }

    public ResourceMap d() {
        return this.b;
    }

    protected boolean d(String str) {
        b(str);
        Map<String, Object> mapA = a();
        return mapA != null && mapA.containsKey(str);
    }

    public PlatformType e() {
        PlatformType platformType = this.i;
        if (platformType != null) {
            return platformType;
        }
        ResourceMap resourceMap = this.b;
        return resourceMap != null ? resourceMap.e() : PlatformType.DEFAULT;
    }

    protected Set<String> f() {
        Map<String, Object> mapA = a();
        return mapA == null ? Collections.emptySet() : mapA.keySet();
    }

    public final Icon f(String str) {
        return (Icon) a(str, Icon.class);
    }

    public String g() {
        return this.d;
    }

    public final ImageIcon g(String str) {
        return (ImageIcon) a(str, ImageIcon.class);
    }

    public final Integer h(String str) {
        return (Integer) a(str, Integer.class);
    }

    public Set<String> h() {
        return b();
    }

    public Integer i(String str) {
        KeyStroke keyStrokeJ = j(str);
        if (keyStrokeJ != null) {
            return Integer.valueOf(keyStrokeJ.getKeyCode());
        }
        return null;
    }

    public final KeyStroke j(String str) {
        return (KeyStroke) a(str, KeyStroke.class);
    }

    protected Object k(String str) {
        b(str);
        Map<String, Object> mapA = a();
        Object obj = mapA != null ? mapA.get(str) : null;
        if (obj == k) {
            return null;
        }
        return obj;
    }
}
