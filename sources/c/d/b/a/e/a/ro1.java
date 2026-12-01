package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class ro1 extends c.d.b.a.a.v.e<wo1> {
    public final int w;

    public ro1(Context context, Looper looper, c.d.b.a.b.i.b.a aVar, c.d.b.a.b.i.b.InterfaceC0081b interfaceC0081b, int i) {
        super(context, looper, 116, aVar, interfaceC0081b);
        this.w = i;
    }

    @Override // c.d.b.a.b.i.b
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return iInterfaceQueryLocalInterface instanceof wo1 ? (wo1) iInterfaceQueryLocalInterface : new wo1(iBinder);
    }

    @Override // c.d.b.a.b.i.b
    public final int e() {
        return this.w;
    }

    @Override // c.d.b.a.b.i.b
    public final String g() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // c.d.b.a.b.i.b
    public final String h() {
        return "com.google.android.gms.gass.START";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final wo1 p() {
        return (wo1) f();
    }
}
