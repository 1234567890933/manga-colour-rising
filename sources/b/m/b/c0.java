package b.m.b;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcher.LifecycleOnBackPressedCancellable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ArrayList<b.m.b.a> F;
    public ArrayList<Boolean> G;
    public ArrayList<b.m.b.m> H;
    public ArrayList<n> I;
    public f0 J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1669b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<b.m.b.a> f1671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<b.m.b.m> f1672e;
    public OnBackPressedDispatcher g;
    public z<?> q;
    public v r;
    public b.m.b.m s;
    public b.m.b.m t;
    public b.a.e.c<Intent> w;
    public b.a.e.c<Object> x;
    public b.a.e.c<String[]> y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<l> f1668a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f1670c = new j0();
    public final a0 f = new a0(this);
    public final b.a.b h = new c(false);
    public final AtomicInteger i = new AtomicInteger();
    public final Map<String, Bundle> j = Collections.synchronizedMap(new HashMap());
    public final Map<String, Object> k = Collections.synchronizedMap(new HashMap());
    public Map<b.m.b.m, HashSet<b.i.f.a>> l = Collections.synchronizedMap(new HashMap());
    public final r0.a m = new d();
    public final b0 n = new b0(this);
    public final CopyOnWriteArrayList<g0> o = new CopyOnWriteArrayList<>();
    public int p = -1;
    public y u = new e();
    public z0 v = new f(this);
    public ArrayDeque<k> z = new ArrayDeque<>();
    public Runnable K = new g();

    public class a implements b.a.e.b<b.a.e.a> {
        public a() {
        }

        @Override // b.a.e.b
        public void a(b.a.e.a aVar) {
            StringBuilder sb;
            b.a.e.a aVar2 = aVar;
            k kVarPollFirst = c0.this.z.pollFirst();
            if (kVarPollFirst == null) {
                sb = new StringBuilder();
                sb.append("No IntentSenders were started for ");
                sb.append(this);
            } else {
                String str = kVarPollFirst.f1681b;
                int i = kVarPollFirst.f1682c;
                b.m.b.m mVarE = c0.this.f1670c.e(str);
                if (mVarE != null) {
                    mVarE.H(i, aVar2.f373b, aVar2.f374c);
                    return;
                } else {
                    sb = new StringBuilder();
                    sb.append("Intent Sender result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    public class b implements b.a.e.b<Map<String, Boolean>> {
        public b() {
        }

        @Override // b.a.e.b
        @SuppressLint({"SyntheticAccessor"})
        public void a(Map<String, Boolean> map) {
            String strD;
            Map<String, Boolean> map2 = map;
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            k kVarPollFirst = c0.this.z.pollFirst();
            if (kVarPollFirst == null) {
                strD = "No permissions were requested for " + this;
            } else {
                String str = kVarPollFirst.f1681b;
                b.m.b.m mVarE = c0.this.f1670c.e(str);
                if (mVarE != null) {
                    mVarE.b0();
                    return;
                }
                strD = c.a.a.a.a.d("Permission request result delivered for unknown Fragment ", str);
            }
            Log.w("FragmentManager", strD);
        }
    }

    public class c extends b.a.b {
        public c(boolean z) {
            super(z);
        }

        @Override // b.a.b
        public void a() {
            c0 c0Var = c0.this;
            c0Var.C(true);
            if (c0Var.h.f369a) {
                c0Var.V();
            } else {
                c0Var.g.a();
            }
        }
    }

    public class d implements r0.a {
        public d() {
        }

        public void a(b.m.b.m mVar, b.i.f.a aVar) {
            boolean z;
            synchronized (aVar) {
                z = aVar.f1425a;
            }
            if (z) {
                return;
            }
            c0 c0Var = c0.this;
            HashSet<b.i.f.a> hashSet = c0Var.l.get(mVar);
            if (hashSet != null && hashSet.remove(aVar) && hashSet.isEmpty()) {
                c0Var.l.remove(mVar);
                if (mVar.f1751b < 5) {
                    c0Var.i(mVar);
                    c0Var.T(mVar, c0Var.p);
                }
            }
        }

        public void b(b.m.b.m mVar, b.i.f.a aVar) {
            c0 c0Var = c0.this;
            if (c0Var.l.get(mVar) == null) {
                c0Var.l.put(mVar, new HashSet<>());
            }
            c0Var.l.get(mVar).add(aVar);
        }
    }

    public class e extends y {
        public e() {
        }

        @Override // b.m.b.y
        public b.m.b.m a(ClassLoader classLoader, String str) {
            z<?> zVar = c0.this.q;
            Context context = zVar.f1857c;
            Objects.requireNonNull(zVar);
            Object obj = b.m.b.m.T;
            try {
                return y.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e2) {
                throw new b.m.b.m.c(c.a.a.a.a.e("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
            } catch (InstantiationException e3) {
                throw new b.m.b.m.c(c.a.a.a.a.e("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
            } catch (NoSuchMethodException e4) {
                throw new b.m.b.m.c(c.a.a.a.a.e("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e4);
            } catch (InvocationTargetException e5) {
                throw new b.m.b.m.c(c.a.a.a.a.e("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e5);
            }
        }
    }

    public class f implements z0 {
        public f(c0 c0Var) {
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.C(true);
        }
    }

    public class h implements g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b.m.b.m f1679b;

        public h(c0 c0Var, b.m.b.m mVar) {
            this.f1679b = mVar;
        }

        @Override // b.m.b.g0
        public void c(c0 c0Var, b.m.b.m mVar) {
            this.f1679b.K();
        }
    }

    public class i implements b.a.e.b<b.a.e.a> {
        public i() {
        }

        @Override // b.a.e.b
        public void a(b.a.e.a aVar) {
            StringBuilder sb;
            b.a.e.a aVar2 = aVar;
            k kVarPollFirst = c0.this.z.pollFirst();
            if (kVarPollFirst == null) {
                sb = new StringBuilder();
                sb.append("No Activities were started for result for ");
                sb.append(this);
            } else {
                String str = kVarPollFirst.f1681b;
                int i = kVarPollFirst.f1682c;
                b.m.b.m mVarE = c0.this.f1670c.e(str);
                if (mVarE != null) {
                    mVarE.H(i, aVar2.f373b, aVar2.f374c);
                    return;
                } else {
                    sb = new StringBuilder();
                    sb.append("Activity result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    public static class j extends b.a.e.f.a<Object, b.a.e.a> {
        @Override // b.a.e.f.a
        public b.a.e.a a(int i, Intent intent) {
            return new b.a.e.a(i, intent);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f1681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1682c;

        public class a implements Parcelable.Creator<k> {
            @Override // android.os.Parcelable.Creator
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public k[] newArray(int i) {
                return new k[i];
            }
        }

        public k(Parcel parcel) {
            this.f1681b = parcel.readString();
            this.f1682c = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f1681b);
            parcel.writeInt(this.f1682c);
        }
    }

    public interface l {
        boolean a(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class m implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1684b;

        public m(String str, int i, int i2) {
            this.f1683a = i;
            this.f1684b = i2;
        }

        @Override // b.m.b.c0.l
        public boolean a(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2) {
            b.m.b.m mVar = c0.this.t;
            if (mVar == null || this.f1683a >= 0 || !mVar.i().V()) {
                return c0.this.W(arrayList, arrayList2, null, this.f1683a, this.f1684b);
            }
            return false;
        }
    }

    public static class n implements b.m.b.m.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f1686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.m.b.a f1687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1688c;

        public void a() {
            boolean z = this.f1688c > 0;
            for (b.m.b.m mVar : this.f1687b.p.f1670c.i()) {
                mVar.u0(null);
                if (z && mVar.E()) {
                    mVar.x0();
                }
            }
            b.m.b.a aVar = this.f1687b;
            aVar.p.g(aVar, this.f1686a, !z, true);
        }
    }

    public static boolean N(int i2) {
        return Log.isLoggable("FragmentManager", i2);
    }

    public void A(l lVar, boolean z) {
        if (!z) {
            if (this.q == null) {
                if (!this.D) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (R()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1668a) {
            if (this.q == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f1668a.add(lVar);
                b0();
            }
        }
    }

    public final void B(boolean z) {
        if (this.f1669b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.q == null) {
            if (!this.D) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.q.f1858d.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && R()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.F == null) {
            this.F = new ArrayList<>();
            this.G = new ArrayList<>();
        }
        this.f1669b = true;
        try {
            F(null, null);
        } finally {
            this.f1669b = false;
        }
    }

    public boolean C(boolean z) {
        boolean zA;
        B(z);
        boolean z2 = false;
        while (true) {
            ArrayList<b.m.b.a> arrayList = this.F;
            ArrayList<Boolean> arrayList2 = this.G;
            synchronized (this.f1668a) {
                if (this.f1668a.isEmpty()) {
                    zA = false;
                } else {
                    int size = this.f1668a.size();
                    zA = false;
                    for (int i2 = 0; i2 < size; i2++) {
                        zA |= this.f1668a.get(i2).a(arrayList, arrayList2);
                    }
                    this.f1668a.clear();
                    this.q.f1858d.removeCallbacks(this.K);
                }
            }
            if (!zA) {
                i0();
                x();
                this.f1670c.b();
                return z2;
            }
            this.f1669b = true;
            try {
                Y(this.F, this.G);
                e();
                z2 = true;
            } catch (Throwable th) {
                e();
                throw th;
            }
        }
    }

    public void D(l lVar, boolean z) {
        if (z && (this.q == null || this.D)) {
            return;
        }
        B(z);
        ((b.m.b.a) lVar).a(this.F, this.G);
        this.f1669b = true;
        try {
            Y(this.F, this.G);
            e();
            i0();
            x();
            this.f1670c.b();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x014f  */
    public final void E(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ViewGroup viewGroup;
        int i4;
        boolean z = arrayList.get(i2).o;
        ArrayList<b.m.b.m> arrayList3 = this.H;
        if (arrayList3 == null) {
            this.H = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.H.addAll(this.f1670c.i());
        b.m.b.m mVar = this.t;
        int i5 = i2;
        boolean z2 = false;
        while (true) {
            int i6 = 1;
            if (i5 >= i3) {
                this.H.clear();
                if (!z && this.p >= 1) {
                    for (int i7 = i2; i7 < i3; i7++) {
                        Iterator<k0.a> it = arrayList.get(i7).f1732a.iterator();
                        while (it.hasNext()) {
                            b.m.b.m mVar2 = it.next().f1738b;
                            if (mVar2 != null && mVar2.s != null) {
                                this.f1670c.j(h(mVar2));
                            }
                        }
                    }
                }
                int i8 = i2;
                while (i8 < i3) {
                    b.m.b.a aVar = arrayList.get(i8);
                    if (arrayList2.get(i8).booleanValue()) {
                        aVar.f(-1);
                        aVar.j(i8 == i3 + (-1));
                    } else {
                        aVar.f(1);
                        aVar.i();
                    }
                    i8++;
                }
                boolean zBooleanValue = arrayList2.get(i3 - 1).booleanValue();
                for (int i9 = i2; i9 < i3; i9++) {
                    b.m.b.a aVar2 = arrayList.get(i9);
                    if (zBooleanValue) {
                        for (int size = aVar2.f1732a.size() - 1; size >= 0; size--) {
                            b.m.b.m mVar3 = aVar2.f1732a.get(size).f1738b;
                            if (mVar3 != null) {
                                h(mVar3).k();
                            }
                        }
                    } else {
                        Iterator<k0.a> it2 = aVar2.f1732a.iterator();
                        while (it2.hasNext()) {
                            b.m.b.m mVar4 = it2.next().f1738b;
                            if (mVar4 != null) {
                                h(mVar4).k();
                            }
                        }
                    }
                }
                S(this.p, true);
                HashSet<y0> hashSet = new HashSet();
                for (int i10 = i2; i10 < i3; i10++) {
                    Iterator<k0.a> it3 = arrayList.get(i10).f1732a.iterator();
                    while (it3.hasNext()) {
                        b.m.b.m mVar5 = it3.next().f1738b;
                        if (mVar5 != null && (viewGroup = mVar5.E) != null) {
                            hashSet.add(y0.g(viewGroup, L()));
                        }
                    }
                }
                for (y0 y0Var : hashSet) {
                    y0Var.f1836d = zBooleanValue;
                    y0Var.h();
                    y0Var.c();
                }
                for (int i11 = i2; i11 < i3; i11++) {
                    b.m.b.a aVar3 = arrayList.get(i11);
                    if (arrayList2.get(i11).booleanValue() && aVar3.r >= 0) {
                        aVar3.r = -1;
                    }
                    Objects.requireNonNull(aVar3);
                }
                return;
            }
            b.m.b.a aVar4 = arrayList.get(i5);
            int i12 = 3;
            if (arrayList2.get(i5).booleanValue()) {
                int i13 = 1;
                ArrayList<b.m.b.m> arrayList4 = this.H;
                int size2 = aVar4.f1732a.size() - 1;
                while (size2 >= 0) {
                    k0.a aVar5 = aVar4.f1732a.get(size2);
                    int i14 = aVar5.f1737a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 6:
                                    arrayList4.add(aVar5.f1738b);
                                    break;
                                case 8:
                                    mVar = null;
                                    break;
                                case 9:
                                    mVar = aVar5.f1738b;
                                    break;
                                case 10:
                                    aVar5.h = aVar5.g;
                                    break;
                            }
                        } else {
                            arrayList4.add(aVar5.f1738b);
                        }
                        size2--;
                        i13 = 1;
                    }
                    arrayList4.remove(aVar5.f1738b);
                    size2--;
                    i13 = 1;
                }
            } else {
                ArrayList<b.m.b.m> arrayList5 = this.H;
                int i15 = 0;
                while (i15 < aVar4.f1732a.size()) {
                    k0.a aVar6 = aVar4.f1732a.get(i15);
                    int i16 = aVar6.f1737a;
                    if (i16 != i6) {
                        if (i16 != 2) {
                            if (i16 == i12 || i16 == 6) {
                                arrayList5.remove(aVar6.f1738b);
                                b.m.b.m mVar6 = aVar6.f1738b;
                                if (mVar6 == mVar) {
                                    aVar4.f1732a.add(i15, new k0.a(9, mVar6));
                                    i15++;
                                    i4 = 1;
                                    mVar = null;
                                }
                            } else if (i16 == 7) {
                                i4 = 1;
                            } else if (i16 == 8) {
                                aVar4.f1732a.add(i15, new k0.a(9, mVar));
                                i15++;
                                mVar = aVar6.f1738b;
                            }
                            i4 = 1;
                        } else {
                            b.m.b.m mVar7 = aVar6.f1738b;
                            int i17 = mVar7.x;
                            int size3 = arrayList5.size() - 1;
                            boolean z3 = false;
                            while (size3 >= 0) {
                                b.m.b.m mVar8 = arrayList5.get(size3);
                                if (mVar8.x != i17) {
                                    i17 = i17;
                                } else if (mVar8 == mVar7) {
                                    i17 = i17;
                                    z3 = true;
                                } else {
                                    if (mVar8 == mVar) {
                                        aVar4.f1732a.add(i15, new k0.a(9, mVar8));
                                        i15++;
                                        mVar = null;
                                    }
                                    k0.a aVar7 = new k0.a(3, mVar8);
                                    aVar7.f1739c = aVar6.f1739c;
                                    aVar7.f1741e = aVar6.f1741e;
                                    aVar7.f1740d = aVar6.f1740d;
                                    aVar7.f = aVar6.f;
                                    aVar4.f1732a.add(i15, aVar7);
                                    arrayList5.remove(mVar8);
                                    i15++;
                                }
                                size3--;
                                i17 = i17;
                            }
                            if (z3) {
                                aVar4.f1732a.remove(i15);
                                i15--;
                                i4 = 1;
                            } else {
                                i4 = 1;
                                aVar6.f1737a = 1;
                                arrayList5.add(mVar7);
                            }
                        }
                        i15 += i4;
                        i6 = i4;
                        i12 = 3;
                    } else {
                        i4 = i6;
                    }
                    arrayList5.add(aVar6.f1738b);
                    i15 += i4;
                    i6 = i4;
                    i12 = 3;
                }
            }
            z2 = z2 || aVar4.g;
            i5++;
        }
    }

    public final void F(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<n> arrayList3 = this.I;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            n nVar = this.I.get(i2);
            if (arrayList == null || nVar.f1686a || (iIndexOf2 = arrayList.indexOf(nVar.f1687b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf2).booleanValue()) {
                if ((nVar.f1688c == 0) || (arrayList != null && nVar.f1687b.l(arrayList, 0, arrayList.size()))) {
                    this.I.remove(i2);
                    i2--;
                    size--;
                    if (arrayList == null || nVar.f1686a || (iIndexOf = arrayList.indexOf(nVar.f1687b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf).booleanValue()) {
                        nVar.a();
                    }
                }
                i2++;
            } else {
                this.I.remove(i2);
                i2--;
                size--;
            }
            b.m.b.a aVar = nVar.f1687b;
            aVar.p.g(aVar, nVar.f1686a, false, false);
            i2++;
        }
    }

    public b.m.b.m G(String str) {
        return this.f1670c.d(str);
    }

    public b.m.b.m H(int i2) {
        j0 j0Var = this.f1670c;
        int size = j0Var.f1728a.size();
        while (true) {
            size--;
            if (size < 0) {
                for (i0 i0Var : j0Var.f1729b.values()) {
                    if (i0Var != null) {
                        b.m.b.m mVar = i0Var.f1723c;
                        if (mVar.w == i2) {
                            return mVar;
                        }
                    }
                }
                return null;
            }
            b.m.b.m mVar2 = j0Var.f1728a.get(size);
            if (mVar2 != null && mVar2.w == i2) {
                return mVar2;
            }
        }
    }

    public b.m.b.m I(String str) {
        j0 j0Var = this.f1670c;
        Objects.requireNonNull(j0Var);
        int size = j0Var.f1728a.size();
        while (true) {
            size--;
            if (size < 0) {
                for (i0 i0Var : j0Var.f1729b.values()) {
                    if (i0Var != null) {
                        b.m.b.m mVar = i0Var.f1723c;
                        if (str.equals(mVar.y)) {
                            return mVar;
                        }
                    }
                }
                return null;
            }
            b.m.b.m mVar2 = j0Var.f1728a.get(size);
            if (mVar2 != null && str.equals(mVar2.y)) {
                return mVar2;
            }
        }
    }

    public final ViewGroup J(b.m.b.m mVar) {
        ViewGroup viewGroup = mVar.E;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (mVar.x > 0 && this.r.f()) {
            View viewE = this.r.e(mVar.x);
            if (viewE instanceof ViewGroup) {
                return (ViewGroup) viewE;
            }
        }
        return null;
    }

    public y K() {
        b.m.b.m mVar = this.s;
        return mVar != null ? mVar.s.K() : this.u;
    }

    public z0 L() {
        b.m.b.m mVar = this.s;
        return mVar != null ? mVar.s.L() : this.v;
    }

    public void M(b.m.b.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "hide: " + mVar);
        }
        if (mVar.z) {
            return;
        }
        mVar.z = true;
        mVar.J = true ^ mVar.J;
        f0(mVar);
    }

    public final boolean O(b.m.b.m mVar) {
        c0 c0Var = mVar.u;
        boolean zO = false;
        for (b.m.b.m mVar2 : (ArrayList) c0Var.f1670c.g()) {
            if (mVar2 != null) {
                zO = c0Var.O(mVar2);
            }
            if (zO) {
                return true;
            }
        }
        return false;
    }

    public boolean P(b.m.b.m mVar) {
        c0 c0Var;
        if (mVar == null) {
            return true;
        }
        return mVar.C && ((c0Var = mVar.s) == null || c0Var.P(mVar.v));
    }

    public boolean Q(b.m.b.m mVar) {
        if (mVar == null) {
            return true;
        }
        c0 c0Var = mVar.s;
        return mVar.equals(c0Var.t) && Q(c0Var.s);
    }

    public boolean R() {
        return this.B || this.C;
    }

    public void S(int i2, boolean z) {
        z<?> zVar;
        if (this.q == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i2 != this.p) {
            this.p = i2;
            j0 j0Var = this.f1670c;
            Iterator<b.m.b.m> it = j0Var.f1728a.iterator();
            while (it.hasNext()) {
                i0 i0Var = j0Var.f1729b.get(it.next().f);
                if (i0Var != null) {
                    i0Var.k();
                }
            }
            Iterator<i0> it2 = j0Var.f1729b.values().iterator();
            while (true) {
                boolean z2 = false;
                if (!it2.hasNext()) {
                    break;
                }
                i0 next = it2.next();
                if (next != null) {
                    next.k();
                    b.m.b.m mVar = next.f1723c;
                    if (mVar.m && !mVar.D()) {
                        z2 = true;
                    }
                    if (z2) {
                        j0Var.k(next);
                    }
                }
            }
            h0();
            if (this.A && (zVar = this.q) != null && this.p == 7) {
                zVar.l();
                this.A = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:102:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a8  */
    public void T(b.m.b.m mVar, int i2) {
        int i3;
        int i4;
        ViewGroup viewGroup;
        i0 i0VarH = this.f1670c.h(mVar.f);
        if (i0VarH == null) {
            i0VarH = new i0(this.n, this.f1670c, mVar);
            i0VarH.f1725e = 1;
        }
        i0 i0Var = i0VarH;
        int iMin = Math.min((mVar.n && mVar.o && mVar.f1751b == 2) ? Math.max(i2, 2) : i2, i0Var.d());
        int i5 = mVar.f1751b;
        if (i5 <= iMin) {
            if (i5 < iMin && !this.l.isEmpty()) {
                d(mVar);
            }
            int i6 = mVar.f1751b;
            if (i6 != -1) {
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 4) {
                                if (i6 == 5) {
                                }
                            }
                            if (iMin > 5) {
                                i0Var.n();
                            }
                        }
                        if (iMin > 4) {
                            i0Var.p();
                        }
                        if (iMin > 5) {
                            i0Var.n();
                        }
                    }
                    if (iMin > 2) {
                        i0Var.a();
                    }
                    if (iMin > 4) {
                        i0Var.p();
                    }
                    if (iMin > 5) {
                        i0Var.n();
                    }
                }
                if (iMin > -1) {
                    i0Var.j();
                }
                if (iMin > 1) {
                    i0Var.f();
                }
                if (iMin > 2) {
                    i0Var.a();
                }
                if (iMin > 4) {
                    i0Var.p();
                }
                if (iMin > 5) {
                    i0Var.n();
                }
            } else if (iMin > -1) {
                i0Var.c();
            }
            if (iMin > 0) {
                i0Var.e();
            }
            if (iMin > -1) {
                i0Var.j();
            }
            if (iMin > 1) {
                i0Var.f();
            }
            if (iMin > 2) {
                i0Var.a();
            }
            if (iMin > 4) {
                i0Var.p();
            }
            if (iMin > 5) {
                i0Var.n();
            }
        } else if (i5 > iMin) {
            if (i5 == 0) {
                i3 = iMin;
                if (i3 < 0) {
                    i0Var.i();
                }
                iMin = i3;
            } else if (i5 == 1) {
                i4 = 1;
                if (iMin >= i4) {
                    i3 = iMin;
                } else if (this.l.get(mVar) != null) {
                    i3 = i4;
                } else {
                    i0Var.g();
                    i3 = iMin;
                }
                if (i3 < 0) {
                    i0Var.i();
                }
                iMin = i3;
            } else {
                if (i5 != 2) {
                    if (i5 != 4) {
                        if (i5 != 5) {
                            if (i5 == 7) {
                                if (iMin < 7) {
                                    i0Var.l();
                                }
                            }
                        }
                        if (iMin < 5) {
                            i0Var.q();
                        }
                    }
                    if (iMin < 4) {
                        if (N(3)) {
                            Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + mVar);
                        }
                        if (mVar.F != null && this.q.k(mVar) && mVar.f1753d == null) {
                            i0Var.o();
                        }
                    }
                }
                if (iMin < 2) {
                    t tVarC = null;
                    View view = mVar.F;
                    if (view != null && (viewGroup = mVar.E) != null) {
                        viewGroup.endViewTransition(view);
                        mVar.F.clearAnimation();
                        if (!mVar.F()) {
                            if (this.p > -1 && !this.D && mVar.F.getVisibility() == 0 && mVar.K >= 0.0f) {
                                tVarC = b.i.b.e.C(this.q.f1857c, mVar, false, mVar.u());
                            }
                            mVar.K = 0.0f;
                            ViewGroup viewGroup2 = mVar.E;
                            View view2 = mVar.F;
                            if (tVarC != null) {
                                r0.a aVar = this.m;
                                viewGroup2.startViewTransition(view2);
                                b.i.f.a aVar2 = new b.i.f.a();
                                aVar2.b(new q(mVar));
                                d dVar = (d) aVar;
                                dVar.b(mVar, aVar2);
                                if (tVarC.f1808a != null) {
                                    u uVar = new u(tVarC.f1808a, viewGroup2, view2);
                                    mVar.o0(mVar.F);
                                    uVar.setAnimationListener(new r(viewGroup2, mVar, dVar, aVar2));
                                    mVar.F.startAnimation(uVar);
                                } else {
                                    Animator animator = tVarC.f1809b;
                                    mVar.q0(animator);
                                    animator.addListener(new s(viewGroup2, view2, mVar, dVar, aVar2));
                                    animator.setTarget(mVar.F);
                                    animator.start();
                                }
                            }
                            viewGroup2.removeView(view2);
                            if (N(2)) {
                                Log.v("FragmentManager", "Removing view " + view2 + " for fragment " + mVar + " from container " + viewGroup2);
                            }
                            if (viewGroup2 != mVar.E) {
                                return;
                            }
                        }
                    }
                    if (this.l.get(mVar) == null) {
                        i0Var.h();
                    }
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                if (iMin >= i4) {
                    i3 = iMin;
                } else if (this.l.get(mVar) != null) {
                    i3 = i4;
                } else {
                    i0Var.g();
                    i3 = iMin;
                }
                if (i3 < 0) {
                    i0Var.i();
                }
                iMin = i3;
            }
        }
        if (mVar.f1751b != iMin) {
            if (N(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + mVar + " not updated inline; expected state " + iMin + " found " + mVar.f1751b);
            }
            mVar.f1751b = iMin;
        }
    }

    public void U() {
        if (this.q == null) {
            return;
        }
        this.B = false;
        this.C = false;
        this.J.g = false;
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null) {
                mVar.u.U();
            }
        }
    }

    public boolean V() {
        C(false);
        B(true);
        b.m.b.m mVar = this.t;
        if (mVar != null && mVar.i().V()) {
            return true;
        }
        boolean zW = W(this.F, this.G, null, -1, 0);
        if (zW) {
            this.f1669b = true;
            try {
                Y(this.F, this.G);
                e();
            } catch (Throwable th) {
                e();
                throw th;
            }
        }
        i0();
        x();
        this.f1670c.b();
        return zW;
    }

    public boolean W(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        Boolean bool = Boolean.TRUE;
        ArrayList<b.m.b.a> arrayList3 = this.f1671d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i2 < 0 && (i3 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f1671d.remove(size));
            arrayList2.add(bool);
        } else {
            int i4 = -1;
            if (str != null || i2 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    b.m.b.a aVar = this.f1671d.get(size2);
                    if ((str != null && str.equals(aVar.h)) || (i2 >= 0 && i2 == aVar.r)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i3 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        b.m.b.a aVar2 = this.f1671d.get(size2);
                        if (str == null || !str.equals(aVar2.h)) {
                            if (i2 < 0 || i2 != aVar2.r) {
                                break;
                            }
                        }
                    }
                }
                i4 = size2;
            }
            if (i4 == this.f1671d.size() - 1) {
                return false;
            }
            for (int size3 = this.f1671d.size() - 1; size3 > i4; size3--) {
                arrayList.add(this.f1671d.remove(size3));
                arrayList2.add(bool);
            }
        }
        return true;
    }

    public void X(b.m.b.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "remove: " + mVar + " nesting=" + mVar.r);
        }
        boolean z = !mVar.D();
        if (!mVar.A || z) {
            this.f1670c.l(mVar);
            if (O(mVar)) {
                this.A = true;
            }
            mVar.m = true;
            f0(mVar);
        }
    }

    public final void Y(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        F(arrayList, arrayList2);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!arrayList.get(i2).o) {
                if (i3 != i2) {
                    E(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (arrayList2.get(i2).booleanValue()) {
                    while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).o) {
                        i3++;
                    }
                }
                E(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            E(arrayList, arrayList2, i3, size);
        }
    }

    public void Z(Parcelable parcelable) {
        i0 i0Var;
        if (parcelable == null) {
            return;
        }
        e0 e0Var = (e0) parcelable;
        if (e0Var.f1695b == null) {
            return;
        }
        this.f1670c.f1729b.clear();
        for (h0 h0Var : e0Var.f1695b) {
            if (h0Var != null) {
                b.m.b.m mVar = this.J.f1703b.get(h0Var.f1715c);
                if (mVar != null) {
                    if (N(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + mVar);
                    }
                    i0Var = new i0(this.n, this.f1670c, mVar, h0Var);
                } else {
                    i0Var = new i0(this.n, this.f1670c, this.q.f1857c.getClassLoader(), K(), h0Var);
                }
                b.m.b.m mVar2 = i0Var.f1723c;
                mVar2.s = this;
                if (N(2)) {
                    StringBuilder sbJ = c.a.a.a.a.j("restoreSaveState: active (");
                    sbJ.append(mVar2.f);
                    sbJ.append("): ");
                    sbJ.append(mVar2);
                    Log.v("FragmentManager", sbJ.toString());
                }
                i0Var.m(this.q.f1857c.getClassLoader());
                this.f1670c.j(i0Var);
                i0Var.f1725e = this.p;
            }
        }
        f0 f0Var = this.J;
        Objects.requireNonNull(f0Var);
        for (b.m.b.m mVar3 : new ArrayList(f0Var.f1703b.values())) {
            if (!this.f1670c.c(mVar3.f)) {
                if (N(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + mVar3 + " that was not found in the set of active Fragments " + e0Var.f1695b);
                }
                this.J.b(mVar3);
                mVar3.s = this;
                i0 i0Var2 = new i0(this.n, this.f1670c, mVar3);
                i0Var2.f1725e = 1;
                i0Var2.k();
                mVar3.m = true;
                i0Var2.k();
            }
        }
        j0 j0Var = this.f1670c;
        ArrayList<String> arrayList = e0Var.f1696c;
        j0Var.f1728a.clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                b.m.b.m mVarD = j0Var.d(str);
                if (mVarD == null) {
                    throw new IllegalStateException(c.a.a.a.a.e("No instantiated fragment for (", str, ")"));
                }
                if (N(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + mVarD);
                }
                j0Var.a(mVarD);
            }
        }
        if (e0Var.f1697d != null) {
            this.f1671d = new ArrayList<>(e0Var.f1697d.length);
            int i2 = 0;
            while (true) {
                b.m.b.b[] bVarArr = e0Var.f1697d;
                if (i2 >= bVarArr.length) {
                    break;
                }
                b.m.b.b bVar = bVarArr[i2];
                Objects.requireNonNull(bVar);
                b.m.b.a aVar = new b.m.b.a(this);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int[] iArr = bVar.f1651b;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    k0.a aVar2 = new k0.a();
                    int i5 = i3 + 1;
                    aVar2.f1737a = iArr[i3];
                    if (N(2)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i4 + " base fragment #" + bVar.f1651b[i5]);
                    }
                    String str2 = bVar.f1652c.get(i4);
                    aVar2.f1738b = str2 != null ? this.f1670c.d(str2) : null;
                    aVar2.g = b.p.d.b.values()[bVar.f1653d[i4]];
                    aVar2.h = b.p.d.b.values()[bVar.f1654e[i4]];
                    int[] iArr2 = bVar.f1651b;
                    int i6 = i5 + 1;
                    int i7 = iArr2[i5];
                    aVar2.f1739c = i7;
                    int i8 = i6 + 1;
                    int i9 = iArr2[i6];
                    aVar2.f1740d = i9;
                    int i10 = i8 + 1;
                    int i11 = iArr2[i8];
                    aVar2.f1741e = i11;
                    int i12 = iArr2[i10];
                    aVar2.f = i12;
                    aVar.f1733b = i7;
                    aVar.f1734c = i9;
                    aVar.f1735d = i11;
                    aVar.f1736e = i12;
                    aVar.b(aVar2);
                    i4++;
                    i3 = i10 + 1;
                }
                aVar.f = bVar.f;
                aVar.h = bVar.g;
                aVar.r = bVar.h;
                aVar.g = true;
                aVar.i = bVar.i;
                aVar.j = bVar.j;
                aVar.k = bVar.k;
                aVar.l = bVar.l;
                aVar.m = bVar.m;
                aVar.n = bVar.n;
                aVar.o = bVar.o;
                aVar.f(1);
                if (N(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i2 + " (index " + aVar.r + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new x0("FragmentManager"));
                    aVar.h("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1671d.add(aVar);
                i2++;
            }
        } else {
            this.f1671d = null;
        }
        this.i.set(e0Var.f1698e);
        String str3 = e0Var.f;
        if (str3 != null) {
            b.m.b.m mVarG = G(str3);
            this.t = mVarG;
            t(mVarG);
        }
        ArrayList<String> arrayList2 = e0Var.g;
        if (arrayList2 != null) {
            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                Bundle bundle = e0Var.h.get(i13);
                bundle.setClassLoader(this.q.f1857c.getClassLoader());
                this.j.put(arrayList2.get(i13), bundle);
            }
        }
        this.z = new ArrayDeque<>(e0Var.i);
    }

    public i0 a(b.m.b.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "add: " + mVar);
        }
        i0 i0VarH = h(mVar);
        mVar.s = this;
        this.f1670c.j(i0VarH);
        if (!mVar.A) {
            this.f1670c.a(mVar);
            mVar.m = false;
            if (mVar.F == null) {
                mVar.J = false;
            }
            if (O(mVar)) {
                this.A = true;
            }
        }
        return i0VarH;
    }

    public Parcelable a0() {
        int i2;
        b.m.b.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        Iterator it = ((HashSet) f()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            y0 y0Var = (y0) it.next();
            if (y0Var.f1837e) {
                y0Var.f1837e = false;
                y0Var.c();
            }
        }
        z();
        C(true);
        this.B = true;
        this.J.g = true;
        j0 j0Var = this.f1670c;
        Objects.requireNonNull(j0Var);
        ArrayList<h0> arrayList2 = new ArrayList<>(j0Var.f1729b.size());
        Iterator<i0> it2 = j0Var.f1729b.values().iterator();
        while (true) {
            bVarArr = null;
            bVarArr = null;
            if (!it2.hasNext()) {
                break;
            }
            i0 next = it2.next();
            if (next != null) {
                b.m.b.m mVar = next.f1723c;
                h0 h0Var = new h0(mVar);
                b.m.b.m mVar2 = next.f1723c;
                if (mVar2.f1751b <= -1 || h0Var.n != null) {
                    h0Var.n = mVar2.f1752c;
                } else {
                    Bundle bundle = new Bundle();
                    b.m.b.m mVar3 = next.f1723c;
                    mVar3.d0(bundle);
                    mVar3.R.b(bundle);
                    Parcelable parcelableA0 = mVar3.u.a0();
                    if (parcelableA0 != null) {
                        bundle.putParcelable("android:support:fragments", parcelableA0);
                    }
                    next.f1721a.j(next.f1723c, bundle, false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (next.f1723c.F != null) {
                        next.o();
                    }
                    if (next.f1723c.f1753d != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", next.f1723c.f1753d);
                    }
                    if (next.f1723c.f1754e != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", next.f1723c.f1754e);
                    }
                    if (!next.f1723c.H) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", next.f1723c.H);
                    }
                    h0Var.n = bundle2;
                    if (next.f1723c.i != null) {
                        if (bundle2 == null) {
                            h0Var.n = new Bundle();
                        }
                        h0Var.n.putString("android:target_state", next.f1723c.i);
                        int i3 = next.f1723c.j;
                        if (i3 != 0) {
                            h0Var.n.putInt("android:target_req_state", i3);
                        }
                    }
                }
                arrayList2.add(h0Var);
                if (N(2)) {
                    Log.v("FragmentManager", "Saved state of " + mVar + ": " + h0Var.n);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (N(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        j0 j0Var2 = this.f1670c;
        synchronized (j0Var2.f1728a) {
            if (j0Var2.f1728a.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(j0Var2.f1728a.size());
                for (b.m.b.m mVar4 : j0Var2.f1728a) {
                    arrayList.add(mVar4.f);
                    if (N(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + mVar4.f + "): " + mVar4);
                    }
                }
            }
        }
        ArrayList<b.m.b.a> arrayList3 = this.f1671d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new b.m.b.b[size];
            for (i2 = 0; i2 < size; i2++) {
                bVarArr[i2] = new b.m.b.b(this.f1671d.get(i2));
                if (N(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f1671d.get(i2));
                }
            }
        }
        e0 e0Var = new e0();
        e0Var.f1695b = arrayList2;
        e0Var.f1696c = arrayList;
        e0Var.f1697d = bVarArr;
        e0Var.f1698e = this.i.get();
        b.m.b.m mVar5 = this.t;
        if (mVar5 != null) {
            e0Var.f = mVar5.f;
        }
        e0Var.g.addAll(this.j.keySet());
        e0Var.h.addAll(this.j.values());
        e0Var.i = new ArrayList<>(this.z);
        return e0Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    public void b(z<?> zVar, v vVar, b.m.b.m mVar) {
        g0 hVar;
        b.p.v vVarJ;
        Object obj;
        String canonicalName;
        String strD;
        b.p.r rVar;
        b.p.r rVarA;
        b.p.r rVarPut;
        Object obj2;
        String strF;
        f0 f0Var;
        f0 f0Var2;
        b.a.c cVar;
        OnBackPressedDispatcher onBackPressedDispatcherB;
        b.p.g gVar;
        b.a.b bVar;
        b.p.d dVarA;
        if (this.q != null) {
            throw new IllegalStateException("Already attached");
        }
        this.q = zVar;
        this.r = vVar;
        this.s = mVar;
        if (mVar == null) {
            if (zVar instanceof g0) {
                hVar = (g0) zVar;
            }
            if (this.s != null) {
                i0();
            }
            if (zVar instanceof b.a.c) {
                cVar = (b.a.c) zVar;
                onBackPressedDispatcherB = cVar.b();
                this.g = onBackPressedDispatcherB;
                if (mVar != null) {
                    gVar = cVar;
                    gVar = mVar;
                }
                gVar = cVar;
                bVar = this.h;
                Objects.requireNonNull(onBackPressedDispatcherB);
                dVarA = gVar.a();
                if (((b.p.h) dVarA).f1879b != b.p.d.b.DESTROYED) {
                    bVar.f370b.add(onBackPressedDispatcherB.new LifecycleOnBackPressedCancellable(dVarA, bVar));
                }
            }
            if (mVar != null) {
                f0Var = mVar.s.J;
                f0Var2 = f0Var.f1704c.get(mVar.f);
                if (f0Var2 == null) {
                    f0Var2 = new f0(f0Var.f1706e);
                    f0Var.f1704c.put(mVar.f, f0Var2);
                }
                this.J = f0Var2;
            } else if (zVar instanceof b.p.w) {
                vVarJ = ((b.p.w) zVar).j();
                obj = f0.h;
                canonicalName = f0.class.getCanonicalName();
                if (canonicalName != null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                strD = c.a.a.a.a.d("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
                rVar = vVarJ.f1895a.get(strD);
                if (f0.class.isInstance(rVar)) {
                    if (obj instanceof b.p.t) {
                        rVarA = ((b.p.t) obj).a(strD, f0.class);
                    } else {
                        rVarA = ((f0.a) obj).a(f0.class);
                    }
                    rVar = rVarA;
                    rVarPut = vVarJ.f1895a.put(strD, rVar);
                    if (rVarPut != null) {
                        rVarPut.a();
                    }
                } else if (obj instanceof b.p.u) {
                }
                this.J = (f0) rVar;
            } else {
                this.J = new f0(false);
            }
            this.J.g = R();
            this.f1670c.f1730c = this.J;
            obj2 = this.q;
            if (obj2 instanceof b.a.e.e) {
                b.a.e.d dVarI = ((b.a.e.e) obj2).i();
                if (mVar != null) {
                    strF = c.a.a.a.a.f(new StringBuilder(), mVar.f, ":");
                } else {
                    strF = "";
                }
                String strD2 = c.a.a.a.a.d("FragmentManager:", strF);
                this.w = dVarI.b(c.a.a.a.a.d(strD2, "StartActivityForResult"), new b.a.e.f.c(), new i());
                this.x = dVarI.b(c.a.a.a.a.d(strD2, "StartIntentSenderForResult"), new j(), new a());
                this.y = dVarI.b(c.a.a.a.a.d(strD2, "RequestPermissions"), new b.a.e.f.b(), new b());
            }
        }
        hVar = new h(this, mVar);
        this.o.add(hVar);
        if (this.s != null) {
            i0();
        }
        if (zVar instanceof b.a.c) {
            cVar = (b.a.c) zVar;
            onBackPressedDispatcherB = cVar.b();
            this.g = onBackPressedDispatcherB;
            if (mVar != null) {
                gVar = cVar;
                gVar = mVar;
            }
            gVar = cVar;
            bVar = this.h;
            Objects.requireNonNull(onBackPressedDispatcherB);
            dVarA = gVar.a();
            if (((b.p.h) dVarA).f1879b != b.p.d.b.DESTROYED) {
                bVar.f370b.add(onBackPressedDispatcherB.new LifecycleOnBackPressedCancellable(dVarA, bVar));
            }
        }
        if (mVar != null) {
            f0Var = mVar.s.J;
            f0Var2 = f0Var.f1704c.get(mVar.f);
            if (f0Var2 == null) {
                f0Var2 = new f0(f0Var.f1706e);
                f0Var.f1704c.put(mVar.f, f0Var2);
            }
            this.J = f0Var2;
        } else if (zVar instanceof b.p.w) {
            vVarJ = ((b.p.w) zVar).j();
            obj = f0.h;
            canonicalName = f0.class.getCanonicalName();
            if (canonicalName != null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            strD = c.a.a.a.a.d("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
            rVar = vVarJ.f1895a.get(strD);
            if (f0.class.isInstance(rVar)) {
                if (obj instanceof b.p.t) {
                    rVarA = ((b.p.t) obj).a(strD, f0.class);
                } else {
                    rVarA = ((f0.a) obj).a(f0.class);
                }
                rVar = rVarA;
                rVarPut = vVarJ.f1895a.put(strD, rVar);
                if (rVarPut != null) {
                    rVarPut.a();
                }
            } else if (obj instanceof b.p.u) {
            }
            this.J = (f0) rVar;
        } else {
            this.J = new f0(false);
        }
        this.J.g = R();
        this.f1670c.f1730c = this.J;
        obj2 = this.q;
        if (obj2 instanceof b.a.e.e) {
            b.a.e.d dVarI2 = ((b.a.e.e) obj2).i();
            if (mVar != null) {
                strF = c.a.a.a.a.f(new StringBuilder(), mVar.f, ":");
            } else {
                strF = "";
            }
            String strD3 = c.a.a.a.a.d("FragmentManager:", strF);
            this.w = dVarI2.b(c.a.a.a.a.d(strD3, "StartActivityForResult"), new b.a.e.f.c(), new i());
            this.x = dVarI2.b(c.a.a.a.a.d(strD3, "StartIntentSenderForResult"), new j(), new a());
            this.y = dVarI2.b(c.a.a.a.a.d(strD3, "RequestPermissions"), new b.a.e.f.b(), new b());
        }
    }

    public void b0() {
        synchronized (this.f1668a) {
            ArrayList<n> arrayList = this.I;
            boolean z = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z2 = this.f1668a.size() == 1;
            if (z || z2) {
                this.q.f1858d.removeCallbacks(this.K);
                this.q.f1858d.post(this.K);
                i0();
            }
        }
    }

    public void c(b.m.b.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "attach: " + mVar);
        }
        if (mVar.A) {
            mVar.A = false;
            if (mVar.l) {
                return;
            }
            this.f1670c.a(mVar);
            if (N(2)) {
                Log.v("FragmentManager", "add from attach: " + mVar);
            }
            if (O(mVar)) {
                this.A = true;
            }
        }
    }

    public void c0(b.m.b.m mVar, boolean z) {
        ViewGroup viewGroupJ = J(mVar);
        if (viewGroupJ == null || !(viewGroupJ instanceof w)) {
            return;
        }
        ((w) viewGroupJ).setDrawDisappearingViewsLast(!z);
    }

    public final void d(b.m.b.m mVar) {
        HashSet<b.i.f.a> hashSet = this.l.get(mVar);
        if (hashSet != null) {
            Iterator<b.i.f.a> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            i(mVar);
            this.l.remove(mVar);
        }
    }

    public void d0(b.m.b.m mVar, b.p.d.b bVar) {
        if (mVar.equals(G(mVar.f)) && (mVar.t == null || mVar.s == this)) {
            mVar.N = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + mVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void e() {
        this.f1669b = false;
        this.G.clear();
        this.F.clear();
    }

    public void e0(b.m.b.m mVar) {
        if (mVar == null || (mVar.equals(G(mVar.f)) && (mVar.t == null || mVar.s == this))) {
            b.m.b.m mVar2 = this.t;
            this.t = mVar;
            t(mVar2);
            t(this.t);
            return;
        }
        throw new IllegalArgumentException("Fragment " + mVar + " is not an active fragment of FragmentManager " + this);
    }

    public final Set<y0> f() {
        HashSet hashSet = new HashSet();
        Iterator it = ((ArrayList) this.f1670c.f()).iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((i0) it.next()).f1723c.E;
            if (viewGroup != null) {
                hashSet.add(y0.g(viewGroup, L()));
            }
        }
        return hashSet;
    }

    public final void f0(b.m.b.m mVar) {
        ViewGroup viewGroupJ = J(mVar);
        if (viewGroupJ != null) {
            if (mVar.w() + mVar.v() + mVar.o() + mVar.l() > 0) {
                if (viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupJ.setTag(R.id.visible_removing_fragment_view_tag, mVar);
                }
                ((b.m.b.m) viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag)).v0(mVar.u());
            }
        }
    }

    public void g(b.m.b.a aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.j(z3);
        } else {
            aVar.i();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2 && this.p >= 1) {
            r0.p(this.q.f1857c, this.r, arrayList, arrayList2, 0, 1, true, this.m);
        }
        if (z3) {
            S(this.p, true);
        }
        for (b.m.b.m mVar : (ArrayList) this.f1670c.g()) {
            if (mVar != null) {
                View view = mVar.F;
            }
        }
    }

    public void g0(b.m.b.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "show: " + mVar);
        }
        if (mVar.z) {
            mVar.z = false;
            mVar.J = !mVar.J;
        }
    }

    public i0 h(b.m.b.m mVar) {
        i0 i0VarH = this.f1670c.h(mVar.f);
        if (i0VarH != null) {
            return i0VarH;
        }
        i0 i0Var = new i0(this.n, this.f1670c, mVar);
        i0Var.m(this.q.f1857c.getClassLoader());
        i0Var.f1725e = this.p;
        return i0Var;
    }

    public final void h0() {
        for (i0 i0Var : (ArrayList) this.f1670c.f()) {
            b.m.b.m mVar = i0Var.f1723c;
            if (mVar.G) {
                if (this.f1669b) {
                    this.E = true;
                } else {
                    mVar.G = false;
                    i0Var.k();
                }
            }
        }
    }

    public final void i(b.m.b.m mVar) {
        mVar.j0();
        this.n.n(mVar, false);
        mVar.E = null;
        mVar.F = null;
        mVar.P = null;
        mVar.Q.g(null);
        mVar.o = false;
    }

    public final void i0() {
        synchronized (this.f1668a) {
            if (!this.f1668a.isEmpty()) {
                this.h.f369a = true;
                return;
            }
            b.a.b bVar = this.h;
            ArrayList<b.m.b.a> arrayList = this.f1671d;
            bVar.f369a = (arrayList != null ? arrayList.size() : 0) > 0 && Q(this.s);
        }
    }

    public void j(b.m.b.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "detach: " + mVar);
        }
        if (mVar.A) {
            return;
        }
        mVar.A = true;
        if (mVar.l) {
            if (N(2)) {
                Log.v("FragmentManager", "remove from detach: " + mVar);
            }
            this.f1670c.l(mVar);
            if (O(mVar)) {
                this.A = true;
            }
            f0(mVar);
        }
    }

    public void k(Configuration configuration) {
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null) {
                mVar.onConfigurationChanged(configuration);
                mVar.u.k(configuration);
            }
        }
    }

    public boolean l(MenuItem menuItem) {
        if (this.p < 1) {
            return false;
        }
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null) {
                if (mVar.z ? false : mVar.L() ? true : mVar.u.l(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void m() {
        this.B = false;
        this.C = false;
        this.J.g = false;
        w(1);
    }

    public boolean n(Menu menu, MenuInflater menuInflater) {
        if (this.p < 1) {
            return false;
        }
        ArrayList<b.m.b.m> arrayList = null;
        boolean z = false;
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null && P(mVar)) {
                if (!mVar.z ? mVar.u.n(menu, menuInflater) | false : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(mVar);
                    z = true;
                }
            }
        }
        if (this.f1672e != null) {
            for (int i2 = 0; i2 < this.f1672e.size(); i2++) {
                b.m.b.m mVar2 = this.f1672e.get(i2);
                if (arrayList == null || !arrayList.contains(mVar2)) {
                    Objects.requireNonNull(mVar2);
                }
            }
        }
        this.f1672e = arrayList;
        return z;
    }

    public void o() {
        this.D = true;
        C(true);
        z();
        w(-1);
        this.q = null;
        this.r = null;
        this.s = null;
        if (this.g != null) {
            Iterator<b.a.a> it = this.h.f370b.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.g = null;
        }
        b.a.e.c<Intent> cVar = this.w;
        if (cVar != null) {
            cVar.a();
            this.x.a();
            this.y.a();
        }
    }

    public void p() {
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null) {
                mVar.k0();
            }
        }
    }

    public void q(boolean z) {
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null) {
                mVar.X();
                mVar.u.q(z);
            }
        }
    }

    public boolean r(MenuItem menuItem) {
        if (this.p < 1) {
            return false;
        }
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null) {
                if (!mVar.z ? mVar.u.r(menuItem) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public void s(Menu menu) {
        if (this.p < 1) {
            return;
        }
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null && !mVar.z) {
                mVar.u.s(menu);
            }
        }
    }

    public final void t(b.m.b.m mVar) {
        if (mVar == null || !mVar.equals(G(mVar.f))) {
            return;
        }
        boolean zQ = mVar.s.Q(mVar);
        Boolean bool = mVar.k;
        if (bool == null || bool.booleanValue() != zQ) {
            mVar.k = Boolean.valueOf(zQ);
            mVar.a0();
            c0 c0Var = mVar.u;
            c0Var.i0();
            c0Var.t(c0Var.t);
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        b.m.b.m mVar = this.s;
        if (mVar == null) {
            z<?> zVar = this.q;
            if (zVar != null) {
                sb.append(zVar.getClass().getSimpleName());
                sb.append("{");
                obj = this.q;
            } else {
                sb.append("null");
            }
            sb.append("}}");
            return sb.toString();
        }
        sb.append(mVar.getClass().getSimpleName());
        sb.append("{");
        obj = this.s;
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public void u(boolean z) {
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null) {
                mVar.Z();
                mVar.u.u(z);
            }
        }
    }

    public boolean v(Menu menu) {
        boolean z = false;
        if (this.p < 1) {
            return false;
        }
        for (b.m.b.m mVar : this.f1670c.i()) {
            if (mVar != null && P(mVar) && mVar.l0(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final void w(int i2) {
        try {
            this.f1669b = true;
            for (i0 i0Var : this.f1670c.f1729b.values()) {
                if (i0Var != null) {
                    i0Var.f1725e = i2;
                }
            }
            S(i2, false);
            Iterator it = ((HashSet) f()).iterator();
            while (it.hasNext()) {
                ((y0) it.next()).e();
            }
            this.f1669b = false;
            C(true);
        } catch (Throwable th) {
            this.f1669b = false;
            throw th;
        }
    }

    public final void x() {
        if (this.E) {
            this.E = false;
            h0();
        }
    }

    public void y(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strD = c.a.a.a.a.d(str, "    ");
        j0 j0Var = this.f1670c;
        Objects.requireNonNull(j0Var);
        String str2 = str + "    ";
        if (!j0Var.f1729b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (i0 i0Var : j0Var.f1729b.values()) {
                printWriter.print(str);
                if (i0Var != null) {
                    b.m.b.m mVar = i0Var.f1723c;
                    printWriter.println(mVar);
                    mVar.e(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = j0Var.f1728a.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size3; i2++) {
                b.m.b.m mVar2 = j0Var.f1728a.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(mVar2.toString());
            }
        }
        ArrayList<b.m.b.m> arrayList = this.f1672e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size2; i3++) {
                b.m.b.m mVar3 = this.f1672e.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(mVar3.toString());
            }
        }
        ArrayList<b.m.b.a> arrayList2 = this.f1671d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size; i4++) {
                b.m.b.a aVar = this.f1671d.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.h(strD, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.f1668a) {
            int size4 = this.f1668a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i5 = 0; i5 < size4; i5++) {
                    Object obj = (l) this.f1668a.get(i5);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.q);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.r);
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.s);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.p);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.B);
        printWriter.print(" mStopped=");
        printWriter.print(this.C);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.D);
        if (this.A) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.A);
        }
    }

    public final void z() {
        Iterator it = ((HashSet) f()).iterator();
        while (it.hasNext()) {
            ((y0) it.next()).e();
        }
    }
}
