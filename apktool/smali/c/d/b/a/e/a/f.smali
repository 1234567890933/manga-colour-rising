.class public abstract Lc/d/b/a/e/a/f;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/g;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.client.IAdListener"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return p1

    :pswitch_0
    sget-object p1, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xr2;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/g;->a0(Lc/d/b/a/e/a/xr2;)V

    goto :goto_0

    :pswitch_1
    invoke-interface {p0}, Lc/d/b/a/e/a/g;->i()V

    goto :goto_0

    :pswitch_2
    invoke-interface {p0}, Lc/d/b/a/e/a/g;->f()V

    goto :goto_0

    :pswitch_3
    invoke-interface {p0}, Lc/d/b/a/e/a/g;->g()V

    goto :goto_0

    :pswitch_4
    invoke-interface {p0}, Lc/d/b/a/e/a/g;->d()V

    goto :goto_0

    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/g;->L(I)V

    goto :goto_0

    :pswitch_6
    invoke-interface {p0}, Lc/d/b/a/e/a/g;->a()V

    :goto_0
    :pswitch_7
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    const/4 p1, 0x1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_7
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
