package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ul2 extends uc2 implements y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f7735c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.s.c f7736b;

    public ul2(c.d.b.a.a.s.c cVar) {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
        this.f7736b = cVar;
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        this.f7736b.a(parcel.readString(), parcel.readString());
        parcel2.writeNoException();
        return true;
    }

    @Override // c.d.b.a.e.a.y
    public final void K(String str, String str2) {
        this.f7736b.a(str, str2);
    }
}
