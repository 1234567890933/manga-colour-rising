package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class ud implements c.d.b.a.a.x.d<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ed f7662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vd f7663b;

    public ud(vd vdVar, ed edVar) {
        this.f7663b = vdVar;
        this.f7662a = edVar;
    }

    @Override // c.d.b.a.a.x.d
    public final void a(c.d.b.a.a.a aVar) {
        try {
            String canonicalName = this.f7663b.f7896b.getClass().getCanonicalName();
            int i = aVar.f2950a;
            String str = aVar.f2951b;
            String str2 = aVar.f2952c;
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 85 + String.valueOf(str).length() + String.valueOf(str2).length());
            sb.append(canonicalName);
            sb.append("failed to load mediation ad: ErrorCode = ");
            sb.append(i);
            sb.append(". ErrorMessage = ");
            sb.append(str);
            sb.append(". ErrorDomain = ");
            sb.append(str2);
            b.v.c.h1(sb.toString());
            this.f7662a.K0(aVar.a());
            this.f7662a.u3(aVar.f2950a, aVar.f2951b);
            this.f7662a.e0(aVar.f2950a);
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
