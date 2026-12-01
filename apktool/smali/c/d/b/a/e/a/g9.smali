.class public final Lc/d/b/a/e/a/g9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/is1<",
        "Lc/d/b/a/e/a/e9;",
        "Landroid/os/ParcelFileDescriptor;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/z8;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/z8;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/g9;->a:Lc/d/b/a/e/a/z8;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 5

    check-cast p1, Lc/d/b/a/e/a/e9;

    new-instance v0, Lc/d/b/a/e/a/dn;

    invoke-direct {v0}, Lc/d/b/a/e/a/dn;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/g9;->a:Lc/d/b/a/e/a/z8;

    new-instance v2, Lc/d/b/a/e/a/f9;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/f9;-><init>(Lc/d/b/a/e/a/dn;)V

    .line 1
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v3

    invoke-static {v3, v1}, Lc/d/b/a/e/a/vc2;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v3, v2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 2
    :try_start_0
    iget-object p1, p1, Lc/d/b/a/e/a/tc2;->b:Landroid/os/IBinder;

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v4, 0x1

    invoke-interface {p1, v1, v3, v2, v4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    return-object v0

    :catchall_0
    move-exception p1

    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    throw p1
.end method
