package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecialNames.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class SpecialNames {
    public static final Name ANONYMOUS;
    public static final Name ARRAY;
    public static final Name DEFAULT_NAME_FOR_COMPANION_OBJECT;
    public static final Name DESTRUCT;
    public static final Name ENUM_GET_ENTRIES;
    public static final Name IMPLICIT_SET_PARAMETER;
    public static final Name INIT;
    public static final SpecialNames INSTANCE = new SpecialNames();
    public static final Name ITERATOR;
    public static final Name LOCAL;
    public static final Name NO_NAME_PROVIDED;
    public static final Name RECEIVER;
    public static final Name ROOT_PACKAGE;
    public static final Name SAFE_IDENTIFIER_FOR_NO_NAME;
    public static final Name THIS;
    public static final Name UNARY;
    public static final Name UNARY_RESULT;
    public static final Name UNDERSCORE_FOR_UNUSED_VAR;

    private SpecialNames() {
    }

    static {
        Name nameSpecial = Name.special("<no name provided>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial, "special(\"<no name provided>\")");
        NO_NAME_PROVIDED = nameSpecial;
        Name nameSpecial2 = Name.special("<root package>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial2, "special(\"<root package>\")");
        ROOT_PACKAGE = nameSpecial2;
        Name nameIdentifier = Name.identifier("Companion");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(\"Companion\")");
        DEFAULT_NAME_FOR_COMPANION_OBJECT = nameIdentifier;
        Name nameIdentifier2 = Name.identifier("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier2, "identifier(\"no_name_in_P…_4cd0_b7f5_b46aa3cd5d40\")");
        SAFE_IDENTIFIER_FOR_NO_NAME = nameIdentifier2;
        Name nameSpecial3 = Name.special("<anonymous>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial3, "special(ANONYMOUS_STRING)");
        ANONYMOUS = nameSpecial3;
        Name nameSpecial4 = Name.special("<unary>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial4, "special(\"<unary>\")");
        UNARY = nameSpecial4;
        Name nameSpecial5 = Name.special("<unary-result>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial5, "special(\"<unary-result>\")");
        UNARY_RESULT = nameSpecial5;
        Name nameSpecial6 = Name.special("<this>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial6, "special(\"<this>\")");
        THIS = nameSpecial6;
        Name nameSpecial7 = Name.special("<init>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial7, "special(\"<init>\")");
        INIT = nameSpecial7;
        Name nameSpecial8 = Name.special("<iterator>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial8, "special(\"<iterator>\")");
        ITERATOR = nameSpecial8;
        Name nameSpecial9 = Name.special("<destruct>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial9, "special(\"<destruct>\")");
        DESTRUCT = nameSpecial9;
        Name nameSpecial10 = Name.special("<local>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial10, "special(\"<local>\")");
        LOCAL = nameSpecial10;
        Name nameSpecial11 = Name.special("<unused var>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial11, "special(\"<unused var>\")");
        UNDERSCORE_FOR_UNUSED_VAR = nameSpecial11;
        Name nameSpecial12 = Name.special("<set-?>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial12, "special(\"<set-?>\")");
        IMPLICIT_SET_PARAMETER = nameSpecial12;
        Name nameSpecial13 = Name.special("<array>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial13, "special(\"<array>\")");
        ARRAY = nameSpecial13;
        Name nameSpecial14 = Name.special("<receiver>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial14, "special(\"<receiver>\")");
        RECEIVER = nameSpecial14;
        Name nameSpecial15 = Name.special("<get-entries>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial15, "special(\"<get-entries>\")");
        ENUM_GET_ENTRIES = nameSpecial15;
    }

    @JvmStatic
    public static final Name safeIdentifier(Name name) {
        return (name == null || name.isSpecial()) ? SAFE_IDENTIFIER_FOR_NO_NAME : name;
    }

    public final boolean isSafeIdentifier(Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strAsString = name.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "name.asString()");
        return strAsString.length() > 0 && !name.isSpecial();
    }
}
