package c.d.b.b.o;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class u implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f10151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f10152c;

    public u(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f10152c = vVar;
        this.f10151b = materialCalendarGridView;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        t adapter = this.f10151b.getAdapter();
        if (i >= adapter.b() && i <= adapter.d()) {
            g.f fVar = this.f10152c.f;
            long jLongValue = this.f10151b.getAdapter().getItem(i).longValue();
            g.d dVar = (g.d) fVar;
            if (g.this.X.f10094d.k(jLongValue)) {
                g.this.W.r(jLongValue);
                Iterator it = g.this.U.iterator();
                while (it.hasNext()) {
                    ((w) it.next()).a(g.this.W.p());
                }
                g.this.c0.getAdapter().f218a.b();
                RecyclerView recyclerView = g.this.b0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().f218a.b();
                }
            }
        }
    }
}
