package c.b.a.l.v;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<Data> f2585a;

    public interface a<Data> {
    }

    public static final class b<Data> implements c.b.a.l.t.d<Data> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a<Data> f2587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Data f2588d;

        public b(String str, a<Data> aVar) {
            this.f2586b = str;
            this.f2587c = aVar;
        }

        @Override // c.b.a.l.t.d
        public Class<Data> a() {
            Objects.requireNonNull((c.a) this.f2587c);
            return InputStream.class;
        }

        @Override // c.b.a.l.t.d
        public void b() {
            try {
                a<Data> aVar = this.f2587c;
                Data data = this.f2588d;
                Objects.requireNonNull((c.a) aVar);
                ((InputStream) data).close();
            } catch (IOException unused) {
            }
        }

        @Override // c.b.a.l.t.d
        public void cancel() {
        }

        @Override // c.b.a.l.t.d
        public c.b.a.l.a e() {
            return c.b.a.l.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [Data, java.lang.Object] */
        @Override // c.b.a.l.t.d
        public void f(c.b.a.e eVar, c.b.a.l.t.d.a<? super Data> aVar) {
            try {
                ?? r2 = (Data) ((c.a) this.f2587c).a(this.f2586b);
                this.f2588d = r2;
                aVar.d(r2);
            } catch (IllegalArgumentException e2) {
                aVar.c(e2);
            }
        }
    }

    public static final class c<Model> implements o<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<InputStream> f2589a = new a(this);

        public class a implements a<InputStream> {
            public a(c cVar) {
            }

            public Object a(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // c.b.a.l.v.o
        public n<Model, InputStream> b(r rVar) {
            return new e(this.f2589a);
        }
    }

    public e(a<Data> aVar) {
        this.f2585a = aVar;
    }

    @Override // c.b.a.l.v.n
    public n.a<Data> a(Model model, int i, int i2, c.b.a.l.o oVar) {
        return new n.a<>(new c.b.a.q.d(model), new b(model.toString(), this.f2585a));
    }

    @Override // c.b.a.l.v.n
    public boolean b(Model model) {
        return model.toString().startsWith("data:image");
    }
}
