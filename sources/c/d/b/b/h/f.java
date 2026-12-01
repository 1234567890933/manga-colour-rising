package c.d.b.b.h;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import b.b.h.i.i;
import b.b.h.i.m;
import b.b.h.i.r;
import b.w.l;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class f implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.b.h.i.g f10061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f10062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10063d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10064e;

    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0089a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c.d.b.b.t.g f10066c;

        /* JADX INFO: renamed from: c.d.b.b.h.f$a$a, reason: collision with other inner class name */
        public static class C0089a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public a[] newArray(int i) {
                return new a[i];
            }
        }

        public a() {
        }

        public a(Parcel parcel) {
            this.f10065b = parcel.readInt();
            this.f10066c = (c.d.b.b.t.g) parcel.readParcelable(a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f10065b);
            parcel.writeParcelable(this.f10066c, 0);
        }
    }

    @Override // b.b.h.i.m
    public int Y() {
        return this.f10064e;
    }

    @Override // b.b.h.i.m
    public void Z(Context context, b.b.h.i.g gVar) {
        this.f10061b = gVar;
        this.f10062c.A = gVar;
    }

    @Override // b.b.h.i.m
    public void a0(Parcelable parcelable) {
        if (parcelable instanceof a) {
            e eVar = this.f10062c;
            a aVar = (a) parcelable;
            int i = aVar.f10065b;
            int size = eVar.A.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = eVar.A.getItem(i2);
                if (i == item.getItemId()) {
                    eVar.n = i;
                    eVar.o = i2;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f10062c.getContext();
            c.d.b.b.t.g gVar = aVar.f10066c;
            SparseArray<c.d.b.b.e.a> sparseArray = new SparseArray<>(gVar.size());
            for (int i3 = 0; i3 < gVar.size(); i3++) {
                int iKeyAt = gVar.keyAt(i3);
                c.d.b.b.e.a.C0087a c0087a = (c.d.b.b.e.a.C0087a) gVar.valueAt(i3);
                if (c0087a == null) {
                    throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
                }
                c.d.b.b.e.a aVar2 = new c.d.b.b.e.a(context);
                int i4 = c0087a.f;
                c.d.b.b.e.a.C0087a c0087a2 = aVar2.i;
                if (c0087a2.f != i4) {
                    c0087a2.f = i4;
                    aVar2.l = ((int) Math.pow(10.0d, ((double) i4) - 1.0d)) - 1;
                    aVar2.f10021d.f10223d = true;
                    aVar2.g();
                    aVar2.invalidateSelf();
                }
                int i5 = c0087a.f10026e;
                if (i5 != -1) {
                    int iMax = Math.max(0, i5);
                    c.d.b.b.e.a.C0087a c0087a3 = aVar2.i;
                    if (c0087a3.f10026e != iMax) {
                        c0087a3.f10026e = iMax;
                        aVar2.f10021d.f10223d = true;
                        aVar2.g();
                        aVar2.invalidateSelf();
                    }
                }
                int i6 = c0087a.f10023b;
                aVar2.i.f10023b = i6;
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(i6);
                c.d.b.b.y.g gVar2 = aVar2.f10020c;
                if (gVar2.f10263b.f10271d != colorStateListValueOf) {
                    gVar2.q(colorStateListValueOf);
                    aVar2.invalidateSelf();
                }
                int i7 = c0087a.f10024c;
                aVar2.i.f10024c = i7;
                if (aVar2.f10021d.f10220a.getColor() != i7) {
                    aVar2.f10021d.f10220a.setColor(i7);
                    aVar2.invalidateSelf();
                }
                int i8 = c0087a.j;
                c.d.b.b.e.a.C0087a c0087a4 = aVar2.i;
                if (c0087a4.j != i8) {
                    c0087a4.j = i8;
                    WeakReference<View> weakReference = aVar2.p;
                    if (weakReference != null && weakReference.get() != null) {
                        View view = aVar2.p.get();
                        WeakReference<FrameLayout> weakReference2 = aVar2.q;
                        aVar2.f(view, weakReference2 != null ? weakReference2.get() : null);
                    }
                }
                aVar2.i.l = c0087a.l;
                aVar2.g();
                aVar2.i.m = c0087a.m;
                aVar2.g();
                boolean z = c0087a.k;
                aVar2.setVisible(z, false);
                aVar2.i.k = z;
                sparseArray.put(iKeyAt, aVar2);
            }
            this.f10062c.setBadgeDrawables(sparseArray);
        }
    }

    @Override // b.b.h.i.m
    public void b(b.b.h.i.g gVar, boolean z) {
    }

    @Override // b.b.h.i.m
    public boolean b0(r rVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public void c0(boolean z) {
        if (this.f10063d) {
            return;
        }
        if (z) {
            this.f10062c.a();
            return;
        }
        e eVar = this.f10062c;
        b.b.h.i.g gVar = eVar.A;
        if (gVar == null || eVar.m == null) {
            return;
        }
        int size = gVar.size();
        if (size != eVar.m.length) {
            eVar.a();
            return;
        }
        int i = eVar.n;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = eVar.A.getItem(i2);
            if (item.isChecked()) {
                eVar.n = item.getItemId();
                eVar.o = i2;
            }
        }
        if (i != eVar.n) {
            l.a(eVar, eVar.f10057b);
        }
        boolean zD = eVar.d(eVar.l, eVar.A.l().size());
        for (int i3 = 0; i3 < size; i3++) {
            eVar.z.f10063d = true;
            eVar.m[i3].setLabelVisibilityMode(eVar.l);
            eVar.m[i3].setShifting(zD);
            eVar.m[i3].d((i) eVar.A.getItem(i3), 0);
            eVar.z.f10063d = false;
        }
    }

    @Override // b.b.h.i.m
    public boolean d0() {
        return false;
    }

    @Override // b.b.h.i.m
    public Parcelable e0() {
        a aVar = new a();
        aVar.f10065b = this.f10062c.getSelectedItemId();
        SparseArray<c.d.b.b.e.a> badgeDrawables = this.f10062c.getBadgeDrawables();
        c.d.b.b.t.g gVar = new c.d.b.b.t.g();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int iKeyAt = badgeDrawables.keyAt(i);
            c.d.b.b.e.a aVarValueAt = badgeDrawables.valueAt(i);
            if (aVarValueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            gVar.put(iKeyAt, aVarValueAt.i);
        }
        aVar.f10066c = gVar;
        return aVar;
    }

    @Override // b.b.h.i.m
    public boolean f0(b.b.h.i.g gVar, i iVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public boolean g0(b.b.h.i.g gVar, i iVar) {
        return false;
    }
}
