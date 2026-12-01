package c.d.b.a.e.a;

import android.net.Uri;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class wh2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jf2[] f8158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yh2 f8159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public jf2 f8160c;

    public wh2(jf2[] jf2VarArr, yh2 yh2Var) {
        this.f8158a = jf2VarArr;
        this.f8159b = yh2Var;
    }

    public final jf2 a(if2 if2Var, Uri uri) throws si2 {
        jf2 jf2Var = this.f8160c;
        if (jf2Var != null) {
            return jf2Var;
        }
        int i = 0;
        for (jf2 jf2Var2 : this.f8158a) {
            try {
                if (jf2Var2.d(if2Var)) {
                    this.f8160c = jf2Var2;
                    if2Var.f5177e = 0;
                    break;
                }
                continue;
            } catch (EOFException unused) {
            } catch (Throwable th) {
                if2Var.f5177e = 0;
                throw th;
            }
            if2Var.f5177e = 0;
        }
        jf2 jf2Var3 = this.f8160c;
        if (jf2Var3 != null) {
            jf2Var3.c(this.f8159b);
            return this.f8160c;
        }
        jf2[] jf2VarArr = this.f8158a;
        int i2 = hk2.f5025a;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int length = jf2VarArr.length;
            if (i >= length) {
                String string = sb.toString();
                throw new si2(c.a.a.a.a.g(new StringBuilder(String.valueOf(string).length() + 58), "None of the available extractors (", string, ") could read the stream."), uri);
            }
            sb.append(jf2VarArr[i].getClass().getSimpleName());
            if (i < length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
