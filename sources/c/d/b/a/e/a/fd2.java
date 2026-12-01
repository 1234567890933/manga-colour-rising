package c.d.b.a.e.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fd2 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gd2 f4533a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd2(gd2 gd2Var, Looper looper) {
        super(looper);
        this.f4533a = gd2Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        gd2 gd2Var = this.f4533a;
        Objects.requireNonNull(gd2Var);
        switch (message.what) {
            case 0:
                gd2Var.m--;
                return;
            case 1:
                gd2Var.k = message.arg1;
                Iterator<dd2> it = gd2Var.f.iterator();
                while (it.hasNext()) {
                    it.next().g(gd2Var.j, gd2Var.k);
                }
                return;
            case 2:
                gd2Var.n = message.arg1 != 0;
                Iterator<dd2> it2 = gd2Var.f.iterator();
                while (it2.hasNext()) {
                    it2.next().l0(gd2Var.n);
                }
                return;
            case 3:
                if (gd2Var.m == 0) {
                    ej2 ej2Var = (ej2) message.obj;
                    gd2Var.i = true;
                    gd2Var.q = ej2Var.f4342a;
                    gd2Var.r = ej2Var.f4343b;
                    aj2 aj2Var = gd2Var.f4747b;
                    Object obj = ej2Var.f4344c;
                    Objects.requireNonNull(aj2Var);
                    Iterator<dd2> it3 = gd2Var.f.iterator();
                    while (it3.hasNext()) {
                        it3.next().c(gd2Var.q, gd2Var.r);
                    }
                    return;
                }
                return;
            case 4:
                int i = gd2Var.l - 1;
                gd2Var.l = i;
                if (i == 0) {
                    gd2Var.t = (id2) message.obj;
                    if (message.arg1 != 0) {
                        Iterator<dd2> it4 = gd2Var.f.iterator();
                        while (it4.hasNext()) {
                            it4.next().d();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (gd2Var.l == 0) {
                    gd2Var.t = (id2) message.obj;
                    Iterator<dd2> it5 = gd2Var.f.iterator();
                    while (it5.hasNext()) {
                        it5.next().d();
                    }
                    return;
                }
                return;
            case 6:
                kd2 kd2Var = (kd2) message.obj;
                gd2Var.l -= kd2Var.f5611d;
                if (gd2Var.m == 0) {
                    gd2Var.o = kd2Var.f5608a;
                    gd2Var.p = kd2Var.f5609b;
                    gd2Var.t = kd2Var.f5610c;
                    Iterator<dd2> it6 = gd2Var.f.iterator();
                    while (it6.hasNext()) {
                        it6.next().b(gd2Var.o, gd2Var.p);
                    }
                    return;
                }
                return;
            case 7:
                rd2 rd2Var = (rd2) message.obj;
                if (gd2Var.s.equals(rd2Var)) {
                    return;
                }
                gd2Var.s = rd2Var;
                Iterator<dd2> it7 = gd2Var.f.iterator();
                while (it7.hasNext()) {
                    it7.next().a(rd2Var);
                }
                return;
            case 8:
                cd2 cd2Var = (cd2) message.obj;
                Iterator<dd2> it8 = gd2Var.f.iterator();
                while (it8.hasNext()) {
                    it8.next().f(cd2Var);
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }
}
