package b.b.i;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public class x0 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f1094a = new Object();

    public static Context a(Context context) {
        if (!(context instanceof x0) && !(context.getResources() instanceof z0)) {
            context.getResources();
            int i = f1.f974a;
        }
        return context;
    }
}
