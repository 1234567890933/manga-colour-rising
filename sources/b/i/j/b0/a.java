package b.i.j.b0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f1518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1519d;

    public a(int i, b bVar, int i2) {
        this.f1517b = i;
        this.f1518c = bVar;
        this.f1519d = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f1517b);
        b bVar = this.f1518c;
        bVar.f1521a.performAction(this.f1519d, bundle);
    }
}
