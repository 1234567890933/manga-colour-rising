package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public abstract class aq1 implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    public T f3557b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f3559d;
    public int f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3558c = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3560e = 0;

    public aq1(bq1 bq1Var, CharSequence charSequence) {
        Objects.requireNonNull(bq1Var);
        this.f = Integer.MAX_VALUE;
        this.f3559d = charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2 = this.f3558c;
        if (i2 == 4) {
            throw new IllegalStateException();
        }
        int i3 = i2 - 1;
        T string = 0;
        if (i2 == 0) {
            throw null;
        }
        if (i3 == 0) {
            return true;
        }
        if (i3 != 2) {
            this.f3558c = 4;
            int i4 = this.f3560e;
            while (true) {
                int length = this.f3560e;
                if (length == -1) {
                    this.f3558c = 3;
                    break;
                }
                xp1 xp1Var = (xp1) this;
                qp1 qp1Var = xp1Var.g.f8608a;
                CharSequence charSequence = xp1Var.f3559d;
                int length2 = charSequence.length();
                wh1.k1(length, length2, "index");
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (qp1Var.a(charSequence.charAt(length))) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = this.f3559d.length();
                    this.f3560e = -1;
                    i = -1;
                } else {
                    i = length + 1;
                    this.f3560e = i;
                }
                if (i != i4) {
                    if (i4 < length) {
                        this.f3559d.charAt(i4);
                    }
                    if (i4 < length) {
                        this.f3559d.charAt(length - 1);
                    }
                    int i5 = this.f;
                    if (i5 == 1) {
                        length = this.f3559d.length();
                        this.f3560e = -1;
                        if (length > i4) {
                            this.f3559d.charAt(length - 1);
                        }
                    } else {
                        this.f = i5 - 1;
                    }
                    string = this.f3559d.subSequence(i4, length).toString();
                    break;
                }
                int i6 = i + 1;
                this.f3560e = i6;
                if (i6 > this.f3559d.length()) {
                    this.f3560e = -1;
                }
            }
            this.f3557b = string;
            if (this.f3558c != 3) {
                this.f3558c = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f3558c = 2;
        T t = this.f3557b;
        this.f3557b = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
