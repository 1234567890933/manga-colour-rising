.class public abstract Lc/d/b/a/e/a/dj;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ej;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return p1

    :pswitch_0
    sget-object p1, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xr2;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/go0;

    .line 1
    iget-object p2, p2, Lc/d/b/a/e/a/go0;->b:Lc/d/b/a/e/a/ho0;

    .line 2
    iget-object p4, p2, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 3
    iget-wide v0, p2, Lc/d/b/a/e/a/ho0;->a:J

    .line 4
    iget p1, p1, Lc/d/b/a/e/a/xr2;->b:I

    invoke-virtual {p4, v0, v1, p1}, Lc/d/b/a/e/a/yn0;->d(JI)V

    goto :goto_1

    .line 5
    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/go0;

    .line 6
    iget-object p2, p2, Lc/d/b/a/e/a/go0;->b:Lc/d/b/a/e/a/ho0;

    .line 7
    iget-object p4, p2, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 8
    iget-wide v0, p2, Lc/d/b/a/e/a/ho0;->a:J

    .line 9
    invoke-virtual {p4, v0, v1, p1}, Lc/d/b/a/e/a/yn0;->d(JI)V

    goto :goto_1

    .line 10
    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const-string p2, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/aj;

    if-eqz p4, :cond_1

    move-object p1, p2

    check-cast p1, Lc/d/b/a/e/a/aj;

    goto :goto_0

    :cond_1
    new-instance p2, Lc/d/b/a/e/a/zi;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/zi;-><init>(Landroid/os/IBinder;)V

    move-object p1, p2

    :goto_0
    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/go0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/go0;->G2(Lc/d/b/a/e/a/aj;)V

    goto :goto_1

    :pswitch_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/go0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/go0;->d()V

    goto :goto_1

    :pswitch_4
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/go0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/go0;->c()V

    :goto_1
    :pswitch_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    const/4 p1, 0x1

    return p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_5
    .end packed-switch
.end method
