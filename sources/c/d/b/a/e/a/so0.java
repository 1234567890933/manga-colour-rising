package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class so0 extends uc2 implements p9 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f7335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dn f7336e;
    public final /* synthetic */ uo0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so0(uo0 uo0Var, Object obj, String str, long j, dn dnVar) {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        this.f = uo0Var;
        this.f7333b = obj;
        this.f7334c = str;
        this.f7335d = j;
        this.f7336e = dnVar;
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            synchronized (this.f7333b) {
                uo0.c(this.f, this.f7334c, true, "", (int) (c.d.b.a.a.v.u.B.j.c() - this.f7335d));
                this.f.l.b(this.f7334c);
                this.f.o.K0(new r90(this.f7334c));
                this.f7336e.a(Boolean.TRUE);
            }
        } else {
            if (i != 3) {
                return false;
            }
            E(parcel.readString());
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // c.d.b.a.e.a.p9
    public final void E(String str) {
        synchronized (this.f7333b) {
            uo0.c(this.f, this.f7334c, false, str, (int) (c.d.b.a.a.v.u.B.j.c() - this.f7335d));
            this.f.l.c(this.f7334c, "error");
            this.f.o.O(this.f7334c, "error");
            this.f7336e.a(Boolean.FALSE);
        }
    }
}
