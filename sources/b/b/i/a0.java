package b.b.i;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Typeface f920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f921d;

    public a0(z zVar, TextView textView, Typeface typeface, int i) {
        this.f919b = textView;
        this.f920c = typeface;
        this.f921d = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f919b.setTypeface(this.f920c, this.f921d);
    }
}
