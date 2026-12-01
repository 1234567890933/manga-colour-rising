package b.b.c;

import android.app.Dialog;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class p extends b.m.b.l {
    @Override // b.m.b.l
    public void B0(Dialog dialog, int i) {
        if (!(dialog instanceof o)) {
            super.B0(dialog, i);
            return;
        }
        o oVar = (o) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        oVar.a().u(1);
    }

    @Override // b.m.b.l
    public Dialog z0(Bundle bundle) {
        return new o(k(), this.Z);
    }
}
