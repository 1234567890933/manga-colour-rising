package c.d.b.a.e.a;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v4 extends e5 {
    public static final int j;
    public static final int k;
    public static final int l;
    public static final int m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<y4> f7853c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<l5> f7854d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7855e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    static {
        int iRgb = Color.rgb(12, 174, 206);
        j = iRgb;
        int iRgb2 = Color.rgb(204, 204, 204);
        k = iRgb2;
        l = iRgb2;
        m = iRgb;
    }

    public v4(String str, List<y4> list, Integer num, Integer num2, Integer num3, int i, int i2, boolean z) {
        this.f7852b = str;
        for (int i3 = 0; i3 < list.size(); i3++) {
            y4 y4Var = list.get(i3);
            this.f7853c.add(y4Var);
            this.f7854d.add(y4Var);
        }
        this.f7855e = num != null ? num.intValue() : l;
        this.f = num2 != null ? num2.intValue() : m;
        this.g = num3 != null ? num3.intValue() : 12;
        this.h = i;
        this.i = i2;
    }

    @Override // c.d.b.a.e.a.f5
    public final String a() {
        return this.f7852b;
    }

    @Override // c.d.b.a.e.a.f5
    public final List<l5> b() {
        return this.f7854d;
    }
}
