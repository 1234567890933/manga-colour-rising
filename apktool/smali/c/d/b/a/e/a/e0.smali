.class public abstract Lc/d/b/a/e/a/e0;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f0;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0

    const/4 p4, 0x1

    if-eq p1, p4, :cond_3

    const/4 p2, 0x2

    if-eq p1, p2, :cond_2

    const/4 p2, 0x3

    if-eq p1, p2, :cond_1

    const/4 p2, 0x4

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/b;

    goto :goto_0

    :cond_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/b;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/b;->b:Lc/d/b/a/a/k;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lc/d/b/a/a/k;->a()V

    goto :goto_0

    .line 2
    :cond_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/b;

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/b;->b:Lc/d/b/a/a/k;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lc/d/b/a/a/k;->c()V

    goto :goto_0

    .line 4
    :cond_3
    sget-object p1, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xr2;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/b;

    .line 5
    iget-object p2, p2, Lc/d/b/a/e/a/b;->b:Lc/d/b/a/a/k;

    if-eqz p2, :cond_4

    invoke-virtual {p1}, Lc/d/b/a/e/a/xr2;->t()Lc/d/b/a/a/a;

    move-result-object p1

    invoke-virtual {p2, p1}, Lc/d/b/a/a/k;->b(Lc/d/b/a/a/a;)V

    .line 6
    :cond_4
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return p4
.end method
