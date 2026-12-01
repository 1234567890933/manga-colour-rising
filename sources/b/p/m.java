package b.p;

import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes.dex */
public class m<T> extends LiveData<T> {
    @Override // androidx.lifecycle.LiveData
    public void g(T t) {
        LiveData.a("setValue");
        this.g++;
        this.f173e = t;
        c(null);
    }
}
