package b.p;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, r> f1895a = new HashMap<>();

    public final void a() {
        for (r rVar : this.f1895a.values()) {
            Map<String, Object> map = rVar.f1894a;
            if (map != null) {
                synchronized (map) {
                    for (Object obj : rVar.f1894a.values()) {
                        if (obj instanceof Closeable) {
                            try {
                                ((Closeable) obj).close();
                            } catch (IOException e2) {
                                throw new RuntimeException(e2);
                            }
                        }
                    }
                }
            }
            rVar.a();
        }
        this.f1895a.clear();
    }
}
