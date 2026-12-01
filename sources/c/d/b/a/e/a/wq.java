package c.d.b.a.e.a;

import android.net.Uri;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wq extends qq implements vj2<jj2> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8218e;
    public final ro f;
    public boolean g;
    public final vq h;
    public final bq i;
    public ByteBuffer j;
    public boolean k;
    public final Object l;
    public final String m;
    public final int n;
    public boolean o;

    public wq(so soVar, ro roVar) {
        super(soVar);
        this.f = roVar;
        this.h = new vq();
        this.i = new bq();
        this.l = new Object();
        this.m = soVar.p();
        this.n = soVar.n();
    }

    public static final String r(String str) {
        String strValueOf = String.valueOf(im.b(str));
        return strValueOf.length() != 0 ? "cache:".concat(strValueOf) : new String("cache:");
    }

    @Override // c.d.b.a.e.a.vj2
    public final void e(jj2 jj2Var, lj2 lj2Var) {
        this.h.f8001a.add((nj2) jj2Var);
    }

    @Override // c.d.b.a.e.a.vj2
    public final /* bridge */ /* synthetic */ void h(jj2 jj2Var, int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.qq
    public final boolean i(String str) {
        String str2;
        this.f8218e = str;
        String strR = r(str);
        int i = 0;
        try {
            String str3 = this.f6932c;
            ro roVar = this.f;
            jj2 nj2Var = new nj2(str3, this, roVar.f7143d, roVar.f7144e);
            if (this.f.i) {
                nj2Var = new mp(this.f6931b, nj2Var, this.m, this.n, null, null);
            }
            nj2Var.a(new lj2(Uri.parse(str), null, 0L, 0L, -1L));
            so soVar = this.f6933d.get();
            if (soVar != null) {
                soVar.u(strR, this);
            }
            c.d.b.a.b.k.b bVar = c.d.b.a.a.v.u.B.j;
            long jA = bVar.a();
            o2<Long> o2Var = w2.r;
            ct2 ct2Var = ct2.j;
            long jLongValue = ((Long) ct2Var.f.a(o2Var)).longValue();
            long jLongValue2 = ((Long) ct2Var.f.a(w2.q)).longValue();
            this.j = ByteBuffer.allocate(this.f.f7142c);
            int i2 = 8192;
            byte[] bArr = new byte[8192];
            long j = jA;
            while (true) {
                try {
                    int iD = nj2Var.d(bArr, i, Math.min(this.j.remaining(), i2));
                    if (iD == -1) {
                        this.o = true;
                        im.f5220b.post(new oq(this, str, strR, (int) this.i.a(this.j)));
                        return true;
                    }
                    synchronized (this.l) {
                        if (!this.g) {
                            this.j.put(bArr, 0, iD);
                        }
                    }
                    if (this.j.remaining() <= 0) {
                        s();
                        return true;
                    }
                    try {
                        if (this.g) {
                            int iLimit = this.j.limit();
                            StringBuilder sb = new StringBuilder(35);
                            sb.append("Precache abort at ");
                            sb.append(iLimit);
                            sb.append(" bytes");
                            throw new IOException(sb.toString());
                        }
                        long jA2 = bVar.a();
                        if (jA2 - j >= jLongValue) {
                            s();
                            j = jA2;
                        }
                        if (jA2 - jA > 1000 * jLongValue2) {
                            StringBuilder sb2 = new StringBuilder(49);
                            sb2.append("Timeout exceeded. Limit: ");
                            sb2.append(jLongValue2);
                            sb2.append(" sec");
                            throw new IOException(sb2.toString());
                        }
                        i = 0;
                        i2 = 8192;
                        nj2Var = nj2Var;
                    } catch (Exception e2) {
                        e = e2;
                        str2 = bVar;
                    }
                } catch (Exception e3) {
                    e = e3;
                    str2 = "error";
                }
                String canonicalName = e.getClass().getCanonicalName();
                String message = e.getMessage();
                String strG = c.a.a.a.a.g(new StringBuilder(String.valueOf(canonicalName).length() + 1 + String.valueOf(message).length()), canonicalName, ":", message);
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(strG).length());
                sb3.append("Failed to preload url ");
                sb3.append(str);
                sb3.append(" Exception: ");
                sb3.append(strG);
                b.v.c.t1(sb3.toString());
                p(str, strR, str2, strG);
                return false;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    @Override // c.d.b.a.e.a.qq
    public final void o() {
        this.g = true;
    }

    public final void s() {
        vq vqVar = this.h;
        Iterator<nj2> it = vqVar.f8001a.iterator();
        while (it.hasNext()) {
            HttpURLConnection httpURLConnection = it.next().g;
            Map<String, List<String>> headerFields = httpURLConnection == null ? null : httpURLConnection.getHeaderFields();
            if (headerFields != null) {
                for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                    try {
                        if ("content-length".equalsIgnoreCase(entry.getKey())) {
                            vqVar.f8002b = Math.max(vqVar.f8002b, Long.parseLong(entry.getValue().get(0)));
                        }
                    } catch (RuntimeException unused) {
                    }
                }
                it.remove();
            }
        }
        int i = (int) vqVar.f8002b;
        int iA = (int) this.i.a(this.j);
        int iPosition = this.j.position();
        int iRound = Math.round((iPosition / i) * iA);
        boolean z = iRound > 0;
        int i2 = yp.u;
        int i3 = yp.v;
        String str = this.f8218e;
        im.f5220b.post(new mq(this, str, r(str), iPosition, i, iRound, iA, z, i2, i3));
    }
}
