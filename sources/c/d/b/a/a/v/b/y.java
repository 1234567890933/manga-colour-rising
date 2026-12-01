package c.d.b.a.a.v.b;

import c.d.b.a.e.a.a6;
import c.d.b.a.e.a.e4;
import c.d.b.a.e.a.kr2;
import c.d.b.a.e.a.pm;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y extends c.d.b.a.e.a.s0 {
    public final Object n;
    public final a0<String> o;
    public final /* synthetic */ byte[] p;
    public final /* synthetic */ Map q;
    public final /* synthetic */ pm r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i, String str, a0 a0Var, e4 e4Var, byte[] bArr, Map map, pm pmVar) {
        super(i, str, e4Var);
        this.p = bArr;
        this.q = map;
        this.r = pmVar;
        this.n = new Object();
        this.o = a0Var;
    }

    @Override // c.d.b.a.e.a.s0
    public final Map<String, String> l() {
        Map<String, String> map = this.q;
        return map == null ? Collections.emptyMap() : map;
    }

    @Override // c.d.b.a.e.a.s0
    public final byte[] m() {
        byte[] bArr = this.p;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    @Override // c.d.b.a.e.a.s0
    public final a6 p(kr2 kr2Var) {
        String str;
        String str2;
        try {
            byte[] bArr = kr2Var.f5709b;
            Map<String, String> map = kr2Var.f5710c;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i = 1; i < strArrSplit.length; i++) {
                    String[] strArrSplit2 = strArrSplit[i].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(kr2Var.f5709b);
        }
        return new a6(str, b.v.c.l0(kr2Var));
    }

    @Override // c.d.b.a.e.a.s0
    public final void q(Object obj) {
        a0<String> a0Var;
        String str = (String) obj;
        this.r.c(str);
        synchronized (this.n) {
            a0Var = this.o;
        }
        a0Var.a(str);
    }
}
