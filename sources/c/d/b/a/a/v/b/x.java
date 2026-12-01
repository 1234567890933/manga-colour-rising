package c.d.b.a.a.v.b;

import c.d.b.a.e.a.e4;
import c.d.b.a.e.a.u8;

/* JADX INFO: loaded from: classes.dex */
public final class x implements e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f3140b;

    public x(String str, a0 a0Var) {
        this.f3139a = str;
        this.f3140b = a0Var;
    }

    @Override // c.d.b.a.e.a.e4
    public final void a(u8 u8Var) {
        String str = this.f3139a;
        String string = u8Var.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(string).length());
        sb.append("Failed to load URL: ");
        sb.append(str);
        sb.append("\n");
        sb.append(string);
        b.v.c.t1(sb.toString());
        this.f3140b.a(null);
    }
}
