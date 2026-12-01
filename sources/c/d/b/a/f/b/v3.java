package c.d.b.a.f.b;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;

/* JADX INFO: loaded from: classes.dex */
public final class v3 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9775e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ s3 g;

    public v3(s3 s3Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.g = s3Var;
        this.f9772b = i;
        this.f9773c = str;
        this.f9774d = obj;
        this.f9775e = obj2;
        this.f = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences.Editor editorEdit;
        s3 s3Var;
        char c2;
        f4 f4VarJ = this.g.f9757a.j();
        if (!f4VarJ.i()) {
            this.g.v(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        s3 s3Var2 = this.g;
        if (s3Var2.f9714c == 0) {
            c cVar = s3Var2.f9757a.g;
            if (cVar.f9323d == null) {
                synchronized (cVar) {
                    if (cVar.f9323d == null) {
                        ApplicationInfo applicationInfo = cVar.f9757a.f9794a.getApplicationInfo();
                        String strA = c.d.b.a.b.k.f.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            cVar.f9323d = Boolean.valueOf(str != null && str.equals(strA));
                        }
                        if (cVar.f9323d == null) {
                            cVar.f9323d = Boolean.TRUE;
                            cVar.l().f.a("My process not in the list of running processes");
                        }
                    }
                }
            }
            if (cVar.f9323d.booleanValue()) {
                s3Var = this.g;
                c2 = 'C';
            } else {
                s3Var = this.g;
                c2 = 'c';
            }
            s3Var.f9714c = c2;
        }
        s3 s3Var3 = this.g;
        if (s3Var3.f9715d < 0) {
            s3Var3.f9715d = 33025L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.f9772b);
        s3 s3Var4 = this.g;
        char c3 = s3Var4.f9714c;
        long j = s3Var4.f9715d;
        String strU = s3.u(true, this.f9773c, this.f9774d, this.f9775e, this.f);
        StringBuilder sb = new StringBuilder(String.valueOf(strU).length() + 24);
        sb.append("2");
        sb.append(cCharAt);
        sb.append(c3);
        sb.append(j);
        sb.append(":");
        sb.append(strU);
        String string = sb.toString();
        if (string.length() > 1024) {
            string = this.f9773c.substring(0, 1024);
        }
        m4 m4Var = f4VarJ.f9400d;
        m4Var.f9588e.b();
        if (m4Var.f9588e.w().getLong(m4Var.f9584a, 0L) == 0) {
            m4Var.a();
        }
        if (string == null) {
            string = "";
        }
        long j2 = m4Var.f9588e.w().getLong(m4Var.f9585b, 0L);
        if (j2 <= 0) {
            editorEdit = m4Var.f9588e.w().edit();
            editorEdit.putString(m4Var.f9586c, string);
            editorEdit.putLong(m4Var.f9585b, 1L);
        } else {
            long j3 = j2 + 1;
            boolean z = (m4Var.f9588e.f().v0().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j3;
            editorEdit = m4Var.f9588e.w().edit();
            if (z) {
                editorEdit.putString(m4Var.f9586c, string);
            }
            editorEdit.putLong(m4Var.f9585b, j3);
        }
        editorEdit.apply();
    }
}
