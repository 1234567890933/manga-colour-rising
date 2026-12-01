.class public final Lc/d/b/a/f/b/c8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroid/os/Bundle;

.field public final synthetic c:Lc/d/b/a/f/b/ba;

.field public final synthetic d:Lc/d/b/a/f/b/s7;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/s7;Landroid/os/Bundle;Lc/d/b/a/f/b/ba;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/c8;->d:Lc/d/b/a/f/b/s7;

    iput-object p2, p0, Lc/d/b/a/f/b/c8;->b:Landroid/os/Bundle;

    iput-object p3, p0, Lc/d/b/a/f/b/c8;->c:Lc/d/b/a/f/b/ba;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/f/b/c8;->d:Lc/d/b/a/f/b/s7;

    .line 1
    iget-object v1, v0, Lc/d/b/a/f/b/s7;->d:Lc/d/b/a/f/b/k3;

    const-string v2, "Failed to send default event parameters to service"

    if-nez v1, :cond_0

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 4
    invoke-virtual {v0, v2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    return-void

    :cond_0
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/f/b/c8;->b:Landroid/os/Bundle;

    iget-object v3, p0, Lc/d/b/a/f/b/c8;->c:Lc/d/b/a/f/b/ba;

    invoke-interface {v1, v0, v3}, Lc/d/b/a/f/b/k3;->s2(Landroid/os/Bundle;Lc/d/b/a/f/b/ba;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    iget-object v1, p0, Lc/d/b/a/f/b/c8;->d:Lc/d/b/a/f/b/s7;

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 5
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 6
    invoke-virtual {v1, v2, v0}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
