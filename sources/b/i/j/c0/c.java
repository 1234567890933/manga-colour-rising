package b.i.j.c0;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import b.b.i.t;
import b.i.j.p;

/* JADX INFO: loaded from: classes.dex */
public class c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f1545a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InputConnection inputConnection, boolean z, d dVar) {
        super(inputConnection, z);
        this.f1545a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d8  */
    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) throws Throwable {
        boolean z;
        ResultReceiver resultReceiver;
        b.i.j.c.a aVar;
        d dVar = this.f1545a;
        int i = Build.VERSION.SDK_INT;
        int i2 = 0;
        if (bundle != null) {
            if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                z = false;
            } else if (TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                z = true;
            }
            try {
                resultReceiver = (ResultReceiver) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
                try {
                    Uri uri = (Uri) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
                    ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
                    Uri uri2 = (Uri) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
                    int i3 = bundle.getInt(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
                    Bundle bundle2 = (Bundle) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
                    if (uri != null && clipDescription != null) {
                        e.c aVar2 = i >= 25 ? new e.a(uri, clipDescription, uri2) : new e.b(uri, clipDescription, uri2);
                        t tVar = (t) dVar;
                        if (i < 25 || (i3 & 1) == 0) {
                            aVar = new b.i.j.c.a(new ClipData(aVar2.a(), new ClipData.Item(aVar2.c())), 2);
                            aVar.f1541d = aVar2.e();
                            aVar.f1542e = bundle2;
                            if (p.l(tVar.f1060a, new b.i.j.c(aVar)) == null) {
                                i2 = 1;
                            }
                        } else {
                            try {
                                aVar2.d();
                                InputContentInfo inputContentInfo = (InputContentInfo) aVar2.b();
                                bundle2 = bundle2 == null ? new Bundle() : new Bundle(bundle2);
                                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
                                aVar = new b.i.j.c.a(new ClipData(aVar2.a(), new ClipData.Item(aVar2.c())), 2);
                                aVar.f1541d = aVar2.e();
                                aVar.f1542e = bundle2;
                                if (p.l(tVar.f1060a, new b.i.j.c(aVar)) == null) {
                                    i2 = 1;
                                }
                            } catch (Exception e2) {
                                Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e2);
                            }
                        }
                    }
                    if (resultReceiver != null) {
                        resultReceiver.send(i2, null);
                    }
                } catch (Throwable th) {
                    th = th;
                    if (resultReceiver != null) {
                        resultReceiver.send(0, null);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                resultReceiver = null;
            }
        }
        if (i2 != 0) {
            return true;
        }
        return super.performPrivateCommand(str, bundle);
    }
}
