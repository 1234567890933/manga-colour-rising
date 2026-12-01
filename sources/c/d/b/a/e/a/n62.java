package c.d.b.a.e.a;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n62 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<x32> f6205a = new ArrayDeque<>();

    public /* synthetic */ n62(m62 m62Var) {
    }

    public final void a(x32 x32Var) {
        if (!x32Var.s()) {
            if (!(x32Var instanceof q62)) {
                String strValueOf = String.valueOf(x32Var.getClass());
                throw new IllegalArgumentException(c.a.a.a.a.f(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
            }
            q62 q62Var = (q62) x32Var;
            a(q62Var.f);
            a(q62Var.g);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(q62.j, x32Var.m());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int iJ = q62.J(iBinarySearch + 1);
        if (this.f6205a.isEmpty() || this.f6205a.peek().m() >= iJ) {
            this.f6205a.push(x32Var);
            return;
        }
        int iJ2 = q62.J(iBinarySearch);
        x32 x32VarPop = this.f6205a.pop();
        while (!this.f6205a.isEmpty() && this.f6205a.peek().m() < iJ2) {
            x32VarPop = new q62(this.f6205a.pop(), x32VarPop);
        }
        q62 q62Var2 = new q62(x32VarPop, x32Var);
        while (!this.f6205a.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(q62.j, q62Var2.f6822e);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (this.f6205a.peek().m() >= q62.J(iBinarySearch2 + 1)) {
                break;
            } else {
                q62Var2 = new q62(this.f6205a.pop(), q62Var2);
            }
        }
        this.f6205a.push(q62Var2);
    }
}
