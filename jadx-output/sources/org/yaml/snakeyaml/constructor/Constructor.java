package org.yaml.snakeyaml.constructor;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;

/* JADX INFO: loaded from: classes.dex */
public class Constructor extends SafeConstructor {
    protected final Map<Class<? extends Object>, TypeDescription> typeDefinitions;
    private final Map<Tag, Class<? extends Object>> typeTags;

    public Constructor() {
        this((Class<? extends Object>) Object.class);
    }

    public Constructor(Class<? extends Object> cls) {
        this(new TypeDescription(checkRoot(cls)));
    }

    private static Class<? extends Object> checkRoot(Class<? extends Object> cls) {
        if (cls != null) {
            return cls;
        }
        throw new NullPointerException("Root class must be provided.");
    }

    public Constructor(TypeDescription typeDescription) {
        if (typeDescription == null) {
            throw new NullPointerException("Root type must be provided.");
        }
        this.yamlConstructors.put(null, new ConstructYamlObject());
        if (!Object.class.equals(typeDescription.getType())) {
            this.rootTag = new Tag(typeDescription.getType());
        }
        this.typeTags = new HashMap();
        this.typeDefinitions = new HashMap();
        this.yamlClassConstructors.put(NodeId.scalar, new ConstructScalar());
        this.yamlClassConstructors.put(NodeId.mapping, new ConstructMapping());
        this.yamlClassConstructors.put(NodeId.sequence, new ConstructSequence());
        addTypeDescription(typeDescription);
    }

    public Constructor(String str) throws ClassNotFoundException {
        this((Class<? extends Object>) Class.forName(check(str)));
    }

    private static final String check(String str) {
        if (str == null) {
            throw new NullPointerException("Root type must be provided.");
        }
        if (str.trim().length() != 0) {
            return str;
        }
        throw new YAMLException("Root type must be provided.");
    }

