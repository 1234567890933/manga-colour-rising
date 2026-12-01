package b.r.b;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class y extends RecyclerView.j {
    public boolean g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public boolean a(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, RecyclerView.j.c cVar, RecyclerView.j.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.f225a;
        int i4 = cVar.f226b;
        if (a0Var2.u()) {
            int i5 = cVar.f225a;
            i2 = cVar.f226b;
            i = i5;
        } else {
            i = cVar2.f225a;
            i2 = cVar2.f226b;
        }
        k kVar = (k) this;
        if (a0Var == a0Var2) {
            return kVar.i(a0Var, i3, i4, i, i2);
        }
        float translationX = a0Var.f211a.getTranslationX();
        float translationY = a0Var.f211a.getTranslationY();
        float alpha = a0Var.f211a.getAlpha();
        kVar.n(a0Var);
        a0Var.f211a.setTranslationX(translationX);
        a0Var.f211a.setTranslationY(translationY);
        a0Var.f211a.setAlpha(alpha);
        kVar.n(a0Var2);
        a0Var2.f211a.setTranslationX(-((int) ((i - i3) - translationX)));
        a0Var2.f211a.setTranslationY(-((int) ((i2 - i4) - translationY)));
        a0Var2.f211a.setAlpha(0.0f);
        kVar.k.add(new k.a(a0Var, a0Var2, i3, i4, i, i2));
        return true;
    }

    public abstract boolean i(RecyclerView.a0 a0Var, int i, int i2, int i3, int i4);
}
