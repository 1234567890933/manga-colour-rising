.class public final Lc/d/b/a/e/a/lh;
.super Lc/d/b/a/a/v/e;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/a/v/e<",
        "Lc/d/b/a/e/a/sh;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;)V
    .locals 6

    invoke-static {p1}, Lc/d/b/a/e/a/li;->a(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v1

    const/16 v3, 0x8

    move-object v0, p0

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/a/v/e;-><init>(Landroid/content/Context;Landroid/os/Looper;ILc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Landroid/os/IBinder;)Landroid/os/IInterface;
    .locals 2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const-string v0, "com.google.android.gms.ads.internal.request.IAdRequestService"

    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/sh;

    if-eqz v1, :cond_1

    move-object p1, v0

    check-cast p1, Lc/d/b/a/e/a/sh;

    goto :goto_0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/qh;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/qh;-><init>(Landroid/os/IBinder;)V

    move-object p1, v0

    :goto_0
    return-object p1
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.request.IAdRequestService"

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    const-string v0, "com.google.android.gms.ads.service.START"

    return-object v0
.end method

.method public final p()Lc/d/b/a/e/a/sh;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->f()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/sh;

    return-object v0
.end method
