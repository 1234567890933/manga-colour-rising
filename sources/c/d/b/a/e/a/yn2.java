package c.d.b.a.e.a;

import android.os.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class yn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final co2 f8588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public final lp2 f8589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8590c;

    public yn2() {
        this.f8589b = np2.y();
        this.f8590c = false;
        this.f8588a = new co2();
    }

    public yn2(co2 co2Var) {
        this.f8589b = np2.y();
        this.f8588a = co2Var;
        this.f8590c = ((Boolean) ct2.j.f.a(w2.I2)).booleanValue();
    }

    public final synchronized void a(zn2 zn2Var) {
        if (this.f8590c) {
            if (((Boolean) ct2.j.f.a(w2.J2)).booleanValue()) {
                d(zn2Var);
            } else {
                c(zn2Var);
            }
        }
    }

    public final synchronized void b(xn2 xn2Var) {
        if (this.f8590c) {
            try {
                xn2Var.a(this.f8589b);
            } catch (NullPointerException e2) {
                am amVar = c.d.b.a.a.v.u.B.g;
                ih.c(amVar.f3527e, amVar.f).a(e2, "AdMobClearcutLogger.modify");
            }
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final synchronized void c(c.d.b.a.e.a.zn2 r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            c.d.b.a.e.a.lp2 r0 = r8.f8589b     // Catch: java.lang.Throwable -> Lb6
            boolean r1 = r0.f7627d     // Catch: java.lang.Throwable -> Lb6
            r2 = 0
            if (r1 == 0) goto Ld
            r0.g()     // Catch: java.lang.Throwable -> Lb6
            r0.f7627d = r2     // Catch: java.lang.Throwable -> Lb6
        Ld:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c     // Catch: java.lang.Throwable -> Lb6
            c.d.b.a.e.a.np2 r1 = (c.d.b.a.e.a.np2) r1     // Catch: java.lang.Throwable -> Lb6
            c.d.b.a.e.a.np2.C(r1)     // Catch: java.lang.Throwable -> Lb6
            java.util.List r1 = c.d.b.a.e.a.w2.c()     // Catch: java.lang.Throwable -> Lb6
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb6
            r3.<init>()     // Catch: java.lang.Throwable -> Lb6
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb6
        L23:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb6
            if (r4 == 0) goto L4b
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r5 = ","
            java.lang.String[] r4 = r4.split(r5)     // Catch: java.lang.Throwable -> Lb6
            int r5 = r4.length     // Catch: java.lang.Throwable -> Lb6
            r6 = r2
        L37:
            if (r6 >= r5) goto L23
            r7 = r4[r6]     // Catch: java.lang.Throwable -> Lb6
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.NumberFormatException -> L43 java.lang.Throwable -> Lb6
            r3.add(r7)     // Catch: java.lang.NumberFormatException -> L43 java.lang.Throwable -> Lb6
            goto L48
        L43:
            java.lang.String r7 = "Experiment ID is not a number"
            b.v.c.w0(r7)     // Catch: java.lang.Throwable -> Lb6
        L48:
            int r6 = r6 + 1
            goto L37
        L4b:
            boolean r1 = r0.f7627d     // Catch: java.lang.Throwable -> Lb6
            if (r1 == 0) goto L54
            r0.g()     // Catch: java.lang.Throwable -> Lb6
            r0.f7627d = r2     // Catch: java.lang.Throwable -> Lb6
        L54:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r0.f7626c     // Catch: java.lang.Throwable -> Lb6
            c.d.b.a.e.a.np2 r0 = (c.d.b.a.e.a.np2) r0     // Catch: java.lang.Throwable -> Lb6
            c.d.b.a.e.a.np2.B(r0, r3)     // Catch: java.lang.Throwable -> Lb6
            c.d.b.a.e.a.co2 r0 = r8.f8588a     // Catch: java.lang.Throwable -> Lb6
            c.d.b.a.e.a.lp2 r1 = r8.f8589b     // Catch: java.lang.Throwable -> Lb6
            c.d.b.a.e.a.x42 r1 = r1.i()     // Catch: java.lang.Throwable -> Lb6
            c.d.b.a.e.a.np2 r1 = (c.d.b.a.e.a.np2) r1     // Catch: java.lang.Throwable -> Lb6
            byte[] r1 = r1.E()     // Catch: java.lang.Throwable -> Lb6
            int r3 = r9.f8803b     // Catch: java.lang.Throwable -> Lb6
            boolean r4 = r0.f3954b     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            if (r4 == 0) goto L92
            c.d.b.a.e.a.yc2 r4 = r0.f3953a     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            r4.o1(r1)     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            c.d.b.a.e.a.yc2 r1 = r0.f3953a     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            r1.M0(r2)     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            c.d.b.a.e.a.yc2 r1 = r0.f3953a     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            r1.F1(r3)     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            c.d.b.a.e.a.yc2 r1 = r0.f3953a     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            r2 = 0
            r1.z0(r2)     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            c.d.b.a.e.a.yc2 r0 = r0.f3953a     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            r0.d()     // Catch: java.lang.Throwable -> L8a android.os.RemoteException -> L8c
            goto L92
        L8a:
            r9 = move-exception
            goto Lb5
        L8c:
            r0 = move-exception
            java.lang.String r1 = "Clearcut log failed"
            b.v.c.k1(r1, r0)     // Catch: java.lang.Throwable -> L8a
        L92:
            int r9 = r9.f8803b     // Catch: java.lang.Throwable -> Lb6
            r0 = 10
            java.lang.String r9 = java.lang.Integer.toString(r9, r0)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = "Logging Event with event code : "
            int r1 = r9.length()     // Catch: java.lang.Throwable -> Lb6
            if (r1 == 0) goto Lab
            java.lang.String r9 = r0.concat(r9)     // Catch: java.lang.Throwable -> Lb6
            goto Lb0
        Lab:
            java.lang.String r9 = new java.lang.String     // Catch: java.lang.Throwable -> Lb6
            r9.<init>(r0)     // Catch: java.lang.Throwable -> Lb6
        Lb0:
            b.v.c.w0(r9)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r8)
            return
        Lb5:
            throw r9     // Catch: java.lang.Throwable -> Lb6
        Lb6:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.yn2.c(c.d.b.a.e.a.zn2):void");
    }

    public final synchronized void d(zn2 zn2Var) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(externalStorageDirectory, "clearcut_events.txt"), true);
            try {
                try {
                    fileOutputStream.write(e(zn2Var).getBytes());
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                        b.v.c.w0("Could not close Clearcut output stream.");
                    }
                } catch (IOException unused2) {
                    b.v.c.w0("Could not write Clearcut to file.");
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                        b.v.c.w0("Could not close Clearcut output stream.");
                    }
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused4) {
                    b.v.c.w0("Could not close Clearcut output stream.");
                }
                throw th;
            }
        } catch (FileNotFoundException unused5) {
            b.v.c.w0("Could not find file for Clearcut");
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final synchronized java.lang.String e(c.d.b.a.e.a.zn2 r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L44
            r1 = 0
            c.d.b.a.e.a.lp2 r2 = r4.f8589b     // Catch: java.lang.Throwable -> L44
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r2.f7626c     // Catch: java.lang.Throwable -> L44
            c.d.b.a.e.a.np2 r2 = (c.d.b.a.e.a.np2) r2     // Catch: java.lang.Throwable -> L44
            java.lang.String r2 = r2.v()     // Catch: java.lang.Throwable -> L44
            r0[r1] = r2     // Catch: java.lang.Throwable -> L44
            r1 = 1
            c.d.b.a.a.v.u r2 = c.d.b.a.a.v.u.B     // Catch: java.lang.Throwable -> L44
            c.d.b.a.b.k.b r2 = r2.j     // Catch: java.lang.Throwable -> L44
            long r2 = r2.c()     // Catch: java.lang.Throwable -> L44
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L44
            r0[r1] = r2     // Catch: java.lang.Throwable -> L44
            r1 = 2
            int r5 = r5.f8803b     // Catch: java.lang.Throwable -> L44
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L44
            r0[r1] = r5     // Catch: java.lang.Throwable -> L44
            c.d.b.a.e.a.lp2 r5 = r4.f8589b     // Catch: java.lang.Throwable -> L44
            c.d.b.a.e.a.x42 r5 = r5.i()     // Catch: java.lang.Throwable -> L44
            c.d.b.a.e.a.np2 r5 = (c.d.b.a.e.a.np2) r5     // Catch: java.lang.Throwable -> L44
            byte[] r5 = r5.E()     // Catch: java.lang.Throwable -> L44
            r1 = 3
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r1)     // Catch: java.lang.Throwable -> L44
            r0[r1] = r5     // Catch: java.lang.Throwable -> L44
            java.lang.String r5 = "id=%s,timestamp=%s,event=%s,data=%s\n"
            java.lang.String r5 = java.lang.String.format(r5, r0)     // Catch: java.lang.Throwable -> L44
            monitor-exit(r4)
            return r5
        L44:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.yn2.e(c.d.b.a.e.a.zn2):java.lang.String");
    }
}
