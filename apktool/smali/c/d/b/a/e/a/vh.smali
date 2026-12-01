.class public abstract Lc/d/b/a/e/a/vh;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/wh;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2

    const/4 p4, 0x1

    if-eq p1, p4, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    sget-object p1, Lc/d/b/a/a/v/b/r;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/a/v/b/r;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/ir0;

    .line 1
    iget-object p2, p2, Lc/d/b/a/e/a/ir0;->b:Lc/d/b/a/e/a/jr0;

    iget-object p2, p2, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v0, Lc/d/b/a/a/v/b/q;

    iget-object v1, p1, Lc/d/b/a/a/v/b/r;->b:Ljava/lang/String;

    iget p1, p1, Lc/d/b/a/a/v/b/r;->c:I

    invoke-direct {v0, v1, p1}, Lc/d/b/a/a/v/b/q;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    goto :goto_0

    .line 2
    :cond_1
    sget-object p1, Landroid/os/ParcelFileDescriptor;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/ParcelFileDescriptor;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/ir0;

    .line 3
    iget-object p2, p2, Lc/d/b/a/e/a/ir0;->b:Lc/d/b/a/e/a/jr0;

    iget-object p2, p2, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v0, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    invoke-direct {v0, p1}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    .line 4
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return p4
.end method
