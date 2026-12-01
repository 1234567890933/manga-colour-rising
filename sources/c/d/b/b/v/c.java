package c.d.b.b.v;

import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextPaint f10247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f10248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f10249c;

    public c(b bVar, TextPaint textPaint, d dVar) {
        this.f10249c = bVar;
        this.f10247a = textPaint;
        this.f10248b = dVar;
    }

    @Override // c.d.b.b.v.d
    public void a(int i) {
        this.f10248b.a(i);
    }

    @Override // c.d.b.b.v.d
    public void b(Typeface typeface, boolean z) {
        this.f10249c.d(this.f10247a, typeface);
        this.f10248b.b(typeface, z);
    }
}
