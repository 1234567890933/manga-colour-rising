package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class u92<T> implements q92<Set<T>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f7646c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<w92<T>> f7647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<w92<Collection<T>>> f7648b;

    static {
        r92.b(Collections.emptySet());
    }

    public /* synthetic */ u92(List list, List list2) {
        this.f7647a = list;
        this.f7648b = list2;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Set<T> a() {
        int size = this.f7647a.size();
        ArrayList arrayList = new ArrayList(this.f7648b.size());
        int size2 = this.f7648b.size();
        for (int i = 0; i < size2; i++) {
            Collection<T> collectionA = this.f7648b.get(i).a();
            size += collectionA.size();
            arrayList.add(collectionA);
        }
        HashSet hashSet = new HashSet(wh1.X0(size));
        int size3 = this.f7647a.size();
        for (int i2 = 0; i2 < size3; i2++) {
            T tA = this.f7647a.get(i2).a();
            Objects.requireNonNull(tA);
            hashSet.add(tA);
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            for (Object obj : (Collection) arrayList.get(i3)) {
                Objects.requireNonNull(obj);
                hashSet.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
