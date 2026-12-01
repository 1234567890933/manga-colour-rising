package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class lq1<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f5908a = new Object[14];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5909b = 0;

    public final lq1<K, V> a(K k, V v) {
        int i = this.f5909b + 1;
        int i2 = i + i;
        Object[] objArr = this.f5908a;
        int length = objArr.length;
        if (i2 > length) {
            this.f5908a = Arrays.copyOf(objArr, gq1.a(length, i2));
        }
        wh1.S(k, v);
        Object[] objArr2 = this.f5908a;
        int i3 = this.f5909b;
        int i4 = i3 + i3;
        objArr2[i4] = k;
        objArr2[i4 + 1] = v;
        this.f5909b = i3 + 1;
        return this;
    }

    public final mq1<K, V> b() {
        return yq1.d(this.f5909b, this.f5908a);
    }
}
