package c.d.b.b.t;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10222c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<b> f10224e;
    public c.d.b.b.v.b f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f10220a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.b.v.d f10221b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10223d = true;

    public class a extends c.d.b.b.v.d {
        public a() {
        }

        @Override // c.d.b.b.v.d
        public void a(int i) {
            j jVar = j.this;
            jVar.f10223d = true;
            b bVar = jVar.f10224e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // c.d.b.b.v.d
        public void b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            j jVar = j.this;
            jVar.f10223d = true;
            b bVar = jVar.f10224e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public j(b bVar) {
        this.f10224e = new WeakReference<>(null);
        this.f10224e = new WeakReference<>(bVar);
    }

    public float a(String str) {
        if (!this.f10223d) {
            return this.f10222c;
        }
        float fMeasureText = str == null ? 0.0f : this.f10220a.measureText((CharSequence) str, 0, str.length());
        this.f10222c = fMeasureText;
        this.f10223d = false;
        return fMeasureText;
    }

    public void b(c.d.b.b.v.b bVar, Context context) {
        if (this.f != bVar) {
            this.f = bVar;
            if (bVar != null) {
                TextPaint textPaint = this.f10220a;
                c.d.b.b.v.d dVar = this.f10221b;
                bVar.a();
                bVar.d(textPaint, bVar.n);
                bVar.b(context, new c.d.b.b.v.c(bVar, textPaint, dVar));
                b bVar2 = this.f10224e.get();
                if (bVar2 != null) {
                    this.f10220a.drawableState = bVar2.getState();
                }
                bVar.c(context, this.f10220a, this.f10221b);
                this.f10223d = true;
            }
            b bVar3 = this.f10224e.get();
            if (bVar3 != null) {
                bVar3.a();
                bVar3.onStateChange(bVar3.getState());
            }
        }
    }
}
