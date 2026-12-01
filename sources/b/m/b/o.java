package b.m.b;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class o implements b.a.d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1766a;

    public o(p pVar) {
        this.f1766a = pVar;
    }

    @Override // b.a.d.b
    public void a(Context context) {
        z<?> zVar = this.f1766a.i.f1829a;
        zVar.f1859e.b(zVar, zVar, null);
        Bundle bundleA = this.f1766a.f4e.f2095b.a("android:support:fragments");
        if (bundleA != null) {
            Parcelable parcelable = bundleA.getParcelable("android:support:fragments");
            z<?> zVar2 = this.f1766a.i.f1829a;
            if (!(zVar2 instanceof b.p.w)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            zVar2.f1859e.Z(parcelable);
        }
    }
}
