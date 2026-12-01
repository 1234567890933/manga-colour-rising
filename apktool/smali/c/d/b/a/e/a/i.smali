.class public abstract Lc/d/b/a/e/a/i;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/j;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.client.IAdLoadCallback"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 1

    const/4 p4, 0x1

    if-eq p1, p4, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xr2;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/as2;

    .line 1
    iget-object p2, p2, Lc/d/b/a/e/a/as2;->b:Lc/d/b/a/a/w/b;

    if-eqz p2, :cond_2

    invoke-virtual {p1}, Lc/d/b/a/e/a/xr2;->u()Lc/d/b/a/a/l;

    move-result-object p1

    invoke-virtual {p2, p1}, Lc/d/b/a/a/w/b;->a(Lc/d/b/a/a/l;)V

    goto :goto_0

    .line 2
    :cond_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/as2;

    .line 3
    iget-object p2, p1, Lc/d/b/a/e/a/as2;->b:Lc/d/b/a/a/w/b;

    if-eqz p2, :cond_2

    iget-object p1, p1, Lc/d/b/a/e/a/as2;->c:Ljava/lang/Object;

    if-eqz p1, :cond_2

    invoke-virtual {p2, p1}, Lc/d/b/a/a/w/b;->b(Ljava/lang/Object;)V

    .line 4
    :cond_2
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return p4
.end method
