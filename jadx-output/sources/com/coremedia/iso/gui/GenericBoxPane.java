package com.coremedia.iso.gui;

import com.coremedia.iso.Hex;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.FullBox;
import com.coremedia.iso.gui.transferhelper.DateTransferValue;
import com.coremedia.iso.gui.transferhelper.StringTransferValue;
import com.coremedia.iso.gui.transferhelper.TransferHelperFactory;
import com.coremedia.iso.gui.transferhelper.TransferValue;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.util.Path;
import com.xiaomi.mipush.sdk.Constants;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.ListModel;
import javax.swing.event.DocumentListener;

/* JADX INFO: loaded from: classes.dex */
public class GenericBoxPane extends JPanel {
    static Properties d;
    private static final Collection<String> e;
    private Box a;
    GridBagLayout b;
    GridBagConstraints c;

    class ActivateOnChange implements DocumentListener {
        ActivateOnChange(GenericBoxPane genericBoxPane, JComponent jComponent) {
        }
    }

    private static class FourCcToName {
        private FourCcToName() {
        }

        public static String a(String str, byte[] bArr, String str2) {
            String property;
            if (bArr == null) {
                String property2 = GenericBoxPane.d.getProperty(str2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str);
                if (property2 != null || str == null) {
                    if (str == null) {
                        System.err.println("Type null! Parent: " + str2);
                    }
                    property = property2;
                } else {
                    property = GenericBoxPane.d.getProperty(str);
                }
            } else {
                if (!"uuid".equals(str)) {
                    throw new RuntimeException("we have a userType but no uuid box type. Something's wrong");
                }
                property = GenericBoxPane.d.getProperty(str2 + "-uuid[" + Hex.a(bArr).toUpperCase() + "]");
                if (property == null) {
                    property = GenericBoxPane.d.getProperty("uuid[" + Hex.a(bArr).toUpperCase() + "]");
                }
                if (property == null) {
                    property = GenericBoxPane.d.getProperty("uuid");
                }
            }
            return property == null ? GenericBoxPane.d.getProperty("default") : property;
        }
    }

