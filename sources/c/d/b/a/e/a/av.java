package c.d.b.a.e.a;

import java.io.EOFException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class av implements zv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f3590b = Logger.getLogger(av.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal<ByteBuffer> f3591a = new cu();

    public abstract ty a(String str, byte[] bArr, String str2);

    public final ty b(aq aqVar, uz uzVar) throws EOFException {
        int iA;
        long jLimit;
        long jC = aqVar.c();
        this.f3591a.get().rewind().limit(8);
        do {
            iA = aqVar.a(this.f3591a.get());
            if (iA == 8) {
                this.f3591a.get().rewind();
                long jH0 = b.v.c.h0(this.f3591a.get());
                byte[] bArr = null;
                if (jH0 < 8 && jH0 > 1) {
                    Logger logger = f3590b;
                    Level level = Level.SEVERE;
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Plausibility check failed: size < 8 (size = ");
                    sb.append(jH0);
                    sb.append("). Stop parsing!");
                    logger.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb.toString());
                    return null;
                }
                byte[] bArr2 = new byte[4];
                this.f3591a.get().get(bArr2);
                try {
                    String str = new String(bArr2, "ISO-8859-1");
                    if (jH0 == 1) {
                        this.f3591a.get().limit(16);
                        aqVar.a(this.f3591a.get());
                        this.f3591a.get().position(8);
                        jLimit = b.v.c.b1(this.f3591a.get()) - 16;
                    } else {
                        jLimit = jH0 == 0 ? ((long) aqVar.f3552b.limit()) - aqVar.c() : jH0 - 8;
                    }
                    if ("uuid".equals(str)) {
                        this.f3591a.get().limit(this.f3591a.get().limit() + 16);
                        aqVar.a(this.f3591a.get());
                        bArr = new byte[16];
                        for (int iPosition = this.f3591a.get().position() - 16; iPosition < this.f3591a.get().position(); iPosition++) {
                            bArr[iPosition - (this.f3591a.get().position() - 16)] = this.f3591a.get().get(iPosition);
                        }
                        jLimit -= 16;
                    }
                    long j = jLimit;
                    ty tyVarA = a(str, bArr, uzVar instanceof ty ? ((ty) uzVar).a() : "");
                    tyVarA.d(uzVar);
                    this.f3591a.get().rewind();
                    tyVarA.c(aqVar, this.f3591a.get(), j, this);
                    return tyVarA;
                } catch (UnsupportedEncodingException e2) {
                    throw new RuntimeException(e2);
                }
            }
        } while (iA >= 0);
        aqVar.d(jC);
        throw new EOFException();
    }
}
