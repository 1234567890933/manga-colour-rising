package c.d.b.a.e.d;

import c.d.b.a.e.d.l3;
import c.d.b.a.e.d.n3;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class l3<MessageType extends l3<MessageType, BuilderType>, BuilderType extends n3<MessageType, BuilderType>> implements e6 {
    public int zza = 0;

    public static <T> void f(Iterable<T> iterable, List<? super T> list) {
        Charset charset = w4.f9221a;
        Objects.requireNonNull(iterable);
        if (iterable instanceof l5) {
            List<?> listA = ((l5) iterable).a();
            l5 l5Var = (l5) list;
            int size = list.size();
            for (Object obj : listA) {
                if (obj == null) {
                    int size2 = l5Var.size() - size;
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String string = sb.toString();
                    int size3 = l5Var.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        l5Var.remove(size3);
                    }
                } else if (obj instanceof t3) {
                    l5Var.n((t3) obj);
                } else {
                    l5Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof n6) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size4 = list.size();
        for (T t : iterable) {
            if (t == null) {
                int size5 = list.size() - size4;
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Element at index ");
                sb2.append(size5);
                sb2.append(" is null.");
                String string2 = sb2.toString();
                int size6 = list.size();
                while (true) {
                    size6--;
                    if (size6 < size4) {
                        throw new NullPointerException(string2);
                    }
                    list.remove(size6);
                }
            } else {
                list.add(t);
            }
        }
    }

    @Override // c.d.b.a.e.d.e6
    public final t3 a() {
        u4 u4Var = (u4) this;
        try {
            int iB = u4Var.b();
            t3 t3Var = t3.f9176c;
            byte[] bArr = new byte[iB];
            Logger logger = e4.f8931b;
            e4.b bVar = new e4.b(bArr, iB);
            u4Var.d(bVar);
            if (bVar.a() == 0) {
                return new z3(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 62 + 10);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    public final byte[] g() {
        u4 u4Var = (u4) this;
        try {
            int iB = u4Var.b();
            byte[] bArr = new byte[iB];
            Logger logger = e4.f8931b;
            e4.b bVar = new e4.b(bArr, iB);
            u4Var.d(bVar);
            if (bVar.a() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(10 + name.length() + 62);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    public int h() {
        throw new UnsupportedOperationException();
    }

    public void i(int i) {
        throw new UnsupportedOperationException();
    }
}
