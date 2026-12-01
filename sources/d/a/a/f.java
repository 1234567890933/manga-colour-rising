package d.a.a;

import java.util.HashMap;
import org.tensorflow.lite.NativeInterpreterWrapper;

/* JADX INFO: loaded from: classes.dex */
public class f implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public NativeInterpreterWrapper f10831b;

    public static class a extends e.a {
    }

    public f(NativeInterpreterWrapper nativeInterpreterWrapper) {
        this.f10831b = nativeInterpreterWrapper;
    }

    public void a() {
        if (this.f10831b == null) {
            throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
        }
    }

    public h c(int i) {
        a();
        return this.f10831b.a(i);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        NativeInterpreterWrapper nativeInterpreterWrapper = this.f10831b;
        if (nativeInterpreterWrapper != null) {
            nativeInterpreterWrapper.close();
            this.f10831b = null;
        }
    }

    public h d(int i) {
        a();
        return this.f10831b.c(i);
    }

    public void f(Object obj, Object obj2) {
        Object[] objArr = {obj};
        HashMap map = new HashMap();
        map.put(0, obj2);
        a();
        this.f10831b.d(objArr, map);
    }

    public void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
