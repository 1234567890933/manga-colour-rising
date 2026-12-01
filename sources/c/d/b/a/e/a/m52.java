package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class m52 extends i32<String> implements RandomAccess, n52 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m52 f5988d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Object> f5989c;

    static {
        m52 m52Var = new m52(10);
        f5988d = m52Var;
        m52Var.f5119b = false;
    }

    public m52() {
        this(10);
    }

    public m52(int i) {
        this.f5989c = new ArrayList(i);
    }

    public m52(ArrayList<Object> arrayList) {
        this.f5989c = arrayList;
    }

    public static String j(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof x32) {
            x32 x32Var = (x32) obj;
            return x32Var.m() == 0 ? "" : x32Var.v(h52.f4926a);
        }
        Charset charset = h52.f4926a;
        return new String((byte[]) obj, h52.f4926a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        d();
        this.f5989c.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        d();
        if (collection instanceof n52) {
            collection = ((n52) collection).f();
        }
        boolean zAddAll = this.f5989c.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.f5989c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.n52
    public final void e(x32 x32Var) {
        d();
        this.f5989c.add(x32Var);
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.n52
    public final Object e0(int i) {
        return this.f5989c.get(i);
    }

    @Override // c.d.b.a.e.a.n52
    public final List<?> f() {
        return Collections.unmodifiableList(this.f5989c);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.f5989c.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof x32) {
            x32 x32Var = (x32) obj;
            String strV = x32Var.m() == 0 ? "" : x32Var.v(h52.f4926a);
            if (x32Var.w()) {
                this.f5989c.set(i, strV);
            }
            return strV;
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = h52.f4926a;
        String str = new String(bArr, h52.f4926a);
        if (v72.f7866a.a(0, bArr, 0, bArr.length) == 0) {
            this.f5989c.set(i, str);
        }
        return str;
    }

    @Override // c.d.b.a.e.a.f52
    public final /* bridge */ /* synthetic */ f52 h(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f5989c);
        return new m52((ArrayList<Object>) arrayList);
    }

    @Override // c.d.b.a.e.a.n52
    public final n52 i() {
        return this.f5119b ? new k72(this) : this;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        Object objRemove = this.f5989c.remove(i);
        ((AbstractList) this).modCount++;
        return j(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        d();
        return j(this.f5989c.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5989c.size();
    }
}
