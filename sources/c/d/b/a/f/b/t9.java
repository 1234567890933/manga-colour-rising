package c.d.b.a.f.b;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9744a;

    public t9(Context context) {
        Context applicationContext = context.getApplicationContext();
        Objects.requireNonNull(applicationContext, "null reference");
        this.f9744a = applicationContext;
    }
}
