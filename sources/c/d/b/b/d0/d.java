package c.d.b.b.d0;

import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.timepicker.TimePickerView;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d implements MaterialButtonToggleGroup.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TimePickerView f10016a;

    public d(TimePickerView timePickerView) {
        this.f10016a = timePickerView;
    }

    @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
    public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
        TimePickerView timePickerView = this.f10016a;
        int i2 = TimePickerView.y;
        Objects.requireNonNull(timePickerView);
    }
}
