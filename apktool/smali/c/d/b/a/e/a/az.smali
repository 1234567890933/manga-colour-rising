.class public final synthetic Lc/d/b/a/e/a/az;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/bz;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bz;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/az;->b:Lc/d/b/a/e/a/bz;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/az;->b:Lc/d/b/a/e/a/bz;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/bz;->n:Lc/d/b/a/e/a/ue0;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->d:Lc/d/b/a/e/a/o6;

    if-nez v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/bz;->p:Lc/d/b/a/e/a/m92;

    invoke-interface {v2}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/t;

    iget-object v0, v0, Lc/d/b/a/e/a/bz;->i:Landroid/content/Context;

    .line 4
    new-instance v3, Lc/d/b/a/c/b;

    invoke-direct {v3, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 5
    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/o6;->v2(Lc/d/b/a/e/a/t;Lc/d/b/a/c/a;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "RemoteException when notifyAdLoad is called"

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
