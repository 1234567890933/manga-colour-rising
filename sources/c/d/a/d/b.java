package c.d.a.d;

import androidx.annotation.RecentlyNonNull;
import c.d.a.d.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface b<ADDITIONAL_PARAMETERS, SERVER_PARAMETERS extends e> {
    void destroy();

    @RecentlyNonNull
    Class<ADDITIONAL_PARAMETERS> getAdditionalParametersType();

    @RecentlyNonNull
    Class<SERVER_PARAMETERS> getServerParametersType();
}
