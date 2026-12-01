.class public abstract Lc/d/b/a/e/a/ag;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/bg;


# static fields
.field public static final synthetic b:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.offline.IOfflineUtils"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2

    const/4 p4, 0x1

    if-eq p1, p4, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 p2, 0x3

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/dv0;

    .line 1
    iget-object p2, p1, Lc/d/b/a/e/a/dv0;->f:Lc/d/b/a/e/a/uu0;

    iget-object p1, p1, Lc/d/b/a/e/a/dv0;->e:Lc/d/b/a/e/a/sm;

    new-instance v0, Lc/d/b/a/e/a/ou0;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/ou0;-><init>(Lc/d/b/a/e/a/sm;)V

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/uu0;->a(Lc/d/b/a/e/a/gj1;)V

    goto :goto_0

    .line 2
    :cond_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    move-object v1, p0

    check-cast v1, Lc/d/b/a/e/a/dv0;

    invoke-virtual {v1, p1, v0, p2}, Lc/d/b/a/e/a/dv0;->p0(Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    sget-object p1, Landroid/content/Intent;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/content/Intent;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/dv0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/dv0;->l0(Landroid/content/Intent;)V

    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return p4
.end method
