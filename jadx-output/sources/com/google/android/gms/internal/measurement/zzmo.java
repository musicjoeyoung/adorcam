package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.0.2 */
/* JADX INFO: loaded from: classes3.dex */
final class zzmo extends IllegalArgumentException {
    zzmo(int i, int i2) {
        super("Unpaired surrogate at index " + i + " of " + i2);
    }
}
