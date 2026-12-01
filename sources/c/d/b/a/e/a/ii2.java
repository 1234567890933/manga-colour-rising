package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ii2 implements ei2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ei2[] f5199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<ei2> f5200c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public di2 f5202e;
    public xd2 f;
    public hi2 h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wd2 f5201d = new wd2();
    public int g = -1;

    public ii2(ei2... ei2VarArr) {
        this.f5199b = ei2VarArr;
        this.f5200c = new ArrayList<>(Arrays.asList(ei2VarArr));
    }

    @Override // c.d.b.a.e.a.ei2
    public final void a() throws hi2 {
        hi2 hi2Var = this.h;
        if (hi2Var != null) {
            throw hi2Var;
        }
        for (ei2 ei2Var : this.f5199b) {
            ei2Var.a();
        }
    }

    @Override // c.d.b.a.e.a.ei2
    public final void b(ci2 ci2Var) {
        fi2 fi2Var = (fi2) ci2Var;
        int i = 0;
        while (true) {
            ei2[] ei2VarArr = this.f5199b;
            if (i >= ei2VarArr.length) {
                return;
            }
            ei2VarArr[i].b(fi2Var.f4565b[i]);
            i++;
        }
    }

    @Override // c.d.b.a.e.a.ei2
    public final ci2 c(int i, mj2 mj2Var) {
        int length = this.f5199b.length;
        ci2[] ci2VarArr = new ci2[length];
        for (int i2 = 0; i2 < length; i2++) {
            ci2VarArr[i2] = this.f5199b[i2].c(i, mj2Var);
        }
        return new fi2(ci2VarArr);
    }

    @Override // c.d.b.a.e.a.ei2
    public final void d(gd2 gd2Var, boolean z, di2 di2Var) {
        this.f5202e = di2Var;
        int i = 0;
        while (true) {
            ei2[] ei2VarArr = this.f5199b;
            if (i >= ei2VarArr.length) {
                return;
            }
            ei2VarArr[i].d(gd2Var, false, new gi2(this, i));
            i++;
        }
    }

    @Override // c.d.b.a.e.a.ei2
    public final void e() {
        for (ei2 ei2Var : this.f5199b) {
            ei2Var.e();
        }
    }
}
