package c.d.b.b.b0;

import android.view.View;
import android.widget.AdapterView;
import b.b.i.m0;

/* JADX INFO: loaded from: classes.dex */
public class o implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f9954b;

    public o(p pVar) {
        this.f9954b = pVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Object item;
        p pVar = this.f9954b;
        if (i < 0) {
            m0 m0Var = pVar.f9955e;
            item = !m0Var.c() ? null : m0Var.f1025d.getSelectedItem();
        } else {
            item = pVar.getAdapter().getItem(i);
        }
        p.a(this.f9954b, item);
        AdapterView.OnItemClickListener onItemClickListener = this.f9954b.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i < 0) {
                m0 m0Var2 = this.f9954b.f9955e;
                view = !m0Var2.c() ? null : m0Var2.f1025d.getSelectedView();
                m0 m0Var3 = this.f9954b.f9955e;
                i = !m0Var3.c() ? -1 : m0Var3.f1025d.getSelectedItemPosition();
                m0 m0Var4 = this.f9954b.f9955e;
                j = !m0Var4.c() ? Long.MIN_VALUE : m0Var4.f1025d.getSelectedItemId();
            }
            onItemClickListener.onItemClick(this.f9954b.f9955e.f1025d, view, i, j);
        }
        this.f9954b.f9955e.dismiss();
    }
}
