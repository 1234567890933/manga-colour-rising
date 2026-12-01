.class public final Lc/d/b/a/f/b/u7;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Lc/d/b/a/f/b/ba;

.field public final synthetic f:Lc/d/b/a/e/d/hc;

.field public final synthetic g:Lc/d/b/a/f/b/s7;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/s7;Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/f/b/ba;Lc/d/b/a/e/d/hc;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/u7;->g:Lc/d/b/a/f/b/s7;

    iput-object p2, p0, Lc/d/b/a/f/b/u7;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/f/b/u7;->c:Ljava/lang/String;

    iput-boolean p4, p0, Lc/d/b/a/f/b/u7;->d:Z

    iput-object p5, p0, Lc/d/b/a/f/b/u7;->e:Lc/d/b/a/f/b/ba;

    iput-object p6, p0, Lc/d/b/a/f/b/u7;->f:Lc/d/b/a/e/d/hc;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/f/b/u7;->g:Lc/d/b/a/f/b/s7;

    .line 1
    iget-object v2, v1, Lc/d/b/a/f/b/s7;->d:Lc/d/b/a/f/b/k3;

    if-nez v2, :cond_0

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 3
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v2, "Failed to get user properties; not connected to service"

    .line 4
    iget-object v3, p0, Lc/d/b/a/f/b/u7;->b:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/f/b/u7;->c:Ljava/lang/String;

    invoke-virtual {v1, v2, v3, v4}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    iget-object v1, p0, Lc/d/b/a/f/b/u7;->g:Lc/d/b/a/f/b/s7;

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->f()Lc/d/b/a/f/b/w9;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/f/b/u7;->f:Lc/d/b/a/e/d/hc;

    invoke-virtual {v1, v2, v0}, Lc/d/b/a/f/b/w9;->L(Lc/d/b/a/e/d/hc;Landroid/os/Bundle;)V

    return-void

    :cond_0
    :try_start_1
    iget-object v1, p0, Lc/d/b/a/f/b/u7;->b:Ljava/lang/String;

    iget-object v3, p0, Lc/d/b/a/f/b/u7;->c:Ljava/lang/String;

    iget-boolean v4, p0, Lc/d/b/a/f/b/u7;->d:Z

    iget-object v5, p0, Lc/d/b/a/f/b/u7;->e:Lc/d/b/a/f/b/ba;

    invoke-interface {v2, v1, v3, v4, v5}, Lc/d/b/a/f/b/k3;->n0(Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/f/b/ba;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lc/d/b/a/f/b/w9;->A(Ljava/util/List;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/f/b/u7;->g:Lc/d/b/a/f/b/s7;

    .line 5
    invoke-virtual {v1}, Lc/d/b/a/f/b/s7;->F()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :catch_0
    move-exception v1

    .line 6
    :try_start_2
    iget-object v2, p0, Lc/d/b/a/f/b/u7;->g:Lc/d/b/a/f/b/s7;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 7
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v3, "Failed to get user properties; remote exception"

    .line 8
    iget-object v4, p0, Lc/d/b/a/f/b/u7;->b:Ljava/lang/String;

    invoke-virtual {v2, v3, v4, v1}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :goto_1
    iget-object v2, p0, Lc/d/b/a/f/b/u7;->g:Lc/d/b/a/f/b/s7;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->f()Lc/d/b/a/f/b/w9;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/f/b/u7;->f:Lc/d/b/a/e/d/hc;

    invoke-virtual {v2, v3, v0}, Lc/d/b/a/f/b/w9;->L(Lc/d/b/a/e/d/hc;Landroid/os/Bundle;)V

    throw v1
.end method
