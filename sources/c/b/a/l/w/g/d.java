package c.b.a.l.w.g;

import android.util.Log;
import c.b.a.l.o;
import c.b.a.l.r;
import c.b.a.l.u.w;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class d implements r<c> {
    @Override // c.b.a.l.d
    public boolean a(Object obj, File file, o oVar) throws Throwable {
        try {
            c.b.a.r.a.b(((c) ((w) obj).get()).f2770b.f2774a.f2776a.g().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e2) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e2);
            }
            return false;
        }
    }

    @Override // c.b.a.l.r
    public c.b.a.l.c b(o oVar) {
        return c.b.a.l.c.SOURCE;
    }
}
