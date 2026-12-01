package d.a.a.i;

import org.tensorflow.lite.TensorFlowLite;
import org.tensorflow.lite.nnapi.NnApiDelegateImpl;

/* JADX INFO: loaded from: classes.dex */
public class a implements d.a.a.b, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0109a f10835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f10836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10837d;

    /* JADX INFO: renamed from: d.a.a.i.a$a, reason: collision with other inner class name */
    public static final class C0109a {
    }

    public interface b extends d.a.a.b, AutoCloseable {
    }

    public a() {
        C0109a c0109a = new C0109a();
        TensorFlowLite.a();
        this.f10835b = c0109a;
    }

    @Override // d.a.a.b
    public long b() {
        b bVar = this.f10836c;
        if (bVar == null) {
            throw new IllegalStateException(this.f10837d ? "Should not access delegate after delegate has been closed." : "Should not access delegate before interpreter has been constructed.");
        }
        return ((NnApiDelegateImpl) bVar).f10910b;
    }

    @Override // d.a.a.b, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b bVar = this.f10836c;
        if (bVar != null) {
            ((NnApiDelegateImpl) bVar).close();
            this.f10836c = null;
        }
    }
}
