package b.b.h.i;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.view.menu.ExpandedMenuView;
import java.util.ArrayList;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ExpandedMenuView f867e;
    public m.a f;
    public a g;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f868b = -1;

        public a() {
            a();
        }

        public void a() {
            g gVar = e.this.f866d;
            i iVar = gVar.v;
            if (iVar != null) {
                gVar.i();
                ArrayList<i> arrayList = gVar.j;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (arrayList.get(i) == iVar) {
                        this.f868b = i;
                        return;
                    }
                }
            }
            this.f868b = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i getItem(int i) {
            g gVar = e.this.f866d;
            gVar.i();
            ArrayList<i> arrayList = gVar.j;
            Objects.requireNonNull(e.this);
            int i2 = i + 0;
            int i3 = this.f868b;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayList.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            g gVar = e.this.f866d;
            gVar.i();
            int size = gVar.j.size();
            Objects.requireNonNull(e.this);
            int i = size + 0;
            return this.f868b < 0 ? i : i - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = e.this.f865c.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((n.a) view).d(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i) {
        this.f864b = context;
        this.f865c = LayoutInflater.from(context);
    }

    @Override // b.b.h.i.m
    public int Y() {
        return 0;
    }

    @Override // b.b.h.i.m
    public void Z(Context context, g gVar) {
        if (this.f864b != null) {
            this.f864b = context;
            if (this.f865c == null) {
                this.f865c = LayoutInflater.from(context);
            }
        }
        this.f866d = gVar;
        a aVar = this.g;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public ListAdapter a() {
        if (this.g == null) {
            this.g = new a();
        }
        return this.g;
    }

    @Override // b.b.h.i.m
    public void a0(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f867e.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // b.b.h.i.m
    public void b(g gVar, boolean z) {
        m.a aVar = this.f;
        if (aVar != null) {
            aVar.b(gVar, z);
        }
    }

    @Override // b.b.h.i.m
    public boolean b0(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        h hVar = new h(rVar);
        b.b.c.d.a aVar = new b.b.c.d.a(rVar.f874a);
        e eVar = new e(aVar.f712a.f31a, R.layout.abc_list_menu_item_layout);
        hVar.f881d = eVar;
        eVar.f = hVar;
        g gVar = hVar.f879b;
        gVar.b(eVar, gVar.f874a);
        ListAdapter listAdapterA = hVar.f881d.a();
        AlertController.b bVar = aVar.f712a;
        bVar.n = listAdapterA;
        bVar.o = hVar;
        View view = rVar.o;
        if (view != null) {
            bVar.f = view;
        } else {
            bVar.f34d = rVar.n;
            bVar.f35e = rVar.m;
        }
        bVar.m = hVar;
        b.b.c.d dVarA = aVar.a();
        hVar.f880c = dVarA;
        dVarA.setOnDismissListener(hVar);
        WindowManager.LayoutParams attributes = hVar.f880c.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        hVar.f880c.show();
        m.a aVar2 = this.f;
        if (aVar2 == null) {
            return true;
        }
        aVar2.c(rVar);
        return true;
    }

    @Override // b.b.h.i.m
    public void c0(boolean z) {
        a aVar = this.g;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // b.b.h.i.m
    public boolean d0() {
        return false;
    }

    @Override // b.b.h.i.m
    public Parcelable e0() {
        if (this.f867e == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f867e;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // b.b.h.i.m
    public boolean f0(g gVar, i iVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public boolean g0(g gVar, i iVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public void h0(m.a aVar) {
        this.f = aVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f866d.s(this.g.getItem(i), this, 0);
    }
}
