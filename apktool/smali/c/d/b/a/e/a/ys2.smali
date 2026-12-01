.class public final Lc/d/b/a/e/a/ys2;
.super Lc/d/b/a/e/a/bt2;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bt2<",
        "Lc/d/b/a/e/a/p;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lc/d/b/a/e/a/xc;

.field public final synthetic e:Lc/d/b/a/e/a/at2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/at2;Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/xc;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ys2;->e:Lc/d/b/a/e/a/at2;

    iput-object p2, p0, Lc/d/b/a/e/a/ys2;->b:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/ys2;->c:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/ys2;->d:Lc/d/b/a/e/a/xc;

    invoke-direct {p0}, Lc/d/b/a/e/a/bt2;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ys2;->b:Landroid/content/Context;

    const-string v1, "native_ad"

    invoke-static {v0, v1}, Lc/d/b/a/e/a/at2;->b(Landroid/content/Context;Ljava/lang/String;)V

    new-instance v0, Lc/d/b/a/e/a/t1;

    invoke-direct {v0}, Lc/d/b/a/e/a/t1;-><init>()V

    return-object v0
.end method

.method public final b()Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/ys2;->e:Lc/d/b/a/e/a/at2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/at2;->b:Lc/d/b/a/e/a/bs2;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/ys2;->b:Landroid/content/Context;

    iget-object v2, p0, Lc/d/b/a/e/a/ys2;->c:Ljava/lang/String;

    iget-object v3, p0, Lc/d/b/a/e/a/ys2;->d:Lc/d/b/a/e/a/xc;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, 0x0

    .line 4
    :try_start_0
    new-instance v5, Lc/d/b/a/c/b;

    invoke-direct {v5, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 5
    invoke-virtual {v0, v1}, Lc/d/b/a/c/c;->b(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/q;

    const v1, 0xc8a7ad0

    invoke-virtual {v0, v5, v2, v3, v1}, Lc/d/b/a/e/a/q;->P1(Lc/d/b/a/c/a;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    const-string v1, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder"

    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, Lc/d/b/a/e/a/p;

    if-eqz v2, :cond_1

    check-cast v1, Lc/d/b/a/e/a/p;

    :goto_0
    move-object v4, v1

    goto :goto_2

    :cond_1
    new-instance v1, Lc/d/b/a/e/a/n;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/n;-><init>(Landroid/os/IBinder;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lc/d/b/a/c/c$a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    :goto_1
    const-string v1, "Could not create remote builder for AdLoader."

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-object v4
.end method

.method public final c(Lc/d/b/a/e/a/b0;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ys2;->b:Landroid/content/Context;

    .line 1
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/ys2;->c:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/ys2;->d:Lc/d/b/a/e/a/xc;

    const v3, 0xc8a7ad0

    invoke-interface {p1, v1, v0, v2, v3}, Lc/d/b/a/e/a/b0;->V0(Lc/d/b/a/c/a;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/p;

    move-result-object p1

    return-object p1
.end method