    public TypeDescription addTypeDescription(TypeDescription typeDescription) {
        if (typeDescription == null) {
            throw new NullPointerException("TypeDescription is required.");
        }
        this.typeTags.put(typeDescription.getTag(), typeDescription.getType());
        return this.typeDefinitions.put(typeDescription.getType(), typeDescription);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public class ConstructMapping implements Construct {
        protected ConstructMapping() {
        }

        @Override // org.yaml.snakeyaml.constructor.Construct
        public Object construct(Node node) {
            MappingNode mappingNode = (MappingNode) node;
            if (Properties.class.isAssignableFrom(node.getType())) {
                Properties properties = new Properties();
                if (!node.isTwoStepsConstruction()) {
                    Constructor.this.constructMapping2ndStep(mappingNode, properties);
                    return properties;
                }
                throw new YAMLException("Properties must not be recursive.");
            }
            if (SortedMap.class.isAssignableFrom(node.getType())) {
                TreeMap treeMap = new TreeMap();
                if (!node.isTwoStepsConstruction()) {
                    Constructor.this.constructMapping2ndStep(mappingNode, treeMap);
                }
                return treeMap;
            }
            if (Map.class.isAssignableFrom(node.getType())) {
                if (node.isTwoStepsConstruction()) {
                    return Constructor.this.createDefaultMap();
                }
                return Constructor.this.constructMapping(mappingNode);
            }
            if (SortedSet.class.isAssignableFrom(node.getType())) {
                TreeSet treeSet = new TreeSet();
                Constructor.this.constructSet2ndStep(mappingNode, treeSet);
                return treeSet;
            }
            if (Collection.class.isAssignableFrom(node.getType())) {
                if (node.isTwoStepsConstruction()) {
                    return Constructor.this.createDefaultSet();
                }
                return Constructor.this.constructSet(mappingNode);
            }
            if (node.isTwoStepsConstruction()) {
                return createEmptyJavaBean(mappingNode);
            }
            return constructJavaBean2ndStep(mappingNode, createEmptyJavaBean(mappingNode));
        }

        @Override // org.yaml.snakeyaml.constructor.Construct
        public void construct2ndStep(Node node, Object obj) {
            if (Map.class.isAssignableFrom(node.getType())) {
                Constructor.this.constructMapping2ndStep((MappingNode) node, (Map) obj);
            } else if (Set.class.isAssignableFrom(node.getType())) {
                Constructor.this.constructSet2ndStep((MappingNode) node, (Set) obj);
            } else {
                constructJavaBean2ndStep((MappingNode) node, obj);
            }
        }

        protected Object createEmptyJavaBean(MappingNode mappingNode) {
            try {
                java.lang.reflect.Constructor<? extends Object> declaredConstructor = mappingNode.getType().getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(null);
            } catch (Exception e) {
                throw new YAMLException(e);
            }
        }

        /* JADX WARN: Code duplicated, block: B:24:0x009c A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:8:0x003c, B:10:0x0054, B:15:0x0066, B:17:0x006f, B:39:0x00f8, B:41:0x0106, B:46:0x011c, B:48:0x0124, B:50:0x0130, B:52:0x0134, B:53:0x013e, B:43:0x010e, B:45:0x0112, B:18:0x0078, B:20:0x0081, B:21:0x0086, B:23:0x0090, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00ad, B:32:0x00b6, B:33:0x00bf, B:35:0x00cb, B:36:0x00db, B:38:0x00e7), top: B:61:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:26:0x00a4 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:8:0x003c, B:10:0x0054, B:15:0x0066, B:17:0x006f, B:39:0x00f8, B:41:0x0106, B:46:0x011c, B:48:0x0124, B:50:0x0130, B:52:0x0134, B:53:0x013e, B:43:0x010e, B:45:0x0112, B:18:0x0078, B:20:0x0081, B:21:0x0086, B:23:0x0090, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00ad, B:32:0x00b6, B:33:0x00bf, B:35:0x00cb, B:36:0x00db, B:38:0x00e7), top: B:61:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:8:0x003c, B:10:0x0054, B:15:0x0066, B:17:0x006f, B:39:0x00f8, B:41:0x0106, B:46:0x011c, B:48:0x0124, B:50:0x0130, B:52:0x0134, B:53:0x013e, B:43:0x010e, B:45:0x0112, B:18:0x0078, B:20:0x0081, B:21:0x0086, B:23:0x0090, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00ad, B:32:0x00b6, B:33:0x00bf, B:35:0x00cb, B:36:0x00db, B:38:0x00e7), top: B:61:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00bf A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:8:0x003c, B:10:0x0054, B:15:0x0066, B:17:0x006f, B:39:0x00f8, B:41:0x0106, B:46:0x011c, B:48:0x0124, B:50:0x0130, B:52:0x0134, B:53:0x013e, B:43:0x010e, B:45:0x0112, B:18:0x0078, B:20:0x0081, B:21:0x0086, B:23:0x0090, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00ad, B:32:0x00b6, B:33:0x00bf, B:35:0x00cb, B:36:0x00db, B:38:0x00e7), top: B:61:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00cb A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:8:0x003c, B:10:0x0054, B:15:0x0066, B:17:0x006f, B:39:0x00f8, B:41:0x0106, B:46:0x011c, B:48:0x0124, B:50:0x0130, B:52:0x0134, B:53:0x013e, B:43:0x010e, B:45:0x0112, B:18:0x0078, B:20:0x0081, B:21:0x0086, B:23:0x0090, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00ad, B:32:0x00b6, B:33:0x00bf, B:35:0x00cb, B:36:0x00db, B:38:0x00e7), top: B:61:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00db A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:8:0x003c, B:10:0x0054, B:15:0x0066, B:17:0x006f, B:39:0x00f8, B:41:0x0106, B:46:0x011c, B:48:0x0124, B:50:0x0130, B:52:0x0134, B:53:0x013e, B:43:0x010e, B:45:0x0112, B:18:0x0078, B:20:0x0081, B:21:0x0086, B:23:0x0090, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00ad, B:32:0x00b6, B:33:0x00bf, B:35:0x00cb, B:36:0x00db, B:38:0x00e7), top: B:61:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00e7 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:8:0x003c, B:10:0x0054, B:15:0x0066, B:17:0x006f, B:39:0x00f8, B:41:0x0106, B:46:0x011c, B:48:0x0124, B:50:0x0130, B:52:0x0134, B:53:0x013e, B:43:0x010e, B:45:0x0112, B:18:0x0078, B:20:0x0081, B:21:0x0086, B:23:0x0090, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00ad, B:32:0x00b6, B:33:0x00bf, B:35:0x00cb, B:36:0x00db, B:38:0x00e7), top: B:61:0x003c }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        protected Object constructJavaBean2ndStep(MappingNode mappingNode, Object obj) {
            Class<?>[] actualTypeArguments;
            Constructor.this.flattenMapping(mappingNode);
            Class<? extends Object> type = mappingNode.getType();
            for (NodeTuple nodeTuple : mappingNode.getValue()) {
                if (nodeTuple.getKeyNode() instanceof ScalarNode) {
                    ScalarNode scalarNode = (ScalarNode) nodeTuple.getKeyNode();
                    Node valueNode = nodeTuple.getValueNode();
                    scalarNode.setType(String.class);
                    String str = (String) Constructor.this.constructObject(scalarNode);
                    try {
                        Property property = getProperty(type, str);
                        valueNode.setType(property.getType());
                        TypeDescription typeDescription = Constructor.this.typeDefinitions.get(type);
                        if (typeDescription != null) {
                            int i = AnonymousClass1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[valueNode.getNodeId().ordinal()];
                            if (i == 1) {
                                SequenceNode sequenceNode = (SequenceNode) valueNode;
                                Class<? extends Object> listPropertyType = typeDescription.getListPropertyType(str);
                                if (listPropertyType != null) {
                                    sequenceNode.setListType(listPropertyType);
                                } else if (property.getType().isArray()) {
                                    sequenceNode.setListType(property.getType().getComponentType());
                                } else if (valueNode.getNodeId() != NodeId.scalar) {
                                    if (valueNode.getNodeId() == NodeId.sequence) {
                                        ((SequenceNode) valueNode).setListType(actualTypeArguments[0]);
                                    } else if (valueNode.getTag().equals(Tag.SET)) {
                                        MappingNode mappingNode2 = (MappingNode) valueNode;
                                        mappingNode2.setOnlyKeyType(actualTypeArguments[0]);
                                        mappingNode2.setUseClassConstructor(true);
                                    } else if (property.getType().isAssignableFrom(Map.class)) {
                                        MappingNode mappingNode3 = (MappingNode) valueNode;
                                        mappingNode3.setTypes(actualTypeArguments[0], actualTypeArguments[1]);
                                        mappingNode3.setUseClassConstructor(true);
                                    }
                                }
                            } else {
                                if (i == 2) {
                                    MappingNode mappingNode4 = (MappingNode) valueNode;
                                    Class<? extends Object> mapKeyType = typeDescription.getMapKeyType(str);
                                    if (mapKeyType != null) {
                                        mappingNode4.setTypes(mapKeyType, typeDescription.getMapValueType(str));
                                    }
                                }
                                if (valueNode.getNodeId() != NodeId.scalar) {
                                    if (valueNode.getNodeId() == NodeId.sequence) {
                                        ((SequenceNode) valueNode).setListType(actualTypeArguments[0]);
                                    } else if (valueNode.getTag().equals(Tag.SET)) {
                                        MappingNode mappingNode5 = (MappingNode) valueNode;
                                        mappingNode5.setOnlyKeyType(actualTypeArguments[0]);
                                        mappingNode5.setUseClassConstructor(true);
                                    } else if (property.getType().isAssignableFrom(Map.class)) {
                                        MappingNode mappingNode6 = (MappingNode) valueNode;
                                        mappingNode6.setTypes(actualTypeArguments[0], actualTypeArguments[1]);
                                        mappingNode6.setUseClassConstructor(true);
                                    }
                                }
                            }
                        } else if (valueNode.getNodeId() != NodeId.scalar && (actualTypeArguments = property.getActualTypeArguments()) != null && actualTypeArguments.length > 0) {
                            if (valueNode.getNodeId() == NodeId.sequence) {
                                ((SequenceNode) valueNode).setListType(actualTypeArguments[0]);
                            } else if (valueNode.getTag().equals(Tag.SET)) {
                                MappingNode mappingNode7 = (MappingNode) valueNode;
                                mappingNode7.setOnlyKeyType(actualTypeArguments[0]);
                                mappingNode7.setUseClassConstructor(true);
                            } else if (property.getType().isAssignableFrom(Map.class)) {
                                MappingNode mappingNode8 = (MappingNode) valueNode;
                                mappingNode8.setTypes(actualTypeArguments[0], actualTypeArguments[1]);
                                mappingNode8.setUseClassConstructor(true);
                            }
                        }
                        Object objConstructObject = Constructor.this.constructObject(valueNode);
                        if ((property.getType() == Float.TYPE || property.getType() == Float.class) && (objConstructObject instanceof Double)) {
                            objConstructObject = Float.valueOf(((Double) objConstructObject).floatValue());
                        }
                        if (property.getType() == String.class && Tag.BINARY.equals(valueNode.getTag()) && (objConstructObject instanceof byte[])) {
                            objConstructObject = new String((byte[]) objConstructObject);
                        }
                        property.set(obj, objConstructObject);
                    } catch (Exception e) {
                        throw new ConstructorException("Cannot create property=" + str + " for JavaBean=" + obj, mappingNode.getStartMark(), e.getMessage(), valueNode.getStartMark(), e);
                    }
                } else {
                    throw new YAMLException("Keys must be scalars but found: " + nodeTuple.getKeyNode());
                }
            }
            return obj;
        }

        protected Property getProperty(Class<? extends Object> cls, String str) {
            return Constructor.this.getPropertyUtils().getProperty(cls, str);
        }
    }

    /* JADX INFO: renamed from: org.yaml.snakeyaml.constructor.Constructor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$yaml$snakeyaml$nodes$NodeId;

        static {
            int[] iArr = new int[NodeId.values().length];
            $SwitchMap$org$yaml$snakeyaml$nodes$NodeId = iArr;
            try {
                iArr[NodeId.sequence.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[NodeId.mapping.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected class ConstructYamlObject implements Construct {
        protected ConstructYamlObject() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Construct getConstructor(Node node) {
            node.setType(Constructor.this.getClassForNode(node));
            return Constructor.this.yamlClassConstructors.get(node.getNodeId());
        }

        @Override // org.yaml.snakeyaml.constructor.Construct
        public Object construct(Node node) {
            try {
                return getConstructor(node).construct(node);
            } catch (ConstructorException e) {
                throw e;
            } catch (Exception e2) {
                throw new ConstructorException(null, null, "Can't construct a java object for " + node.getTag() + "; exception=" + e2.getMessage(), node.getStartMark(), e2);
            }
        }

        @Override // org.yaml.snakeyaml.constructor.Construct
        public void construct2ndStep(Node node, Object obj) {
            try {
                getConstructor(node).construct2ndStep(node, obj);
            } catch (Exception e) {
                throw new ConstructorException(null, null, "Can't construct a second step for a java object for " + node.getTag() + "; exception=" + e.getMessage(), node.getStartMark(), e);
            }
        }
    }

    protected class ConstructScalar extends AbstractConstruct {
        protected ConstructScalar() {
        }

        @Override // org.yaml.snakeyaml.constructor.Construct
        public Object construct(Node node) {
            Object objConstructStandardJavaInstance;
            ScalarNode scalarNode = (ScalarNode) node;
            Class<? extends Object> type = scalarNode.getType();
            if (type.isPrimitive() || type == String.class || Number.class.isAssignableFrom(type) || type == Boolean.class || Date.class.isAssignableFrom(type) || type == Character.class || type == BigInteger.class || type == BigDecimal.class || Enum.class.isAssignableFrom(type) || Tag.BINARY.equals(scalarNode.getTag()) || Calendar.class.isAssignableFrom(type) || type == UUID.class) {
                return constructStandardJavaInstance(type, scalarNode);
            }
            java.lang.reflect.Constructor<?> declaredConstructor = null;
            int i = 0;
            for (java.lang.reflect.Constructor<?> constructor : type.getDeclaredConstructors()) {
                if (constructor.getParameterTypes().length == 1) {
                    i++;
                    declaredConstructor = constructor;
                }
            }
            if (declaredConstructor == null) {
                throw new YAMLException("No single argument constructor found for " + type);
            }
            if (i == 1) {
                objConstructStandardJavaInstance = constructStandardJavaInstance(declaredConstructor.getParameterTypes()[0], scalarNode);
            } else {
                Object objConstructScalar = Constructor.this.constructScalar(scalarNode);
                try {
                    declaredConstructor = type.getDeclaredConstructor(String.class);
                    objConstructStandardJavaInstance = objConstructScalar;
                } catch (Exception e) {
                    throw new YAMLException("Can't construct a java object for scalar " + scalarNode.getTag() + "; No String constructor found. Exception=" + e.getMessage(), e);
                }
            }
            try {
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(objConstructStandardJavaInstance);
            } catch (Exception e2) {
                throw new ConstructorException(null, null, "Can't construct a java object for scalar " + scalarNode.getTag() + "; exception=" + e2.getMessage(), scalarNode.getStartMark(), e2);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:109:0x01f2, code lost:
        
            if (r6 == java.lang.Float.TYPE) goto L110;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.lang.Object constructStandardJavaInstance(java.lang.Class r6, org.yaml.snakeyaml.nodes.ScalarNode r7) {
            /*
                Method dump skipped, instruction units count: 602
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.constructor.Constructor.ConstructScalar.constructStandardJavaInstance(java.lang.Class, org.yaml.snakeyaml.nodes.ScalarNode):java.lang.Object");
        }
    }

    protected class ConstructSequence implements Construct {
        protected ConstructSequence() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // org.yaml.snakeyaml.constructor.Construct
        public Object construct(Node node) {
            SequenceNode sequenceNode = (SequenceNode) node;
            if (Set.class.isAssignableFrom(node.getType())) {
                if (node.isTwoStepsConstruction()) {
                    throw new YAMLException("Set cannot be recursive.");
                }
                return Constructor.this.constructSet(sequenceNode);
            }
            if (Collection.class.isAssignableFrom(node.getType())) {
                if (node.isTwoStepsConstruction()) {
                    return Constructor.this.createDefaultList(sequenceNode.getValue().size());
                }
                return Constructor.this.constructSequence(sequenceNode);
            }
            if (node.getType().isArray()) {
                if (node.isTwoStepsConstruction()) {
                    return Constructor.this.createArray(node.getType(), sequenceNode.getValue().size());
                }
                return Constructor.this.constructArray(sequenceNode);
            }
            ArrayList<java.lang.reflect.Constructor> arrayList = new ArrayList(sequenceNode.getValue().size());
            int i = 0;
            for (java.lang.reflect.Constructor<?> constructor : node.getType().getDeclaredConstructors()) {
                if (sequenceNode.getValue().size() == constructor.getParameterTypes().length) {
                    arrayList.add(constructor);
                }
            }
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    Object[] objArr = new Object[sequenceNode.getValue().size()];
                    java.lang.reflect.Constructor constructor2 = (java.lang.reflect.Constructor) arrayList.get(0);
                    for (Node node2 : sequenceNode.getValue()) {
                        node2.setType(constructor2.getParameterTypes()[i]);
                        objArr[i] = Constructor.this.constructObject(node2);
                        i++;
                    }
                    try {
                        constructor2.setAccessible(true);
                        return constructor2.newInstance(objArr);
                    } catch (Exception e) {
                        throw new YAMLException(e);
                    }
                }
                List<? extends Object> listConstructSequence = Constructor.this.constructSequence(sequenceNode);
                Class<?>[] clsArr = new Class[listConstructSequence.size()];
                Iterator<? extends Object> it = listConstructSequence.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    clsArr[i2] = it.next().getClass();
                    i2++;
                }
                for (java.lang.reflect.Constructor constructor3 : arrayList) {
                    Class<?>[] parameterTypes = constructor3.getParameterTypes();
                    int i3 = 0;
                    while (true) {
                        if (i3 < parameterTypes.length) {
                            if (!wrapIfPrimitive(parameterTypes[i3]).isAssignableFrom(clsArr[i3])) {
                                break;
                            }
                            i3++;
                        } else {
                            try {
                                constructor3.setAccessible(true);
                                return constructor3.newInstance(listConstructSequence.toArray());
                            } catch (Exception e2) {
                                throw new YAMLException(e2);
                            }
                        }
                    }
                }
            }
            throw new YAMLException("No suitable constructor with " + String.valueOf(sequenceNode.getValue().size()) + " arguments found for " + node.getType());
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final Class<? extends Object> wrapIfPrimitive(Class<?> cls) {
            if (!cls.isPrimitive()) {
                return cls;
            }
            if (cls == Integer.TYPE) {
                return Integer.class;
            }
            if (cls == Float.TYPE) {
                return Float.class;
            }
            if (cls == Double.TYPE) {
                return Double.class;
            }
            if (cls == Boolean.TYPE) {
                return Boolean.class;
            }
            if (cls == Long.TYPE) {
                return Long.class;
            }
            if (cls == Character.TYPE) {
                return Character.class;
            }
            if (cls == Short.TYPE) {
                return Short.class;
            }
            if (cls == Byte.TYPE) {
                return Byte.class;
            }
            throw new YAMLException("Unexpected primitive " + cls);
        }

        @Override // org.yaml.snakeyaml.constructor.Construct
        public void construct2ndStep(Node node, Object obj) {
            SequenceNode sequenceNode = (SequenceNode) node;
            if (List.class.isAssignableFrom(node.getType())) {
                Constructor.this.constructSequenceStep2(sequenceNode, (List) obj);
            } else {
                if (node.getType().isArray()) {
                    Constructor.this.constructArrayStep2(sequenceNode, obj);
                    return;
                }
                throw new YAMLException("Immutable objects cannot be recursive.");
            }
        }
    }

    protected Class<?> getClassForNode(Node node) {
        Class<? extends Object> cls = this.typeTags.get(node.getTag());
        if (cls != null) {
            return cls;
        }
        String className = node.getTag().getClassName();
        try {
            Class<?> classForName = getClassForName(className);
            this.typeTags.put(node.getTag(), (Class<? extends Object>) classForName);
            return classForName;
        } catch (ClassNotFoundException unused) {
            throw new YAMLException("Class not found: " + className);
        }
    }

    protected Class<?> getClassForName(String str) throws ClassNotFoundException {
        try {
            return Class.forName(str, true, Thread.currentThread().getContextClassLoader());
        } catch (ClassNotFoundException unused) {
            return Class.forName(str);
        }
    }
}
