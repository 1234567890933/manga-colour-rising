.class public final Lc/d/b/a/e/a/gt0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/z90;


# instance fields
.field public b:Z

.field public c:Z

.field public final d:Ljava/lang/String;

.field public final e:Lc/d/b/a/e/a/mk1;

.field public final f:Lc/d/b/a/a/v/b/v0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc/d/b/a/e/a/mk1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/gt0;->b:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/gt0;->c:Z

    iput-object p1, p0, Lc/d/b/a/e/a/gt0;->d:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/e/a/gt0;->e:Lc/d/b/a/e/a/mk1;

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/gt0;->f:Lc/d/b/a/a/v/b/v0;

    return-void
.end method


# virtual methods
.method public final O(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/gt0;->e:Lc/d/b/a/e/a/mk1;

    const-string v1, "adapter_init_finished"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/gt0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "ancn"

    invoke-virtual {v2, v3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "rqe"

    invoke-virtual {p1, v2, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/gt0;->f:Lc/d/b/a/a/v/b/v0;

    invoke-interface {v0}, Lc/d/b/a/a/v/b/v0;->C()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, ""

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/gt0;->d:Ljava/lang/String;

    :goto_0
    invoke-static {p1}, Lc/d/b/a/e/a/lk1;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object p1

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v1

    const/16 v3, 0xa

    invoke-static {v1, v2, v3}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    move-result-object v1

    .line 3
    iget-object v2, p1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "tms"

    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "tid"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1
.end method

.method public final declared-synchronized c()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/gt0;->c:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/gt0;->e:Lc/d/b/a/e/a/mk1;

    const-string v1, "init_finished"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/gt0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/gt0;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized e()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/gt0;->b:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/gt0;->e:Lc/d/b/a/e/a/mk1;

    const-string v1, "init_started"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/gt0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/gt0;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final g(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/gt0;->e:Lc/d/b/a/e/a/mk1;

    const-string v1, "adapter_init_started"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/gt0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "ancn"

    invoke-virtual {v2, v3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final t(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/gt0;->e:Lc/d/b/a/e/a/mk1;

    const-string v1, "adapter_init_finished"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/gt0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "ancn"

    invoke-virtual {v2, v3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method
