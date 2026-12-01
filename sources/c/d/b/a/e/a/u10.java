package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class u10 extends d92 implements ty {
    public int j;
    public Date k;
    public Date l;
    public long m;
    public long n;
    public double o;
    public float p;
    public l92 q;
    public long r;

    public u10() {
        super("mvhd");
        this.o = 1.0d;
        this.p = 1.0f;
        this.q = l92.j;
    }

    @Override // c.d.b.a.e.a.d92
    public final void e(ByteBuffer byteBuffer) {
        long jH0;
        int i = byteBuffer.get();
        if (i < 0) {
            i += 256;
        }
        this.j = i;
        b.v.c.E0(byteBuffer);
        byteBuffer.get();
        if (!this.f4061c) {
            f();
        }
        if (this.j == 1) {
            this.k = wh1.I(b.v.c.b1(byteBuffer));
            this.l = wh1.I(b.v.c.b1(byteBuffer));
            this.m = b.v.c.h0(byteBuffer);
            jH0 = b.v.c.b1(byteBuffer);
        } else {
            this.k = wh1.I(b.v.c.h0(byteBuffer));
            this.l = wh1.I(b.v.c.h0(byteBuffer));
            this.m = b.v.c.h0(byteBuffer);
            jH0 = b.v.c.h0(byteBuffer);
        }
        this.n = jH0;
        this.o = b.v.c.i1(byteBuffer);
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        this.p = ((short) ((bArr[1] & 255) | ((short) ((bArr[0] << 8) & 65280)))) / 256.0f;
        b.v.c.E0(byteBuffer);
        b.v.c.h0(byteBuffer);
        b.v.c.h0(byteBuffer);
        this.q = new l92(b.v.c.i1(byteBuffer), b.v.c.i1(byteBuffer), b.v.c.i1(byteBuffer), b.v.c.i1(byteBuffer), b.v.c.l1(byteBuffer), b.v.c.l1(byteBuffer), b.v.c.l1(byteBuffer), b.v.c.i1(byteBuffer), b.v.c.i1(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.r = b.v.c.h0(byteBuffer);
    }

    public final String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("MovieHeaderBox[creationTime=");
        sbJ.append(this.k);
        sbJ.append(";modificationTime=");
        sbJ.append(this.l);
        sbJ.append(";timescale=");
        sbJ.append(this.m);
        sbJ.append(";duration=");
        sbJ.append(this.n);
        sbJ.append(";rate=");
        sbJ.append(this.o);
        sbJ.append(";volume=");
        sbJ.append(this.p);
        sbJ.append(";matrix=");
        sbJ.append(this.q);
        sbJ.append(";nextTrackId=");
        sbJ.append(this.r);
        sbJ.append("]");
        return sbJ.toString();
    }
}
