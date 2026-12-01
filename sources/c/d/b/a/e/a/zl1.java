package c.d.b.a.e.a;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zl1 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager f8785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final im1 f8787d;

    public zl1(Handler handler, Context context, xl1 xl1Var, im1 im1Var) {
        super(handler);
        this.f8784a = context;
        this.f8785b = (AudioManager) context.getSystemService("audio");
        this.f8787d = im1Var;
    }

    public final float a() {
        int streamVolume = this.f8785b.getStreamVolume(3);
        int streamMaxVolume = this.f8785b.getStreamMaxVolume(3);
        if (streamMaxVolume <= 0 || streamVolume <= 0) {
            return 0.0f;
        }
        float f = streamVolume / streamMaxVolume;
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public final void b() {
        im1 im1Var = this.f8787d;
        float f = this.f8786c;
        im1Var.f5228a = f;
        if (im1Var.f5230c == null) {
            im1Var.f5230c = bm1.f3751c;
        }
        Iterator<ql1> it = im1Var.f5230c.b().iterator();
        while (it.hasNext()) {
            it.next().f6910d.f(f);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float fA = a();
        if (fA != this.f8786c) {
            this.f8786c = fA;
            b();
        }
    }
}
