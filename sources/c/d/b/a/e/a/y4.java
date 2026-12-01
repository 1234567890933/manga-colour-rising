package c.d.b.a.e.a;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class y4 extends uc2 implements l5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f8489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f8490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f8491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8492e;
    public final int f;

    public y4(Drawable drawable, Uri uri, double d2, int i, int i2) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        this.f8489b = drawable;
        this.f8490c = uri;
        this.f8491d = d2;
        this.f8492e = i;
        this.f = i2;
    }

    public static l5 D3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof l5 ? (l5) iInterfaceQueryLocalInterface : new k5(iBinder);
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        if (i == 1) {
            c.d.b.a.c.a aVarA = a();
            parcel2.writeNoException();
            vc2.d(parcel2, aVarA);
            return true;
        }
        if (i == 2) {
            Uri uri = this.f8490c;
            parcel2.writeNoException();
            vc2.c(parcel2, uri);
            return true;
        }
        if (i == 3) {
            double d2 = this.f8491d;
            parcel2.writeNoException();
            parcel2.writeDouble(d2);
            return true;
        }
        if (i == 4) {
            i3 = this.f8492e;
        } else {
            if (i != 5) {
                return false;
            }
            i3 = this.f;
        }
        parcel2.writeNoException();
        parcel2.writeInt(i3);
        return true;
    }

    @Override // c.d.b.a.e.a.l5
    public final c.d.b.a.c.a a() {
        return new c.d.b.a.c.b(this.f8489b);
    }

    @Override // c.d.b.a.e.a.l5
    public final Uri b() {
        return this.f8490c;
    }

    @Override // c.d.b.a.e.a.l5
    public final int c() {
        return this.f8492e;
    }

    @Override // c.d.b.a.e.a.l5
    public final int d() {
        return this.f;
    }

    @Override // c.d.b.a.e.a.l5
    public final double e() {
        return this.f8491d;
    }
}
