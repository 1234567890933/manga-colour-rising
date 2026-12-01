package b.a.e;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f375a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Integer, String> f376b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, Integer> f377c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, c> f378d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<String> f379e = new ArrayList<>();
    public final transient Map<String, b<?>> f = new HashMap();
    public final Map<String, Object> g = new HashMap();
    public final Bundle h = new Bundle();

    /* JADX INFO: Add missing generic type declarations: [I] */
    public class a<I> extends b.a.e.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f380a;

        public a(String str, int i, b.a.e.f.a aVar) {
            this.f380a = str;
        }

        @Override // b.a.e.c
        public void a() {
            d.this.c(this.f380a);
        }
    }

    public static class b<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b.a.e.b<O> f382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.a.e.f.a<?, O> f383b;

        public b(b.a.e.b<O> bVar, b.a.e.f.a<?, O> aVar) {
            this.f382a = bVar;
            this.f383b = aVar;
        }
    }

    public static class c {
    }

    public final boolean a(int i, int i2, Intent intent) {
        b.a.e.b<?> bVar;
        String str = this.f376b.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.f379e.remove(str);
        b<?> bVar2 = this.f.get(str);
        if (bVar2 != null && (bVar = bVar2.f382a) != null) {
            bVar.a(bVar2.f383b.a(i2, intent));
            return true;
        }
        this.g.remove(str);
        this.h.putParcelable(str, new b.a.e.a(i2, intent));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> b.a.e.c<I> b(String str, b.a.e.f.a<I, O> aVar, b.a.e.b<O> bVar) {
        int iIntValue;
        Integer num = this.f377c.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int iNextInt = this.f375a.nextInt(2147418112);
            while (true) {
                iIntValue = iNextInt + 65536;
                if (!this.f376b.containsKey(Integer.valueOf(iIntValue))) {
                    break;
                }
                iNextInt = this.f375a.nextInt(2147418112);
            }
            this.f376b.put(Integer.valueOf(iIntValue), str);
            this.f377c.put(str, Integer.valueOf(iIntValue));
        }
        this.f.put(str, new b<>(bVar, aVar));
        if (this.g.containsKey(str)) {
            Object obj = this.g.get(str);
            this.g.remove(str);
            bVar.a(obj);
        }
        b.a.e.a aVar2 = (b.a.e.a) this.h.getParcelable(str);
        if (aVar2 != null) {
            this.h.remove(str);
            bVar.a(aVar.a(aVar2.f373b, aVar2.f374c));
        }
        return new a(str, iIntValue, aVar);
    }

    public final void c(String str) {
        Integer numRemove;
        if (!this.f379e.contains(str) && (numRemove = this.f377c.remove(str)) != null) {
            this.f376b.remove(numRemove);
        }
        this.f.remove(str);
        if (this.g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.g.get(str));
            this.g.remove(str);
        }
        if (this.h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.h.getParcelable(str));
            this.h.remove(str);
        }
        if (this.f378d.get(str) != null) {
            throw null;
        }
    }
}
