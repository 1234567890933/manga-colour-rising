.class public final Lc/d/b/a/e/a/mp;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/jj2;


# instance fields
.field public final a:Lc/d/b/a/e/a/vj2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/vj2<",
            "Lc/d/b/a/e/a/jj2;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/jj2;

.field public final d:Lc/d/b/a/e/a/wp;

.field public final e:Ljava/lang/String;

.field public final f:I

.field public final g:Z

.field public h:Ljava/io/InputStream;

.field public i:Z

.field public j:Landroid/net/Uri;

.field public volatile k:Lc/d/b/a/e/a/jn2;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:J

.field public q:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final r:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/jj2;Ljava/lang/String;ILc/d/b/a/e/a/vj2;Lc/d/b/a/e/a/wp;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lc/d/b/a/e/a/jj2;",
            "Ljava/lang/String;",
            "I",
            "Lc/d/b/a/e/a/vj2<",
            "Lc/d/b/a/e/a/jj2;",
            ">;",
            "Lc/d/b/a/e/a/wp;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mp;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/mp;->c:Lc/d/b/a/e/a/jj2;

    iput-object p5, p0, Lc/d/b/a/e/a/mp;->a:Lc/d/b/a/e/a/vj2;

    iput-object p6, p0, Lc/d/b/a/e/a/mp;->d:Lc/d/b/a/e/a/wp;

    iput-object p3, p0, Lc/d/b/a/e/a/mp;->e:Ljava/lang/String;

    iput p4, p0, Lc/d/b/a/e/a/mp;->f:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/mp;->l:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/mp;->m:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/mp;->n:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/mp;->o:Z

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lc/d/b/a/e/a/mp;->p:J

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 p2, -0x1

    invoke-direct {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p1, p0, Lc/d/b/a/e/a/mp;->r:Ljava/util/concurrent/atomic/AtomicLong;

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/e/a/mp;->q:Lc/d/b/a/e/a/ct1;

    sget-object p1, Lc/d/b/a/e/a/w2;->d1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/mp;->g:Z

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lj2;)J
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-boolean v2, v1, Lc/d/b/a/e/a/mp;->i:Z

    if-nez v2, :cond_9

    const/4 v2, 0x1

    iput-boolean v2, v1, Lc/d/b/a/e/a/mp;->i:Z

    iget-object v3, v0, Lc/d/b/a/e/a/lj2;->a:Landroid/net/Uri;

    iput-object v3, v1, Lc/d/b/a/e/a/mp;->j:Landroid/net/Uri;

    iget-boolean v3, v1, Lc/d/b/a/e/a/mp;->g:Z

    if-nez v3, :cond_0

    .line 1
    iget-object v3, v1, Lc/d/b/a/e/a/mp;->a:Lc/d/b/a/e/a/vj2;

    if-eqz v3, :cond_0

    check-cast v3, Lc/d/b/a/e/a/yp;

    invoke-virtual {v3, v1, v0}, Lc/d/b/a/e/a/yp;->i(Lc/d/b/a/e/a/jj2;Lc/d/b/a/e/a/lj2;)V

    .line 2
    :cond_0
    iget-object v3, v0, Lc/d/b/a/e/a/lj2;->a:Landroid/net/Uri;

    invoke-static {v3}, Lc/d/b/a/e/a/jn2;->t(Landroid/net/Uri;)Lc/d/b/a/e/a/jn2;

    move-result-object v3

    iput-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    sget-object v3, Lc/d/b/a/e/a/w2;->f2:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v5, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_5

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    if-eqz v3, :cond_4

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    iget-wide v8, v0, Lc/d/b/a/e/a/lj2;->c:J

    iput-wide v8, v3, Lc/d/b/a/e/a/jn2;->i:J

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    iget-object v8, v1, Lc/d/b/a/e/a/mp;->e:Ljava/lang/String;

    invoke-static {v8}, Lc/d/b/a/e/a/wh1;->F(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lc/d/b/a/e/a/jn2;->j:Ljava/lang/String;

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    iget v8, v1, Lc/d/b/a/e/a/mp;->f:I

    iput v8, v3, Lc/d/b/a/e/a/jn2;->k:I

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    iget-boolean v3, v3, Lc/d/b/a/e/a/jn2;->h:Z

    if-eqz v3, :cond_1

    sget-object v3, Lc/d/b/a/e/a/w2;->h2:Lc/d/b/a/e/a/o2;

    goto :goto_0

    :cond_1
    sget-object v3, Lc/d/b/a/e/a/w2;->g2:Lc/d/b/a/e/a/o2;

    .line 5
    :goto_0
    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    .line 7
    sget-object v8, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v9, v8, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 8
    invoke-interface {v9}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v9

    .line 9
    iget-object v11, v8, Lc/d/b/a/a/v/u;->w:Lc/d/b/a/e/a/vn2;

    .line 10
    iget-object v11, v1, Lc/d/b/a/e/a/mp;->b:Landroid/content/Context;

    iget-object v12, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    .line 11
    new-instance v13, Lc/d/b/a/e/a/un2;

    invoke-direct {v13, v11}, Lc/d/b/a/e/a/un2;-><init>(Landroid/content/Context;)V

    .line 12
    new-instance v11, Lc/d/b/a/e/a/nn2;

    invoke-direct {v11, v13}, Lc/d/b/a/e/a/nn2;-><init>(Lc/d/b/a/e/a/un2;)V

    new-instance v14, Lc/d/b/a/e/a/rn2;

    invoke-direct {v14, v13, v12, v11}, Lc/d/b/a/e/a/rn2;-><init>(Lc/d/b/a/e/a/un2;Lc/d/b/a/e/a/jn2;Lc/d/b/a/e/a/dn;)V

    new-instance v12, Lc/d/b/a/e/a/tn2;

    invoke-direct {v12, v13, v11}, Lc/d/b/a/e/a/tn2;-><init>(Lc/d/b/a/e/a/un2;Lc/d/b/a/e/a/dn;)V

    iget-object v15, v13, Lc/d/b/a/e/a/un2;->d:Ljava/lang/Object;

    monitor-enter v15

    :try_start_0
    new-instance v7, Lc/d/b/a/e/a/in2;

    iget-object v5, v13, Lc/d/b/a/e/a/un2;->c:Landroid/content/Context;

    .line 13
    iget-object v6, v8, Lc/d/b/a/a/v/u;->q:Lc/d/b/a/a/v/b/i0;

    .line 14
    invoke-virtual {v6}, Lc/d/b/a/a/v/b/i0;->a()Landroid/os/Looper;

    move-result-object v6

    invoke-direct {v7, v5, v6, v14, v12}, Lc/d/b/a/e/a/in2;-><init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;)V

    iput-object v7, v13, Lc/d/b/a/e/a/un2;->a:Lc/d/b/a/e/a/in2;

    invoke-virtual {v7}, Lc/d/b/a/b/i/b;->a()V

    monitor-exit v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    const/16 v5, 0x2c

    .line 15
    :try_start_1
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v11, v3, v4, v6}, Lc/d/b/a/e/a/dn;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/wn2;
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 16
    :try_start_2
    iget-boolean v4, v3, Lc/d/b/a/e/a/wn2;->b:Z

    .line 17
    iput-boolean v4, v1, Lc/d/b/a/e/a/mp;->l:Z

    .line 18
    iget-boolean v4, v3, Lc/d/b/a/e/a/wn2;->c:Z

    .line 19
    iput-boolean v4, v1, Lc/d/b/a/e/a/mp;->n:Z

    .line 20
    iget-boolean v4, v3, Lc/d/b/a/e/a/wn2;->e:Z

    .line 21
    iput-boolean v4, v1, Lc/d/b/a/e/a/mp;->o:Z

    .line 22
    iget-wide v6, v3, Lc/d/b/a/e/a/wn2;->d:J

    .line 23
    iput-wide v6, v1, Lc/d/b/a/e/a/mp;->p:J

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/mp;->f()Z

    move-result v4

    if-nez v4, :cond_3

    .line 24
    iget-object v3, v3, Lc/d/b/a/e/a/wn2;->a:Ljava/io/InputStream;

    .line 25
    iput-object v3, v1, Lc/d/b/a/e/a/mp;->h:Ljava/io/InputStream;

    iget-boolean v3, v1, Lc/d/b/a/e/a/mp;->g:Z

    if-eqz v3, :cond_2

    .line 26
    iget-object v3, v1, Lc/d/b/a/e/a/mp;->a:Lc/d/b/a/e/a/vj2;

    if-eqz v3, :cond_2

    check-cast v3, Lc/d/b/a/e/a/yp;

    invoke-virtual {v3, v1, v0}, Lc/d/b/a/e/a/yp;->i(Lc/d/b/a/e/a/jj2;Lc/d/b/a/e/a/lj2;)V
    :try_end_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_6

    .line 27
    :cond_2
    :goto_1
    iget-object v0, v8, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 28
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v3

    sub-long/2addr v3, v9

    iget-object v0, v1, Lc/d/b/a/e/a/mp;->d:Lc/d/b/a/e/a/wp;

    invoke-virtual {v0, v2, v3, v4}, Lc/d/b/a/e/a/wp;->a(ZJ)V

    iput-boolean v2, v1, Lc/d/b/a/e/a/mp;->m:Z

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Cache connection took "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, "ms"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    const-wide/16 v2, -0x1

    return-wide v2

    .line 29
    :cond_3
    iget-object v3, v8, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 30
    invoke-interface {v3}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v3

    sub-long/2addr v3, v9

    iget-object v6, v1, Lc/d/b/a/e/a/mp;->d:Lc/d/b/a/e/a/wp;

    invoke-virtual {v6, v2, v3, v4}, Lc/d/b/a/e/a/wp;->a(ZJ)V

    iput-boolean v2, v1, Lc/d/b/a/e/a/mp;->m:Z

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v5, "Cache connection took "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    goto :goto_5

    :catch_0
    move v3, v2

    goto :goto_2

    :catch_1
    move v3, v2

    goto :goto_3

    :catchall_1
    move-exception v0

    const/4 v2, 0x0

    goto :goto_6

    :catch_2
    const/4 v3, 0x0

    :goto_2
    :try_start_3
    invoke-virtual {v11, v2}, Lc/d/b/a/e/a/nn2;->cancel(Z)Z

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 31
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 32
    invoke-interface {v2}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v6

    sub-long/2addr v6, v9

    iget-object v2, v1, Lc/d/b/a/e/a/mp;->d:Lc/d/b/a/e/a/wp;

    invoke-virtual {v2, v3, v6, v7}, Lc/d/b/a/e/a/wp;->a(ZJ)V

    iput-boolean v3, v1, Lc/d/b/a/e/a/mp;->m:Z

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    goto :goto_4

    :catch_3
    const/4 v3, 0x0

    :goto_3
    :try_start_4
    invoke-virtual {v11, v2}, Lc/d/b/a/e/a/nn2;->cancel(Z)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 33
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 34
    invoke-interface {v2}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v6

    sub-long/2addr v6, v9

    iget-object v2, v1, Lc/d/b/a/e/a/mp;->d:Lc/d/b/a/e/a/wp;

    invoke-virtual {v2, v3, v6, v7}, Lc/d/b/a/e/a/wp;->a(ZJ)V

    iput-boolean v3, v1, Lc/d/b/a/e/a/mp;->m:Z

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    :goto_4
    const-string v3, "Cache connection took "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    :goto_5
    const-string v3, "ms"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lb/v/c;->w0(Ljava/lang/String;)V

    goto :goto_7

    :catchall_2
    move-exception v0

    move v2, v3

    .line 35
    :goto_6
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 36
    invoke-interface {v3}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v3

    sub-long/2addr v3, v9

    iget-object v6, v1, Lc/d/b/a/e/a/mp;->d:Lc/d/b/a/e/a/wp;

    invoke-virtual {v6, v2, v3, v4}, Lc/d/b/a/e/a/wp;->a(ZJ)V

    iput-boolean v2, v1, Lc/d/b/a/e/a/mp;->m:Z

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v5, "Cache connection took "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, "ms"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lb/v/c;->w0(Ljava/lang/String;)V

    throw v0

    :catchall_3
    move-exception v0

    .line 37
    :try_start_5
    monitor-exit v15
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    throw v0

    :cond_4
    :goto_7
    const/4 v2, 0x0

    goto :goto_9

    .line 38
    :cond_5
    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    if-eqz v3, :cond_6

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    iget-wide v4, v0, Lc/d/b/a/e/a/lj2;->c:J

    iput-wide v4, v3, Lc/d/b/a/e/a/jn2;->i:J

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    iget-object v4, v1, Lc/d/b/a/e/a/mp;->e:Ljava/lang/String;

    invoke-static {v4}, Lc/d/b/a/e/a/wh1;->F(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v3, Lc/d/b/a/e/a/jn2;->j:Ljava/lang/String;

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    iget v4, v1, Lc/d/b/a/e/a/mp;->f:I

    iput v4, v3, Lc/d/b/a/e/a/jn2;->k:I

    .line 39
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->i:Lc/d/b/a/e/a/fn2;

    .line 40
    iget-object v4, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/fn2;->b(Lc/d/b/a/e/a/jn2;)Lc/d/b/a/e/a/gn2;

    move-result-object v3

    goto :goto_8

    :cond_6
    const/4 v3, 0x0

    :goto_8
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Lc/d/b/a/e/a/gn2;->zza()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v3}, Lc/d/b/a/e/a/gn2;->u()Z

    move-result v4

    iput-boolean v4, v1, Lc/d/b/a/e/a/mp;->l:Z

    invoke-virtual {v3}, Lc/d/b/a/e/a/gn2;->x()Z

    move-result v4

    iput-boolean v4, v1, Lc/d/b/a/e/a/mp;->n:Z

    invoke-virtual {v3}, Lc/d/b/a/e/a/gn2;->v()Z

    move-result v4

    iput-boolean v4, v1, Lc/d/b/a/e/a/mp;->o:Z

    invoke-virtual {v3}, Lc/d/b/a/e/a/gn2;->w()J

    move-result-wide v4

    iput-wide v4, v1, Lc/d/b/a/e/a/mp;->p:J

    iput-boolean v2, v1, Lc/d/b/a/e/a/mp;->m:Z

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/mp;->f()Z

    move-result v2

    if-nez v2, :cond_4

    invoke-virtual {v3}, Lc/d/b/a/e/a/gn2;->t()Ljava/io/InputStream;

    move-result-object v2

    iput-object v2, v1, Lc/d/b/a/e/a/mp;->h:Ljava/io/InputStream;

    iget-boolean v2, v1, Lc/d/b/a/e/a/mp;->g:Z

    if-eqz v2, :cond_7

    .line 41
    iget-object v2, v1, Lc/d/b/a/e/a/mp;->a:Lc/d/b/a/e/a/vj2;

    if-eqz v2, :cond_7

    check-cast v2, Lc/d/b/a/e/a/yp;

    invoke-virtual {v2, v1, v0}, Lc/d/b/a/e/a/yp;->i(Lc/d/b/a/e/a/jj2;Lc/d/b/a/e/a/lj2;)V

    :cond_7
    const-wide/16 v2, -0x1

    return-wide v2

    .line 42
    :goto_9
    iput-boolean v2, v1, Lc/d/b/a/e/a/mp;->m:Z

    iget-object v2, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    if-eqz v2, :cond_8

    new-instance v2, Lc/d/b/a/e/a/lj2;

    iget-object v3, v1, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    iget-object v3, v3, Lc/d/b/a/e/a/jn2;->b:Ljava/lang/String;

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    const/4 v5, 0x0

    iget-wide v6, v0, Lc/d/b/a/e/a/lj2;->b:J

    iget-wide v8, v0, Lc/d/b/a/e/a/lj2;->c:J

    iget-wide v10, v0, Lc/d/b/a/e/a/lj2;->d:J

    move-object v3, v2

    invoke-direct/range {v3 .. v11}, Lc/d/b/a/e/a/lj2;-><init>(Landroid/net/Uri;[BJJJ)V

    move-object v0, v2

    :cond_8
    iget-object v2, v1, Lc/d/b/a/e/a/mp;->c:Lc/d/b/a/e/a/jj2;

    invoke-interface {v2, v0}, Lc/d/b/a/e/a/jj2;->a(Lc/d/b/a/e/a/lj2;)J

    move-result-wide v2

    return-wide v2

    :cond_9
    new-instance v0, Ljava/io/IOException;

    const-string v2, "Attempt to open an already open CacheDataSource."

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final b()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/mp;->j:Landroid/net/Uri;

    return-object v0
.end method

.method public final d([BII)I
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/mp;->i:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/mp;->h:Ljava/io/InputStream;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    move-result p1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/mp;->c:Lc/d/b/a/e/a/jj2;

    invoke-interface {v0, p1, p2, p3}, Lc/d/b/a/e/a/jj2;->d([BII)I

    move-result p1

    :goto_0
    iget-boolean p2, p0, Lc/d/b/a/e/a/mp;->g:Z

    if-eqz p2, :cond_1

    iget-object p2, p0, Lc/d/b/a/e/a/mp;->h:Ljava/io/InputStream;

    if-eqz p2, :cond_2

    :cond_1
    iget-object p2, p0, Lc/d/b/a/e/a/mp;->a:Lc/d/b/a/e/a/vj2;

    if-eqz p2, :cond_2

    check-cast p2, Lc/d/b/a/e/a/yp;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/yp;->j(I)V

    :cond_2
    return p1

    :cond_3
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Attempt to read closed CacheDataSource."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final e()V
    .locals 2

    iget-boolean v0, p0, Lc/d/b/a/e/a/mp;->i:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/mp;->i:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/mp;->j:Landroid/net/Uri;

    iget-object v1, p0, Lc/d/b/a/e/a/mp;->h:Ljava/io/InputStream;

    if-eqz v1, :cond_0

    .line 1
    :try_start_0
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    :catch_0
    iput-object v0, p0, Lc/d/b/a/e/a/mp;->h:Ljava/io/InputStream;

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/mp;->c:Lc/d/b/a/e/a/jj2;

    invoke-interface {v0}, Lc/d/b/a/e/a/jj2;->e()V

    return-void

    :cond_1
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Attempt to close an already closed CacheDataSource."

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final f()Z
    .locals 4

    iget-boolean v0, p0, Lc/d/b/a/e/a/mp;->g:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/w2;->i2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v3, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lc/d/b/a/e/a/mp;->n:Z

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    return v3

    :cond_2
    :goto_0
    sget-object v0, Lc/d/b/a/e/a/w2;->j2:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lc/d/b/a/e/a/mp;->o:Z

    if-nez v0, :cond_3

    return v3

    :cond_3
    return v1
.end method
