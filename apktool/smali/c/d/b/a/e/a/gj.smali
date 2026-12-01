.class public abstract Lc/d/b/a/e/a/gj;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hj;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 3

    const/4 p4, 0x1

    if-eq p1, p4, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xr2;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/fo0;

    .line 1
    iget-object p2, p2, Lc/d/b/a/e/a/fo0;->b:Lc/d/b/a/e/a/ho0;

    .line 2
    iget-object v0, p2, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 3
    iget-wide v1, p2, Lc/d/b/a/e/a/ho0;->a:J

    .line 4
    iget p1, p1, Lc/d/b/a/e/a/xr2;->b:I

    invoke-virtual {v0, v1, v2, p1}, Lc/d/b/a/e/a/yn0;->c(JI)V

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/fo0;

    .line 6
    iget-object p2, p2, Lc/d/b/a/e/a/fo0;->b:Lc/d/b/a/e/a/ho0;

    .line 7
    iget-object v0, p2, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 8
    iget-wide v1, p2, Lc/d/b/a/e/a/ho0;->a:J

    .line 9
    invoke-virtual {v0, v1, v2, p1}, Lc/d/b/a/e/a/yn0;->c(JI)V

    goto :goto_0

    .line 10
    :cond_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/fo0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/fo0;->c()V

    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return p4
.end method
