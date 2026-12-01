package c.d.b.b.h;

import android.view.View;
import b.b.h.i.i;

/* JADX INFO: loaded from: classes.dex */
public class d implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f10056b;

    public d(e eVar) {
        this.f10056b = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i itemData = ((b) view).getItemData();
        e eVar = this.f10056b;
        if (eVar.A.s(itemData, eVar.z, 0)) {
            return;
        }
        itemData.setChecked(true);
    }
}
