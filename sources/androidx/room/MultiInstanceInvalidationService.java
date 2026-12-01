package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import b.s.c;
import b.s.d;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f297b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, String> f298c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RemoteCallbackList<c> f299d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f300e = new b();

    public class a extends RemoteCallbackList<c> {
        public a() {
        }

        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(IInterface iInterface, Object obj) {
            MultiInstanceInvalidationService.this.f298c.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    }

    public class b extends d {
        public b() {
        }

        public void J1(c cVar, int i) {
            synchronized (MultiInstanceInvalidationService.this.f299d) {
                MultiInstanceInvalidationService.this.f299d.unregister(cVar);
                MultiInstanceInvalidationService.this.f298c.remove(Integer.valueOf(i));
            }
        }

        public void X(int i, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f299d) {
                try {
                    String str = MultiInstanceInvalidationService.this.f298c.get(Integer.valueOf(i));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = MultiInstanceInvalidationService.this.f299d.beginBroadcast();
                    for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                        try {
                            int iIntValue = ((Integer) MultiInstanceInvalidationService.this.f299d.getBroadcastCookie(i2)).intValue();
                            String str2 = MultiInstanceInvalidationService.this.f298c.get(Integer.valueOf(iIntValue));
                            if (i != iIntValue && str.equals(str2)) {
                                try {
                                    ((c) MultiInstanceInvalidationService.this.f299d.getBroadcastItem(i2)).v1(strArr);
                                } catch (RemoteException e2) {
                                    Log.w("ROOM", "Error invoking a remote callback", e2);
                                }
                            }
                        } catch (Throwable th) {
                            MultiInstanceInvalidationService.this.f299d.finishBroadcast();
                            throw th;
                        }
                    }
                    MultiInstanceInvalidationService.this.f299d.finishBroadcast();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public int h0(c cVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f299d) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i = multiInstanceInvalidationService.f297b + 1;
                multiInstanceInvalidationService.f297b = i;
                if (multiInstanceInvalidationService.f299d.register(cVar, Integer.valueOf(i))) {
                    MultiInstanceInvalidationService.this.f298c.put(Integer.valueOf(i), str);
                    return i;
                }
                MultiInstanceInvalidationService.this.f297b--;
                return 0;
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f300e;
    }
}
