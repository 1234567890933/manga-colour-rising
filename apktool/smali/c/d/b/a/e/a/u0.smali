.class public abstract Lc/d/b/a/e/a/u0;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/v0;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.client.IOnPaidEventListener"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public static D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/v0;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const-string v0, "com.google.android.gms.ads.internal.client.IOnPaidEventListener"

    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/v0;

    if-eqz v1, :cond_1

    check-cast v0, Lc/d/b/a/e/a/v0;

    return-object v0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/t0;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/t0;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0

    const/4 p4, 0x1

    if-ne p1, p4, :cond_0

    sget-object p1, Lc/d/b/a/e/a/js2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/js2;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/x1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/x1;->i1(Lc/d/b/a/e/a/js2;)V

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return p4

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
