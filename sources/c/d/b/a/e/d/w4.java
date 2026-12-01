package c.d.b.a.e.d;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f9221a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f9222b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f9222b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        int i = length + 0;
        try {
            if (length < 0) {
                throw e5.b();
            }
            if (length + 0 > Integer.MAX_VALUE) {
                throw e5.a();
            }
            int i2 = i + 0 + 0;
        } catch (e5 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int b(boolean z) {
        return z ? 1231 : 1237;
    }

    public static Object c(Object obj, Object obj2) {
        e6 e6Var = (e6) obj2;
        n3 n3Var = (n3) ((e6) obj).X();
        Objects.requireNonNull(n3Var);
        u4.b bVar = (u4.b) n3Var;
        if (!bVar.f9195b.getClass().isInstance(e6Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        bVar.f((u4) ((l3) e6Var));
        return bVar.i();
    }
}
