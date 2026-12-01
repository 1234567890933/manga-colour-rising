package c.d.b.a.e.a;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qi0 implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i6 f6880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ej0 f6881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m92<mi0> f6882c;

    public qi0(ue0 ue0Var, ke0 ke0Var, ej0 ej0Var, m92<mi0> m92Var) {
        this.f6880a = ue0Var.a(ke0Var.h());
        this.f6881b = ej0Var;
        this.f6882c = m92Var;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        String str = map.get("asset");
        try {
            this.f6880a.v0(this.f6882c.a(), str);
        } catch (RemoteException e2) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
            sb.append("Failed to call onCustomClick for asset ");
            sb.append(str);
            sb.append(".");
            b.v.c.w1(sb.toString(), e2);
        }
    }
}
