package c.d.b.a.a.v.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f3129a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Double> f3130b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Double> f3131c = new ArrayList();

    public final v a(String str, double d2, double d3) {
        int i = 0;
        while (i < this.f3129a.size()) {
            double dDoubleValue = this.f3131c.get(i).doubleValue();
            double dDoubleValue2 = this.f3130b.get(i).doubleValue();
            if (d2 < dDoubleValue || (dDoubleValue == d2 && d3 < dDoubleValue2)) {
                break;
            }
            i++;
        }
        this.f3129a.add(i, str);
        this.f3131c.add(i, Double.valueOf(d2));
        this.f3130b.add(i, Double.valueOf(d3));
        return this;
    }
}
