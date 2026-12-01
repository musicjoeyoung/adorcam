package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class InitialObjectDescriptor extends ObjectDescriptorBase {
    private int e;
    int f;
    int g;
    int h;
    String i;
    int j;
    int k;
    int l;
    int m;
    int n;
    List<ESDescriptor> o = new ArrayList();
    List<ExtensionDescriptor> p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    List<BaseDescriptor> f1107q = new ArrayList();

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void a(ByteBuffer byteBuffer) {
        int iA;
        List list;
        List list2;
        int iG = IsoTypeReader.g(byteBuffer);
        this.e = (65472 & iG) >> 6;
        this.f = (iG & 63) >> 5;
        this.g = (iG & 31) >> 4;
        int iA2 = a();
        int i = iA2 - 2;
        if (this.f == 1) {
            int iM = IsoTypeReader.m(byteBuffer);
            this.h = iM;
            this.i = IsoTypeReader.a(byteBuffer, iM);
            iA = i - (this.h + 1);
        } else {
            this.j = IsoTypeReader.m(byteBuffer);
            this.k = IsoTypeReader.m(byteBuffer);
            this.l = IsoTypeReader.m(byteBuffer);
            this.m = IsoTypeReader.m(byteBuffer);
            this.n = IsoTypeReader.m(byteBuffer);
            iA = iA2 - 7;
            if (iA > 2) {
                BaseDescriptor baseDescriptorA = ObjectDescriptorFactory.a(-1, byteBuffer);
                iA -= baseDescriptorA.a();
                if (baseDescriptorA instanceof ESDescriptor) {
                    list = this.o;
                    baseDescriptorA = (ESDescriptor) baseDescriptorA;
                } else {
                    list = this.f1107q;
                }
                list.add(baseDescriptorA);
            }
        }
        if (iA > 2) {
            Object objA = ObjectDescriptorFactory.a(-1, byteBuffer);
            if (objA instanceof ExtensionDescriptor) {
                list2 = this.p;
                objA = (ExtensionDescriptor) objA;
            } else {
                list2 = this.f1107q;
            }
            list2.add(objA);
        }
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        return "InitialObjectDescriptor{objectDescriptorId=" + this.e + ", urlFlag=" + this.f + ", includeInlineProfileLevelFlag=" + this.g + ", urlLength=" + this.h + ", urlString='" + this.i + "', oDProfileLevelIndication=" + this.j + ", sceneProfileLevelIndication=" + this.k + ", audioProfileLevelIndication=" + this.l + ", visualProfileLevelIndication=" + this.m + ", graphicsProfileLevelIndication=" + this.n + ", esDescriptors=" + this.o + ", extensionDescriptors=" + this.p + ", unknownDescriptors=" + this.f1107q + '}';
    }
}
