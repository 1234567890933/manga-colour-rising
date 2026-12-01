package org.tensorflow.lite.support.label;

import c.a.a.a.a;
import java.util.Objects;
import org.tensorflow.lite.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection
public final class Category {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10914d;

    @UsedByReflection
    public Category(String str, float f) {
        this.f10912b = str;
        this.f10913c = "";
        this.f10914d = f;
        this.f10911a = -1;
    }

    public Category(String str, String str2, float f, int i) {
        this.f10912b = str;
        this.f10913c = str2;
        this.f10914d = f;
        this.f10911a = i;
    }

    @UsedByReflection
    public static Category create(String str, String str2, float f) {
        return new Category(str, str2, f, -1);
    }

    @UsedByReflection
    public static Category create(String str, String str2, float f, int i) {
        return new Category(str, str2, f, i);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Category)) {
            return false;
        }
        Category category = (Category) obj;
        return category.f10912b.equals(this.f10912b) && category.f10913c.equals(this.f10913c) && Math.abs(category.f10914d - this.f10914d) < 1.0E-6f && category.f10911a == this.f10911a;
    }

    public int hashCode() {
        return Objects.hash(this.f10912b, this.f10913c, Float.valueOf(this.f10914d), Integer.valueOf(this.f10911a));
    }

    public String toString() {
        StringBuilder sbJ = a.j("<Category \"");
        sbJ.append(this.f10912b);
        sbJ.append("\" (displayName=");
        sbJ.append(this.f10913c);
        sbJ.append(" score=");
        sbJ.append(this.f10914d);
        sbJ.append(" index=");
        sbJ.append(this.f10911a);
        sbJ.append(")>");
        return sbJ.toString();
    }
}
