.class public final Lc/d/b/a/e/d/jc;
.super Lc/d/b/a/e/d/a;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/hc;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.measurement.api.internal.IBundleReceiver"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/d/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final I(Landroid/os/Bundle;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/d/a;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lc/d/b/a/e/d/v;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/d/a;->J1(ILandroid/os/Parcel;)V

    return-void
.end method
