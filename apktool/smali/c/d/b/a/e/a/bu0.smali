.class public final Lc/d/b/a/e/a/bu0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ck1;


# instance fields
.field public final b:Lc/d/b/a/e/a/yt0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yt0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/bu0;->b:Lc/d/b/a/e/a/yt0;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/vj1;Ljava/lang/String;)V
    .locals 4

    sget-object p2, Lc/d/b/a/e/a/w2;->I3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_0

    sget-object p2, Lc/d/b/a/e/a/vj1;->f:Lc/d/b/a/e/a/vj1;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/bu0;->b:Lc/d/b/a/e/a/yt0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/yt0;->a()J

    move-result-wide p1

    const-wide/16 v0, 0x0

    cmp-long p1, p1, v0

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/bu0;->b:Lc/d/b/a/e/a/yt0;

    .line 3
    sget-object p2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p2, p2, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {p2}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    iget-object p2, p0, Lc/d/b/a/e/a/bu0;->b:Lc/d/b/a/e/a/yt0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/yt0;->a()J

    move-result-wide v2

    sub-long/2addr v0, v2

    invoke-virtual {p1, v0, v1}, Lc/d/b/a/e/a/yt0;->b(J)V

    :cond_0
    return-void
.end method

.method public final p(Lc/d/b/a/e/a/vj1;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final t(Lc/d/b/a/e/a/vj1;Ljava/lang/String;)V
    .locals 2

    sget-object p2, Lc/d/b/a/e/a/w2;->I3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_0

    sget-object p2, Lc/d/b/a/e/a/vj1;->f:Lc/d/b/a/e/a/vj1;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/bu0;->b:Lc/d/b/a/e/a/yt0;

    .line 3
    sget-object p2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p2, p2, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {p2}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    .line 5
    monitor-enter p1

    :try_start_0
    iget-object p2, p1, Lc/d/b/a/e/a/yt0;->g:Ljava/lang/Object;

    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iput-wide v0, p1, Lc/d/b/a/e/a/yt0;->c:J

    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p2

    monitor-exit p1

    throw p2

    :cond_0
    return-void
.end method

.method public final v(Lc/d/b/a/e/a/vj1;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    sget-object p2, Lc/d/b/a/e/a/w2;->I3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p3, p3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p3, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_0

    sget-object p2, Lc/d/b/a/e/a/vj1;->f:Lc/d/b/a/e/a/vj1;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/bu0;->b:Lc/d/b/a/e/a/yt0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/yt0;->a()J

    move-result-wide p1

    const-wide/16 v0, 0x0

    cmp-long p1, p1, v0

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/bu0;->b:Lc/d/b/a/e/a/yt0;

    .line 3
    sget-object p2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p2, p2, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {p2}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide p2

    iget-object v0, p0, Lc/d/b/a/e/a/bu0;->b:Lc/d/b/a/e/a/yt0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/yt0;->a()J

    move-result-wide v0

    sub-long/2addr p2, v0

    invoke-virtual {p1, p2, p3}, Lc/d/b/a/e/a/yt0;->b(J)V

    :cond_0
    return-void
.end method
