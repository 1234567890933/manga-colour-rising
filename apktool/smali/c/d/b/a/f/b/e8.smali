.class public final Lc/d/b/a/f/b/e8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/p;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lc/d/b/a/e/d/hc;

.field public final synthetic e:Lc/d/b/a/f/b/s7;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/s7;Lc/d/b/a/f/b/p;Ljava/lang/String;Lc/d/b/a/e/d/hc;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/e8;->e:Lc/d/b/a/f/b/s7;

    iput-object p2, p0, Lc/d/b/a/f/b/e8;->b:Lc/d/b/a/f/b/p;

    iput-object p3, p0, Lc/d/b/a/f/b/e8;->c:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/f/b/e8;->d:Lc/d/b/a/e/d/hc;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/f/b/e8;->e:Lc/d/b/a/f/b/s7;

    .line 1
    iget-object v2, v1, Lc/d/b/a/f/b/s7;->d:Lc/d/b/a/f/b/k3;

    if-nez v2, :cond_0

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 3
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v2, "Discarding data. Failed to send event to service to bundle"

    .line 4
    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    iget-object v1, p0, Lc/d/b/a/f/b/e8;->e:Lc/d/b/a/f/b/s7;

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->f()Lc/d/b/a/f/b/w9;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/f/b/e8;->d:Lc/d/b/a/e/d/hc;

    invoke-virtual {v1, v2, v0}, Lc/d/b/a/f/b/w9;->P(Lc/d/b/a/e/d/hc;[B)V

    return-void

    :cond_0
    :try_start_1
    iget-object v1, p0, Lc/d/b/a/f/b/e8;->b:Lc/d/b/a/f/b/p;

    iget-object v3, p0, Lc/d/b/a/f/b/e8;->c:Ljava/lang/String;

    invoke-interface {v2, v1, v3}, Lc/d/b/a/f/b/k3;->B0(Lc/d/b/a/f/b/p;Ljava/lang/String;)[B

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/f/b/e8;->e:Lc/d/b/a/f/b/s7;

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
    iget-object v2, p0, Lc/d/b/a/f/b/e8;->e:Lc/d/b/a/f/b/s7;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 7
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v3, "Failed to send event to the service to bundle"

    .line 8
    invoke-virtual {v2, v3, v1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :goto_1
    iget-object v2, p0, Lc/d/b/a/f/b/e8;->e:Lc/d/b/a/f/b/s7;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->f()Lc/d/b/a/f/b/w9;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/f/b/e8;->d:Lc/d/b/a/e/d/hc;

    invoke-virtual {v2, v3, v0}, Lc/d/b/a/f/b/w9;->P(Lc/d/b/a/e/d/hc;[B)V

    throw v1
.end method