    static {
        Properties properties = new Properties();
        d = properties;
        try {
            properties.load(GenericBoxPane.class.getResourceAsStream("/names.properties"));
            e = Arrays.asList("class", "boxes", "deadBytes", "type", "userType", "size", "displayName", "contentSize", "header", Constants.VERSION, "flags", "isoFile", "parent", "data", "omaDrmData", FirebaseAnalytics.Param.CONTENT, "tracks", "sampleSizeAtIndex", "numOfBytesToFirstChild");
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public GenericBoxPane(Box box) {
        Pattern.compile("(.*)\\((.*?)\\)");
        this.a = box;
        this.b = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.c = gridBagConstraints;
        gridBagConstraints.insets = new Insets(3, 3, 0, 0);
        setLayout(this.b);
        a();
        b();
    }

    private void a(String str, JComponent jComponent) {
        this.c.gridx = 0;
        this.c.weightx = 0.01d;
        this.c.fill = 0;
        JLabel jLabel = new JLabel(str);
        this.b.setConstraints(jLabel, this.c);
        this.c.gridx = 1;
        this.c.weightx = 1.0d;
        this.c.fill = 2;
        this.b.setConstraints(jComponent, this.c);
        add(jLabel);
        add(jComponent);
        this.c.gridy++;
    }

    protected void a() {
        JLabel jLabel = new JLabel();
        String strC = this.a.c();
        Box box = this.a;
        jLabel.setText(FourCcToName.a(strC, box instanceof AbstractBox ? ((AbstractBox) box).g() : null, this.a.e() instanceof Box ? ((Box) this.a.e()).c() : null));
        Font font = jLabel.getFont();
        this.c.gridwidth = 2;
        this.c.gridx = 0;
        this.c.gridy = 0;
        this.c.anchor = 18;
        jLabel.setFont(new Font(font.getFontName(), font.getStyle(), 20));
        this.b.setConstraints(jLabel, this.c);
        add(jLabel);
        this.c.gridwidth = 1;
        this.c.gridy++;
        a("path", new NonEditableJTextField(Path.a(this.a)));
        a("type", new NonEditableJTextField(this.a.c()));
        a("size", new NonEditableJTextField(String.valueOf(this.a.a())));
        Box box2 = this.a;
        if (box2 instanceof FullBox) {
            FullBox fullBox = (FullBox) box2;
            a(Constants.VERSION, new NonEditableJTextField(String.valueOf(fullBox.d())));
            a("flags", new NonEditableJTextField(Integer.toHexString(fullBox.b())));
        }
        this.c.gridwidth = 2;
        this.b.setConstraints(new JSeparator(), this.c);
        this.c.gridwidth = 1;
        this.c.gridy++;
    }

    protected void b() {
        JScrollPane jScrollPane;
        String str;
        boolean z;
        NonEditableJTextField nonEditableJTextField;
        JFormattedTextField jTextField;
        TransferValue dateTransferValue;
        try {
            PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(this.a.getClass()).getPropertyDescriptors();
            LinkedList linkedList = new LinkedList();
            JButton jButton = new JButton("Apply changes");
            jButton.setEnabled(false);
            jButton.addActionListener(new ActionListener(this, linkedList) { // from class: com.coremedia.iso.gui.GenericBoxPane.1
            });
            int length = propertyDescriptors.length;
            int i = 0;
            boolean z2 = false;
            while (i < length) {
                PropertyDescriptor propertyDescriptor = propertyDescriptors[i];
                String name = propertyDescriptor.getName();
                if (e.contains(name) || propertyDescriptor.getReadMethod() == null || AbstractBox.class.isAssignableFrom(propertyDescriptor.getReadMethod().getReturnType())) {
                    propertyDescriptors = propertyDescriptors;
                } else {
                    Object objInvoke = propertyDescriptor.getReadMethod().invoke(this.a, null);
                    if (objInvoke == null) {
                        nonEditableJTextField = new NonEditableJTextField("");
                    } else if (Number.class.isAssignableFrom(objInvoke.getClass())) {
                        if (propertyDescriptor.getWriteMethod() != null) {
                            jTextField = new JFormattedTextField(NumberFormat.getNumberInstance());
                            jTextField.setValue(objInvoke);
                            jTextField.getDocument().addDocumentListener(new ActivateOnChange(this, jButton));
                            dateTransferValue = TransferHelperFactory.a(objInvoke.getClass(), this.a, propertyDescriptor.getWriteMethod(), jTextField);
                            linkedList.add(dateTransferValue);
                            a(name, jTextField);
                            propertyDescriptors = propertyDescriptors;
                            z2 = true;
                        } else {
                            nonEditableJTextField = new NonEditableJTextField(objInvoke.toString());
                        }
                    } else if (objInvoke.getClass().equals(String.class)) {
                        if (propertyDescriptor.getWriteMethod() != null) {
                            jTextField = new JTextField(objInvoke.toString());
                            jTextField.getDocument().addDocumentListener(new ActivateOnChange(this, jButton));
                            dateTransferValue = new StringTransferValue(jTextField, this.a, propertyDescriptor.getWriteMethod());
                            linkedList.add(dateTransferValue);
                            a(name, jTextField);
                            propertyDescriptors = propertyDescriptors;
                            z2 = true;
                        } else {
                            nonEditableJTextField = new NonEditableJTextField(objInvoke.toString());
                        }
                    } else if (objInvoke.getClass().equals(Boolean.class)) {
                        if (propertyDescriptor.getWriteMethod() != null) {
                            a(name, new JCheckBox(objInvoke.toString(), (Icon) null, ((Boolean) objInvoke).booleanValue()));
                            propertyDescriptors = propertyDescriptors;
                            z2 = false;
                        } else {
                            nonEditableJTextField = new NonEditableJTextField(objInvoke.toString());
                        }
                    } else if (objInvoke.getClass().equals(Date.class)) {
                        if (propertyDescriptor.getWriteMethod() != null) {
                            jTextField = new JTextField(SimpleDateFormat.getDateTimeInstance().format((Date) objInvoke));
                            jTextField.getDocument().addDocumentListener(new ActivateOnChange(this, jButton));
                            dateTransferValue = new DateTransferValue(jTextField, this.a, propertyDescriptor.getWriteMethod());
                            linkedList.add(dateTransferValue);
                            a(name, jTextField);
                            propertyDescriptors = propertyDescriptors;
                            z2 = true;
                        } else {
                            nonEditableJTextField = new NonEditableJTextField(objInvoke.toString());
                        }
                    } else if (objInvoke.getClass().isArray()) {
                        int length2 = Array.getLength(objInvoke);
                        if (objInvoke.getClass().getComponentType().isAssignableFrom(String.class)) {
                            jScrollPane = new JScrollPane();
                            jScrollPane.getVerticalScrollBar().setUnitIncrement(16);
                            JList jList = new JList();
                            jList.setCellRenderer(new MultiLineCellRenderer());
                            jList.setModel(new ListModel(this, length2, objInvoke) { // from class: com.coremedia.iso.gui.GenericBoxPane.2
                                final /* synthetic */ Object a;

                                {
                                    this.a = objInvoke;
                                }
                            });
                            jScrollPane.getViewport().add(jList);
                            jScrollPane.setPreferredSize(new Dimension(400, 200));
                            str = name + "[" + length2 + "]";
                        } else if (length2 < 50) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("[");
                            if (length2 > 1000) {
                                length2 = 1000;
                                z = true;
                            } else {
                                z = false;
                            }
                            int i2 = 0;
                            while (i2 < length2) {
                                if (i2 > 0) {
                                    sb.append(", ");
                                }
                                Object obj = Array.get(objInvoke, i2);
                                sb.append(obj != null ? obj.toString() : "");
                                i2++;
                                propertyDescriptors = propertyDescriptors;
                            }
                            propertyDescriptors = propertyDescriptors;
                            if (z) {
                                sb.append(", ...");
                            }
                            sb.append("]");
                            a(name + "[" + length2 + "]", new NonEditableJTextField(sb.toString()));
                        } else {
                            jScrollPane = new JScrollPane();
                            jScrollPane.getVerticalScrollBar().setUnitIncrement(16);
                            JList jList2 = new JList();
                            jList2.setModel(new ListModel(this, length2, objInvoke) { // from class: com.coremedia.iso.gui.GenericBoxPane.3
                                final /* synthetic */ Object a;

                                {
                                    this.a = objInvoke;
                                }
                            });
                            jScrollPane.getViewport().add(jList2);
                            str = name + "[" + length2 + "]";
                        }
                        a(str, jScrollPane);
                    } else {
                        propertyDescriptors = propertyDescriptors;
                        if (List.class.isAssignableFrom(objInvoke.getClass())) {
                            JScrollPane jScrollPane2 = new JScrollPane();
                            jScrollPane2.getVerticalScrollBar().setUnitIncrement(16);
                            JList jList3 = new JList();
                            int size = ((List) objInvoke).size();
                            jList3.setModel(new ListModel(this, size, objInvoke) { // from class: com.coremedia.iso.gui.GenericBoxPane.4
                                final /* synthetic */ Object a;

                                {
                                    this.a = objInvoke;
                                }
                            });
                            jScrollPane2.getViewport().add(jList3);
                            a(name + "[" + size + "]", jScrollPane2);
                        }
                    }
                    a(name, nonEditableJTextField);
                    propertyDescriptors = propertyDescriptors;
                }
                i++;
                propertyDescriptors = propertyDescriptors;
            }
            if (z2) {
                this.c.gridx = 1;
                this.c.gridy++;
                this.c.fill = 0;
                this.c.anchor = 13;
                this.b.setConstraints(jButton, this.c);
                add(jButton);
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        } catch (IntrospectionException e4) {
            e4.printStackTrace();
        }
    }
}
