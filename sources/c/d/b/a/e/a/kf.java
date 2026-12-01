package c.d.b.a.e.a;

import android.content.DialogInterface;
import android.content.Intent;
import android.provider.CalendarContract;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class kf implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mf f5623b;

    public kf(mf mfVar) {
        this.f5623b = mfVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        mf mfVar = this.f5623b;
        Objects.requireNonNull(mfVar);
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", mfVar.f6033e);
        data.putExtra("eventLocation", mfVar.i);
        data.putExtra("description", mfVar.h);
        long j = mfVar.f;
        if (j > -1) {
            data.putExtra("beginTime", j);
        }
        long j2 = mfVar.g;
        if (j2 > -1) {
            data.putExtra("endTime", j2);
        }
        data.setFlags(268435456);
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        c.d.b.a.a.v.b.g1.k(this.f5623b.f6032d, data);
    }
}
