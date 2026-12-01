package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import b.y.a;
import b.y.c;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarO = remoteActionCompat.f144a;
        if (aVar.i(1)) {
            cVarO = aVar.o();
        }
        remoteActionCompat.f144a = (IconCompat) cVarO;
        CharSequence charSequenceH = remoteActionCompat.f145b;
        if (aVar.i(2)) {
            charSequenceH = aVar.h();
        }
        remoteActionCompat.f145b = charSequenceH;
        CharSequence charSequenceH2 = remoteActionCompat.f146c;
        if (aVar.i(3)) {
            charSequenceH2 = aVar.h();
        }
        remoteActionCompat.f146c = charSequenceH2;
        remoteActionCompat.f147d = (PendingIntent) aVar.m(remoteActionCompat.f147d, 4);
        boolean zF = remoteActionCompat.f148e;
        if (aVar.i(5)) {
            zF = aVar.f();
        }
        remoteActionCompat.f148e = zF;
        boolean zF2 = remoteActionCompat.f;
        if (aVar.i(6)) {
            zF2 = aVar.f();
        }
        remoteActionCompat.f = zF2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        Objects.requireNonNull(aVar);
        IconCompat iconCompat = remoteActionCompat.f144a;
        aVar.p(1);
        aVar.w(iconCompat);
        CharSequence charSequence = remoteActionCompat.f145b;
        aVar.p(2);
        aVar.s(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f146c;
        aVar.p(3);
        aVar.s(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f147d;
        aVar.p(4);
        aVar.u(pendingIntent);
        boolean z = remoteActionCompat.f148e;
        aVar.p(5);
        aVar.q(z);
        boolean z2 = remoteActionCompat.f;
        aVar.p(6);
        aVar.q(z2);
    }
}
