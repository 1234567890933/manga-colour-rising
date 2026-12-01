package b.b.i;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextClassifier f1096b;

    public y(TextView textView) {
        this.f1095a = textView;
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1096b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1095a.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }
}
