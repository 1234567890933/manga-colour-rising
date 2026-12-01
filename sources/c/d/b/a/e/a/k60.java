package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class k60 extends q80<ln1> implements j7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f5564c;

    public k60(Set<la0<ln1>> set) {
        super(set);
        this.f5564c = new Bundle();
    }

    @Override // c.d.b.a.e.a.j7
    public final synchronized void a(String str, Bundle bundle) {
        this.f5564c.putAll(bundle);
        K0(j60.f5330a);
    }
}
