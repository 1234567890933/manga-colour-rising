package c.d.b.b.o;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface d<S> extends Parcelable {
    String d(Context context);

    int g(Context context);

    Collection<b.i.i.b<Long, Long>> j();

    boolean m();

    Collection<Long> o();

    S p();

    void r(long j);

    View s(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, w<S> wVar);
}
