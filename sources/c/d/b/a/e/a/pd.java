package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class pd implements c.d.b.a.a.x.d<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ed f6650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.d.b.a.a.x.a f6651b;

    public pd(vd vdVar, ed edVar, c.d.b.a.a.x.a aVar) {
        this.f6650a = edVar;
        this.f6651b = aVar;
    }

    @Override // c.d.b.a.a.x.d
    public final void a(c.d.b.a.a.a aVar) {
        try {
            String canonicalName = this.f6651b.getClass().getCanonicalName();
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
            this.f6650a.K0(aVar.a());
            this.f6650a.u3(aVar.f2950a, aVar.f2951b);
            this.f6650a.e0(aVar.f2950a);
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
