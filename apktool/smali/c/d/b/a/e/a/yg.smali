.class public abstract Lc/d/b/a/e/a/yg;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/zg;


# direct methods
.method public static D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/zg;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const-string v0, "com.google.android.gms.ads.internal.query.IUpdateUrlsCallback"

    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/zg;

    if-eqz v1, :cond_1

    check-cast v0, Lc/d/b/a/e/a/zg;

    return-object v0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/xg;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/xg;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method
