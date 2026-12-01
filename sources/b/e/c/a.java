package b.e.c;

import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {
    public final d a(b bVar) {
        return (d) ((CardView.a) bVar).f114a;
    }

    public void b(b bVar, float f) {
        d dVarA = a(bVar);
        CardView.a aVar = (CardView.a) bVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean zA = aVar.a();
        if (f != dVarA.f1143e || dVarA.f != useCompatPadding || dVarA.g != zA) {
            dVarA.f1143e = f;
            dVarA.f = useCompatPadding;
            dVarA.g = zA;
            dVarA.c(null);
            dVarA.invalidateSelf();
        }
        c(bVar);
    }

    public void c(b bVar) {
        CardView.a aVar = (CardView.a) bVar;
        if (!CardView.this.getUseCompatPadding()) {
            aVar.b(0, 0, 0, 0);
            return;
        }
        float f = a(bVar).f1143e;
        float f2 = a(bVar).f1139a;
        int iCeil = (int) Math.ceil(e.a(f, f2, aVar.a()));
        int iCeil2 = (int) Math.ceil(e.b(f, f2, aVar.a()));
        aVar.b(iCeil, iCeil2, iCeil, iCeil2);
    }
}
