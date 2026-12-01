package c.d.b.a.b.i;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends c.d.b.a.e.c.a implements f {
    public i0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // c.d.b.a.b.i.f
    public final Account a() {
        Parcel parcelX = X(2, h0());
        Account account = (Account) c.d.b.a.e.c.c.a(parcelX, Account.CREATOR);
        parcelX.recycle();
        return account;
    }
}
