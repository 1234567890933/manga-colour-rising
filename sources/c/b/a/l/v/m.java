package c.b.a.l.v;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class m<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.r.g<b<A>, B> f2611a;

    public class a extends c.b.a.r.g<b<A>, B> {
        public a(m mVar, long j) {
            super(j);
        }

        @Override // c.b.a.r.g
        public void c(Object obj, Object obj2) {
            b<?> bVar = (b) obj;
            Objects.requireNonNull(bVar);
            Queue<b<?>> queue = b.f2612d;
            synchronized (queue) {
                queue.offer(bVar);
            }
        }
    }

    public static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Queue<b<?>> f2612d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A f2615c;

        static {
            char[] cArr = c.b.a.r.j.f2894a;
            f2612d = new ArrayDeque(0);
        }

        public static <A> b<A> a(A a2, int i, int i2) {
            b<A> bVar;
            Queue<b<?>> queue = f2612d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.f2615c = a2;
            bVar.f2614b = i;
            bVar.f2613a = i2;
            return bVar;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2614b == bVar.f2614b && this.f2613a == bVar.f2613a && this.f2615c.equals(bVar.f2615c);
        }

        public int hashCode() {
            return this.f2615c.hashCode() + (((this.f2613a * 31) + this.f2614b) * 31);
        }
    }

    public m(long j) {
        this.f2611a = new a(this, j);
    }
}
