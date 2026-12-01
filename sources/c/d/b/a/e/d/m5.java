package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class m5 extends o3<String> implements l5, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m5 f9062d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Object> f9063c;

    static {
        m5 m5Var = new m5(10);
        f9062d = m5Var;
        m5Var.f9088b = false;
    }

    public m5(int i) {
        this.f9063c = new ArrayList(i);
    }

    public m5(ArrayList<Object> arrayList) {
        this.f9063c = arrayList;
    }

    public static String g(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof t3)) {
            Charset charset = w4.f9221a;
            return new String((byte[]) obj, w4.f9221a);
        }
        t3 t3Var = (t3) obj;
        Objects.requireNonNull(t3Var);
        return t3Var.g() == 0 ? "" : t3Var.o(w4.f9221a);
    }

    @Override // c.d.b.a.e.d.l5
    public final List<?> a() {
        return Collections.unmodifiableList(this.f9063c);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        d();
        this.f9063c.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        d();
        if (collection instanceof l5) {
            collection = ((l5) collection).a();
        }
        boolean zAddAll = this.f9063c.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // c.d.b.a.e.d.b5
    public final /* synthetic */ b5 b(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f9063c);
        return new m5((ArrayList<Object>) arrayList);
    }

    @Override // c.d.b.a.e.d.l5
    public final Object c(int i) {
        return this.f9063c.get(i);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.f9063c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object obj = this.f9063c.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof t3) {
            t3 t3Var = (t3) obj;
            Objects.requireNonNull(t3Var);
            String strO = t3Var.g() == 0 ? "" : t3Var.o(w4.f9221a);
            if (t3Var.t()) {
                this.f9063c.set(i, strO);
            }
            return strO;
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = w4.f9221a;
        String str = new String(bArr, w4.f9221a);
        if (m7.f9066a.a(0, bArr, 0, bArr.length) == 0) {
            this.f9063c.set(i, str);
        }
        return str;
    }

    @Override // c.d.b.a.e.d.l5
    public final l5 l() {
        return this.f9088b ? new g7(this) : this;
    }

    @Override // c.d.b.a.e.d.l5
    public final void n(t3 t3Var) {
        d();
        this.f9063c.add(t3Var);
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        d();
        Object objRemove = this.f9063c.remove(i);
        ((AbstractList) this).modCount++;
        return g(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        d();
        return g(this.f9063c.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9063c.size();
    }
}
