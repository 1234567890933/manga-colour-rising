package c.d.b.a.b.i;

import androidx.annotation.RecentlyNonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f3321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3322b;

    public i(Object obj) {
        Objects.requireNonNull(obj, "null reference");
        this.f3322b = obj;
        this.f3321a = new ArrayList();
    }

    @RecentlyNonNull
    public i a(@RecentlyNonNull String str, Object obj) {
        List<String> list = this.f3321a;
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(str.length() + 1 + strValueOf.length());
        sb.append(str);
        sb.append("=");
        sb.append(strValueOf);
        list.add(sb.toString());
        return this;
    }

    @RecentlyNonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(this.f3322b.getClass().getSimpleName());
        sb.append('{');
        int size = this.f3321a.size();
        for (int i = 0; i < size; i++) {
            sb.append(this.f3321a.get(i));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
