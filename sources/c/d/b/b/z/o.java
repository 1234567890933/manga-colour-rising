package c.d.b.b.z;

import android.view.View;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: loaded from: classes.dex */
public class o implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f10327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Snackbar f10328c;

    public o(Snackbar snackbar, View.OnClickListener onClickListener) {
        this.f10328c = snackbar;
        this.f10327b = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f10327b.onClick(view);
        this.f10328c.b(1);
    }
}
