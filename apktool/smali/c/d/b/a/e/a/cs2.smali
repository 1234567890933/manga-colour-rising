.class public final Lc/d/b/a/e/a/cs2;
.super Lc/d/b/a/c/c;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/c/c<",
        "Lc/d/b/a/e/a/u;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.AdManagerCreatorImpl"

    invoke-direct {p0, v0}, Lc/d/b/a/c/c;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Landroid/os/IBinder;)Ljava/lang/Object;
    .locals 2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const-string v0, "com.google.android.gms.ads.internal.client.IAdManagerCreator"

    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/u;

    if-eqz v1, :cond_1

    move-object p1, v0

    check-cast p1, Lc/d/b/a/e/a/u;

    goto :goto_0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/u;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/u;-><init>(Landroid/os/IBinder;)V

    move-object p1, v0

    :goto_0
    return-object p1
.end method

.method public final c(Landroid/content/Context;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/t;
    .locals 8

    const/4 v0, 0x0

    .line 1
    :try_start_0
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-virtual {p0, p1}, Lc/d/b/a/c/c;->b(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Lc/d/b/a/e/a/u;

    const v6, 0xc8a7ad0

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move v7, p5

    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/u;->P1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;II)Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    const-string p2, "com.google.android.gms.ads.internal.client.IAdManager"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p3, p2, Lc/d/b/a/e/a/t;

    if-eqz p3, :cond_1

    check-cast p2, Lc/d/b/a/e/a/t;

    :goto_0
    move-object v0, p2

    goto :goto_1

    :cond_1
    new-instance p2, Lc/d/b/a/e/a/r;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/r;-><init>(Landroid/os/IBinder;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lc/d/b/a/c/c$a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :goto_1
    return-object v0

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    :goto_2
    const-string p2, "Could not create remote AdManager."

    invoke-static {p2, p1}, Lb/v/c;->k1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method
