package b.i.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0026a f1426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1427c;

    /* JADX INFO: renamed from: b.i.f.a$a, reason: collision with other inner class name */
    public interface InterfaceC0026a {
        void a();
    }

    public void a() {
        synchronized (this) {
            if (this.f1425a) {
                return;
            }
            this.f1425a = true;
            this.f1427c = true;
            InterfaceC0026a interfaceC0026a = this.f1426b;
            if (interfaceC0026a != null) {
                try {
                    interfaceC0026a.a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f1427c = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                this.f1427c = false;
                notifyAll();
            }
        }
    }

    public void b(InterfaceC0026a interfaceC0026a) {
        synchronized (this) {
            while (this.f1427c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f1426b == interfaceC0026a) {
                return;
            }
            this.f1426b = interfaceC0026a;
            if (this.f1425a) {
                interfaceC0026a.a();
            }
        }
    }
}
