package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class z82 implements b82 {
    public static volatile eb2 u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MotionEvent f8711b;
    public double k;
    public double l;
    public double m;
    public float n;
    public float o;
    public float p;
    public float q;
    public DisplayMetrics t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList<MotionEvent> f8712c = new LinkedList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8713d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8714e = 0;
    public long f = 0;
    public long g = 0;
    public long h = 0;
    public long i = 0;
    public long j = 0;
    public boolean r = false;
    public boolean s = false;

    public z82(Context context) {
        try {
            if (((Boolean) ct2.j.f.a(w2.x1)).booleanValue()) {
                bp1.a();
            } else {
                hu0.e(u);
            }
            this.t = context.getResources().getDisplayMetrics();
        } catch (Throwable unused) {
        }
    }

    @Override // c.d.b.a.e.a.b82
    public final String a(Context context, String str, View view) {
        return b(context, str, view, null);
    }

    @Override // c.d.b.a.e.a.b82
    public abstract String b(Context context, String str, View view, Activity activity);

    public final void h() {
        this.h = 0L;
        this.f8713d = 0L;
        this.f8714e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.i = 0L;
        this.j = 0L;
        if (this.f8712c.size() > 0) {
            Iterator<MotionEvent> it = this.f8712c.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
            this.f8712c.clear();
        } else {
            MotionEvent motionEvent = this.f8711b;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
        this.f8711b = null;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:62:0x011d A[Catch: Exception -> 0x0151, TryCatch #3 {Exception -> 0x0151, blocks: (B:59:0x0110, B:62:0x011d, B:72:0x013c, B:73:0x014b), top: B:95:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0133  */
    /* JADX WARN: Code duplicated, block: B:70:0x0136  */
    /* JADX WARN: Code duplicated, block: B:71:0x0139  */
    /* JADX WARN: Code duplicated, block: B:73:0x014b A[Catch: Exception -> 0x0151, TRY_LEAVE, TryCatch #3 {Exception -> 0x0151, blocks: (B:59:0x0110, B:62:0x011d, B:72:0x013c, B:73:0x014b), top: B:95:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*  JADX ERROR: StackOverflowError in pass: MethodInvokeVisitor
        java.lang.StackOverflowError
        	at jadx.core.clsp.ClspGraph.getClsDetails(ClspGraph.java:76)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:128)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:114)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:120)
        */
    public final java.lang.String i(android.content.Context r23, java.lang.String r24, int r25, android.view.View r26, android.app.Activity r27, byte[] r28) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.z82.i(android.content.Context, java.lang.String, int, android.view.View, android.app.Activity, byte[]):java.lang.String");
    }
}
