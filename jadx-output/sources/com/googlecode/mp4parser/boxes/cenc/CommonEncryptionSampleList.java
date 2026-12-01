package com.googlecode.mp4parser.boxes.cenc;

import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractList;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes3.dex */
public class CommonEncryptionSampleList extends AbstractList<Sample> {
    static Cipher d;
    List<CencSampleAuxiliaryDataFormat> a;
    SecretKey b;
    List<Sample> c;

    private class EncryptedSampleImpl implements Sample {
        static final /* synthetic */ boolean e = true;
        private final Sample a;
        private final CencSampleAuxiliaryDataFormat b;
        private final Cipher c;

        private EncryptedSampleImpl(Sample sample, CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, Cipher cipher) {
            this.a = sample;
            this.b = cencSampleAuxiliaryDataFormat;
            this.c = cipher;
        }

        /* synthetic */ EncryptedSampleImpl(CommonEncryptionSampleList commonEncryptionSampleList, Sample sample, CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, Cipher cipher, EncryptedSampleImpl encryptedSampleImpl) {
            this(sample, cencSampleAuxiliaryDataFormat, cipher);
        }

        @Override // com.googlecode.mp4parser.authoring.Sample
        public long a() {
            return this.a.a();
        }

        @Override // com.googlecode.mp4parser.authoring.Sample
        public void a(WritableByteChannel writableByteChannel) throws IOException {
            ByteBuffer byteBuffer = (ByteBuffer) this.a.b().rewind();
            CommonEncryptionSampleList.this.a(this.b.a);
            try {
                List<CencSampleAuxiliaryDataFormat.Pair> list = this.b.b;
                if (list == null || list.size() <= 0) {
                    byte[] bArr = new byte[byteBuffer.limit()];
                    byteBuffer.get(bArr);
                    writableByteChannel.write(ByteBuffer.wrap(this.c.doFinal(bArr)));
                } else {
                    for (CencSampleAuxiliaryDataFormat.Pair pair : this.b.b) {
                        byte[] bArr2 = new byte[pair.a];
                        byteBuffer.get(bArr2);
                        writableByteChannel.write(ByteBuffer.wrap(bArr2));
                        long j = pair.b;
                        if (j > 0) {
                            int iA = CastUtils.a(j);
                            byte[] bArr3 = new byte[iA];
                            byteBuffer.get(bArr3);
                            boolean z = e;
                            if (!z && iA % 16 != 0) {
                                throw new AssertionError();
                            }
                            byte[] bArrUpdate = this.c.update(bArr3);
                            if (!z && bArrUpdate.length != iA) {
                                throw new AssertionError();
                            }
                            writableByteChannel.write(ByteBuffer.wrap(bArrUpdate));
                        }
                    }
                }
                byteBuffer.rewind();
            } catch (BadPaddingException e2) {
                throw new RuntimeException(e2);
            } catch (IllegalBlockSizeException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // com.googlecode.mp4parser.authoring.Sample
        public ByteBuffer b() {
            ByteBuffer byteBuffer = (ByteBuffer) this.a.b().rewind();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.limit());
            CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = this.b;
            CommonEncryptionSampleList.this.a(cencSampleAuxiliaryDataFormat.a);
            try {
                List<CencSampleAuxiliaryDataFormat.Pair> list = cencSampleAuxiliaryDataFormat.b;
                if (list != null) {
                    for (CencSampleAuxiliaryDataFormat.Pair pair : list) {
                        byte[] bArr = new byte[pair.a];
                        byteBuffer.get(bArr);
                        byteBufferAllocate.put(bArr);
                        long j = pair.b;
                        if (j > 0) {
                            int iA = CastUtils.a(j);
                            byte[] bArr2 = new byte[iA];
                            byteBuffer.get(bArr2);
                            boolean z = e;
                            if (!z && iA % 16 != 0) {
                                throw new AssertionError();
                            }
                            byte[] bArrUpdate = this.c.update(bArr2);
                            if (!z && bArrUpdate.length != iA) {
                                throw new AssertionError();
                            }
                            byteBufferAllocate.put(bArrUpdate);
                        }
                    }
                } else {
                    byte[] bArr3 = new byte[byteBuffer.limit()];
                    byteBuffer.get(bArr3);
                    byteBufferAllocate.put(this.c.doFinal(bArr3));
                }
                byteBuffer.rewind();
                byteBufferAllocate.rewind();
                return byteBufferAllocate;
            } catch (BadPaddingException e2) {
                throw new RuntimeException(e2);
            } catch (IllegalBlockSizeException e3) {
                throw new RuntimeException(e3);
            }
        }
    }

    static {
        try {
            d = Cipher.getInstance("AES/CTR/NoPadding");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        } catch (NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Sample get(int i) {
        return new EncryptedSampleImpl(this, this.c.get(i), this.a.get(i), d, null);
    }

    protected void a(byte[] bArr) {
        try {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            d.init(1, this.b, new IvParameterSpec(bArr2));
        } catch (InvalidAlgorithmParameterException e) {
            throw new RuntimeException(e);
        } catch (InvalidKeyException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.c.size();
    }
}
