package c.d.b.a.b.i;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t extends c.d.b.a.e.c.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f3335a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b bVar, Looper looper) {
        super(looper);
        this.f3335a = bVar;
    }

    public static final boolean a(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0156  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        TListener tlistener;
        if (this.f3335a.u.get() != message.arg1) {
            if (a(message)) {
                u uVar = (u) message.obj;
                uVar.a();
                uVar.c();
                return;
            }
            return;
        }
        int i = message.what;
        if (i != 1 && i != 7) {
            if (i == 4) {
                Objects.requireNonNull(this.f3335a);
            } else if (i == 5) {
            }
            if (!this.f3335a.j()) {
                u uVar2 = (u) message.obj;
                uVar2.a();
                uVar2.c();
                return;
            }
        } else if (!this.f3335a.j()) {
            u uVar3 = (u) message.obj;
            uVar3.a();
            uVar3.c();
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            b bVar = this.f3335a;
            bVar.r = new c.d.b.a.b.b(message.arg2);
            if (b.m(bVar)) {
                b bVar2 = this.f3335a;
                if (!bVar2.s) {
                    bVar2.o(3, null);
                    return;
                }
            }
            b bVar3 = this.f3335a;
            c.d.b.a.b.b bVar4 = bVar3.r;
            if (bVar4 == null) {
                bVar4 = new c.d.b.a.b.b(8);
            }
            ((b.d) bVar3.i).a(bVar4);
            Objects.requireNonNull(this.f3335a);
            System.currentTimeMillis();
            return;
        }
        if (i2 == 5) {
            b bVar5 = this.f3335a;
            c.d.b.a.b.b bVar6 = bVar5.r;
            if (bVar6 == null) {
                bVar6 = new c.d.b.a.b.b(8);
            }
            ((b.d) bVar5.i).a(bVar6);
            Objects.requireNonNull(this.f3335a);
            System.currentTimeMillis();
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            ((b.d) this.f3335a.i).a(new c.d.b.a.b.b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null));
            Objects.requireNonNull(this.f3335a);
            System.currentTimeMillis();
            return;
        }
        if (i2 == 6) {
            this.f3335a.o(5, null);
            b.a aVar = this.f3335a.n;
            if (aVar != null) {
                aVar.a(message.arg2);
            }
            Objects.requireNonNull(this.f3335a);
            System.currentTimeMillis();
            b.n(this.f3335a, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.f3335a.i()) {
            u uVar4 = (u) message.obj;
            uVar4.a();
            uVar4.c();
            return;
        }
        if (!a(message)) {
            Log.wtf("GmsClient", c.a.a.a.a.o(45, "Don't know how to handle message: ", message.what), new Exception());
            return;
        }
        u uVar5 = (u) message.obj;
        synchronized (uVar5) {
            tlistener = uVar5.f3336a;
            if (uVar5.f3337b) {
                String strValueOf = String.valueOf(uVar5);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                sb.append("Callback proxy ");
                sb.append(strValueOf);
                sb.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb.toString());
            }
        }
        if (tlistener != 0) {
            try {
                uVar5.b(tlistener);
            } catch (RuntimeException e2) {
                throw e2;
            }
        }
        synchronized (uVar5) {
            uVar5.f3337b = true;
        }
        uVar5.c();
    }
}
