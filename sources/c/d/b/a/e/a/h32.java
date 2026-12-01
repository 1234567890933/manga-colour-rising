package c.d.b.a.e.a;

import c.d.b.a.e.a.g32;
import c.d.b.a.e.a.h32;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class h32<MessageType extends h32<MessageType, BuilderType>, BuilderType extends g32<MessageType, BuilderType>> implements b62 {
    public int zza = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void h(Iterable<T> iterable, List<? super T> list) {
        Charset charset = h52.f4926a;
        Objects.requireNonNull(iterable);
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(iterable.size() + list.size());
        }
        int size = list.size();
        for (T t : iterable) {
            if (t == null) {
                int size2 = list.size();
                StringBuilder sb = new StringBuilder(37);
                sb.append("Element at index ");
                sb.append(size2 - size);
                sb.append(" is null.");
                String string = sb.toString();
                int size3 = list.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        throw new NullPointerException(string);
                    }
                    list.remove(size3);
                }
            } else {
                list.add(t);
            }
        }
    }

    @Override // c.d.b.a.e.a.b62
    public final byte[] E() {
        x42 x42Var = (x42) this;
        try {
            int iE = x42Var.e();
            byte[] bArr = new byte[iE];
            Logger logger = f42.f4485b;
            d42 d42Var = new d42(bArr, 0, iE);
            x42Var.r(d42Var);
            if (d42Var.z() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            String name = getClass().getName();
            throw new RuntimeException(c.a.a.a.a.g(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e2);
        }
    }

    @Override // c.d.b.a.e.a.b62
    public final x32 b() {
        x42 x42Var = (x42) this;
        try {
            int iE = x42Var.e();
            x32 x32Var = x32.f8300c;
            byte[] bArr = new byte[iE];
            Logger logger = f42.f4485b;
            d42 d42Var = new d42(bArr, 0, iE);
            x42Var.r(d42Var);
            if (d42Var.z() == 0) {
                return new u32(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            String name = getClass().getName();
            throw new RuntimeException(c.a.a.a.a.g(new StringBuilder(name.length() + 72), "Serializing ", name, " to a ByteString threw an IOException (should never happen)."), e2);
        }
    }

    public int f() {
        throw null;
    }

    public void g(int i) {
        throw null;
    }
}
