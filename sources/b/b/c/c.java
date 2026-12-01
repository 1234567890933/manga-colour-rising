package b.b.c;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class c implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController f709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f710c;

    public c(AlertController.b bVar, AlertController alertController) {
        this.f710c = bVar;
        this.f709b = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f710c.o.onClick(this.f709b.f24b, i);
        if (this.f710c.q) {
            return;
        }
        this.f709b.f24b.dismiss();
    }
}
