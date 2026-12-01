package c.d.b.a.a.v.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f3132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double[] f3133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[] f3134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f3135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3136e;

    public /* synthetic */ w(v vVar) {
        int size = vVar.f3130b.size();
        this.f3132a = (String[]) vVar.f3129a.toArray(new String[size]);
        this.f3133b = a(vVar.f3130b);
        this.f3134c = a(vVar.f3131c);
        this.f3135d = new int[size];
        this.f3136e = 0;
    }

    public static final double[] a(List<Double> list) {
        int size = list.size();
        double[] dArr = new double[size];
        for (int i = 0; i < size; i++) {
            dArr[i] = list.get(i).doubleValue();
        }
        return dArr;
    }
}
