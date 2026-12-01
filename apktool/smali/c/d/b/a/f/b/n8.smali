.class public final Lc/d/b/a/f/b/n8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/k3;

.field public final synthetic c:Lc/d/b/a/f/b/m8;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/m8;Lc/d/b/a/f/b/k3;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/n8;->c:Lc/d/b/a/f/b/m8;

    iput-object p2, p0, Lc/d/b/a/f/b/n8;->b:Lc/d/b/a/f/b/k3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/f/b/n8;->c:Lc/d/b/a/f/b/m8;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/f/b/n8;->c:Lc/d/b/a/f/b/m8;

    const/4 v2, 0x0

    .line 1
    iput-boolean v2, v1, Lc/d/b/a/f/b/m8;->a:Z

    .line 2
    iget-object v1, p0, Lc/d/b/a/f/b/n8;->c:Lc/d/b/a/f/b/m8;

    iget-object v1, v1, Lc/d/b/a/f/b/m8;->c:Lc/d/b/a/f/b/s7;

    invoke-virtual {v1}, Lc/d/b/a/f/b/s7;->B()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/f/b/n8;->c:Lc/d/b/a/f/b/m8;

    iget-object v1, v1, Lc/d/b/a/f/b/m8;->c:Lc/d/b/a/f/b/s7;

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 3
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->m:Lc/d/b/a/f/b/u3;

    const-string v2, "Connected to remote service"

    .line 4
    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/f/b/n8;->c:Lc/d/b/a/f/b/m8;

    iget-object v1, v1, Lc/d/b/a/f/b/m8;->c:Lc/d/b/a/f/b/s7;

    iget-object v2, p0, Lc/d/b/a/f/b/n8;->b:Lc/d/b/a/f/b/k3;

    .line 5
    invoke-virtual {v1}, Lc/d/b/a/f/b/b2;->b()V

    const-string v3, "null reference"

    .line 6
    invoke-static {v2, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    iput-object v2, v1, Lc/d/b/a/f/b/s7;->d:Lc/d/b/a/f/b/k3;

    invoke-virtual {v1}, Lc/d/b/a/f/b/s7;->F()V

    invoke-virtual {v1}, Lc/d/b/a/f/b/s7;->H()V

    .line 8
    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
