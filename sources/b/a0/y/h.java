package b.a0.y;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class h implements b.u.a.c.InterfaceC0045c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f455a;

    public h(Context context) {
        this.f455a = context;
    }

    @Override // b.u.a.c.InterfaceC0045c
    public b.u.a.c a(b.u.a.c.b bVar) {
        Context context = this.f455a;
        String str = bVar.f2099b;
        b.u.a.c.a aVar = bVar.f2100c;
        if (aVar == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.");
        }
        if (context == null) {
            throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new b.u.a.f.c(context, str, aVar, true);
    }
}
