.class public final Lc/d/b/a/e/a/bk;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/b/k/b;

.field public final b:Lc/d/b/a/a/v/b/v0;

.field public final c:Lc/d/b/a/e/a/yk;


# direct methods
.method public constructor <init>(Lc/d/b/a/b/k/b;Lc/d/b/a/a/v/b/v0;Lc/d/b/a/e/a/yk;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/bk;->a:Lc/d/b/a/b/k/b;

    iput-object p2, p0, Lc/d/b/a/e/a/bk;->b:Lc/d/b/a/a/v/b/v0;

    iput-object p3, p0, Lc/d/b/a/e/a/bk;->c:Lc/d/b/a/e/a/yk;

    return-void
.end method


# virtual methods
.method public final a(IJ)V
    .locals 6

    sget-object v0, Lc/d/b/a/e/a/w2;->h0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/bk;->b:Lc/d/b/a/a/v/b/v0;

    invoke-interface {v0}, Lc/d/b/a/a/v/b/v0;->d0()J

    move-result-wide v2

    sub-long v2, p2, v2

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-gez v0, :cond_1

    const-string p1, "Receiving npa decision in the past, ignoring."

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    return-void

    :cond_1
    sget-object v0, Lc/d/b/a/e/a/w2;->i0:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object p1, p0, Lc/d/b/a/e/a/bk;->b:Lc/d/b/a/a/v/b/v0;

    const/4 v0, -0x1

    invoke-interface {p1, v0}, Lc/d/b/a/a/v/b/v0;->R(I)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/bk;->b:Lc/d/b/a/a/v/b/v0;

    invoke-interface {v0, p1}, Lc/d/b/a/a/v/b/v0;->R(I)V

    :goto_0
    iget-object p1, p0, Lc/d/b/a/e/a/bk;->b:Lc/d/b/a/a/v/b/v0;

    invoke-interface {p1, p2, p3}, Lc/d/b/a/a/v/b/v0;->o0(J)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/bk;->b()V

    return-void
.end method

.method public final b()V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->i0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/bk;->c:Lc/d/b/a/e/a/yk;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/yk;->l:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
