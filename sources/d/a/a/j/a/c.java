package d.a.a.j.a;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d.a.a.a f10839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f10840b = null;

    public c(d.a.a.a aVar) {
        c.d.b.b.a.b(aVar == d.a.a.a.UINT8 || aVar == d.a.a.a.FLOAT32, "Illegal data type for TensorImage: Only FLOAT32 and UINT8 are accepted");
        this.f10839a = aVar;
    }

    public ByteBuffer a() {
        d.a.a.j.b.a bVar;
        b bVar2 = this.f10840b;
        if (bVar2 == null) {
            throw new IllegalStateException("No image has been loaded yet.");
        }
        d.a.a.a aVar = this.f10839a;
        a aVar2 = (a) bVar2;
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            bVar = new d.a.a.j.b.b();
        } else {
            if (iOrdinal != 2) {
                throw new AssertionError("TensorBuffer does not support data type: " + aVar);
            }
            bVar = new d.a.a.j.b.c();
        }
        Bitmap bitmap = aVar2.f10838a;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        int i2 = 0;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = {height, width, 3};
        int iOrdinal2 = bVar.e().ordinal();
        if (iOrdinal2 == 0) {
            float[] fArr = new float[i * 3];
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                fArr[i3] = (iArr[i2] >> 16) & 255;
                int i5 = i4 + 1;
                fArr[i4] = (iArr[i2] >> 8) & 255;
                fArr[i5] = iArr[i2] & 255;
                i2++;
                i3 = i5 + 1;
            }
            bVar.i(fArr, iArr2);
        } else {
            if (iOrdinal2 != 2) {
                StringBuilder sbJ = c.a.a.a.a.j("The type of TensorBuffer, ");
                sbJ.append(bVar.f10841a);
                sbJ.append(", is unsupported.");
                throw new IllegalStateException(sbJ.toString());
            }
            byte[] bArr = new byte[i * 3];
            int i6 = 0;
            int i7 = 0;
            while (i6 < i) {
                int i8 = i7 + 1;
                bArr[i7] = (byte) ((iArr[i6] >> 16) & 255);
                int i9 = i8 + 1;
                bArr[i8] = (byte) ((iArr[i6] >> 8) & 255);
                bArr[i9] = (byte) (iArr[i6] & 255);
                i6++;
                i7 = i9 + 1;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.nativeOrder());
            c.d.b.b.a.c(byteBufferWrap, "Byte buffer cannot be null.");
            c.d.b.b.a.b(d.a.a.j.b.a.h(iArr2), "Values in TensorBuffer shape should be non-negative.");
            int iB = d.a.a.j.b.a.b(iArr2);
            boolean z = byteBufferWrap.limit() == bVar.g() * iB;
            StringBuilder sbJ2 = c.a.a.a.a.j("The size of byte buffer and the shape do not match. Expected: ");
            sbJ2.append(bVar.g() * iB);
            sbJ2.append(" Actual: ");
            sbJ2.append(byteBufferWrap.limit());
            c.d.b.b.a.b(z, sbJ2.toString());
            if (!bVar.f10844d && !Arrays.equals(iArr2, bVar.f10842b)) {
                throw new IllegalArgumentException();
            }
            bVar.f10842b = (int[]) iArr2.clone();
            bVar.f10843c = iB;
            byteBufferWrap.rewind();
            bVar.f10841a = byteBufferWrap;
        }
        return bVar.f10841a;
    }

    public void b(Bitmap bitmap) {
        this.f10840b = new a(bitmap);
    }
}
