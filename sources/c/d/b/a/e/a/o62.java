package c.d.b.a.e.a;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class o62 implements Iterator<t32> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<q62> f6418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t32 f6419c;

    public o62(x32 x32Var, m62 m62Var) {
        t32 t32Var;
        if (x32Var instanceof q62) {
            q62 q62Var = (q62) x32Var;
            ArrayDeque<q62> arrayDeque = new ArrayDeque<>(q62Var.i);
            this.f6418b = arrayDeque;
            arrayDeque.push(q62Var);
            x32 x32Var2 = q62Var.f;
            while (x32Var2 instanceof q62) {
                q62 q62Var2 = (q62) x32Var2;
                this.f6418b.push(q62Var2);
                x32Var2 = q62Var2.f;
            }
            t32Var = (t32) x32Var2;
        } else {
            this.f6418b = null;
            t32Var = (t32) x32Var;
        }
        this.f6419c = t32Var;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final t32 next() {
        t32 t32Var;
        t32 t32Var2 = this.f6419c;
        if (t32Var2 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque<q62> arrayDeque = this.f6418b;
            t32Var = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            x32 x32Var = this.f6418b.pop().g;
            while (x32Var instanceof q62) {
                q62 q62Var = (q62) x32Var;
                this.f6418b.push(q62Var);
                x32Var = q62Var.f;
            }
            t32Var = (t32) x32Var;
        } while (t32Var.m() == 0);
        this.f6419c = t32Var;
        return t32Var2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6419c != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
