.class public final Lc/d/b/a/e/a/wq;
.super Lc/d/b/a/e/a/qq;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/vj2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/qq;",
        "Lc/d/b/a/e/a/vj2<",
        "Lc/d/b/a/e/a/jj2;",
        ">;"
    }
.end annotation


# instance fields
.field public e:Ljava/lang/String;

.field public final f:Lc/d/b/a/e/a/ro;

.field public g:Z

.field public final h:Lc/d/b/a/e/a/vq;

.field public final i:Lc/d/b/a/e/a/bq;

.field public j:Ljava/nio/ByteBuffer;

.field public k:Z

.field public final l:Ljava/lang/Object;

.field public final m:Ljava/lang/String;

.field public final n:I

.field public o:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/so;Lc/d/b/a/e/a/ro;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/qq;-><init>(Lc/d/b/a/e/a/so;)V

    iput-object p2, p0, Lc/d/b/a/e/a/wq;->f:Lc/d/b/a/e/a/ro;

    new-instance p2, Lc/d/b/a/e/a/vq;

    invoke-direct {p2}, Lc/d/b/a/e/a/vq;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/wq;->h:Lc/d/b/a/e/a/vq;

    new-instance p2, Lc/d/b/a/e/a/bq;

    invoke-direct {p2}, Lc/d/b/a/e/a/bq;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/wq;->i:Lc/d/b/a/e/a/bq;

    new-instance p2, Ljava/lang/Object;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/wq;->l:Ljava/lang/Object;

    invoke-interface {p1}, Lc/d/b/a/e/a/so;->p()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lc/d/b/a/e/a/wq;->m:Ljava/lang/String;

    invoke-interface {p1}, Lc/d/b/a/e/a/so;->n()I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/wq;->n:I

    return-void
.end method

.method public static final r(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    invoke-static {p0}, Lc/d/b/a/e/a/im;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const-string v1, "cache:"

    if-eqz v0, :cond_0

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    return-object p0
.end method


# virtual methods
.method public final e(Ljava/lang/Object;Lc/d/b/a/e/a/lj2;)V
    .locals 0

    iget-object p2, p0, Lc/d/b/a/e/a/wq;->h:Lc/d/b/a/e/a/vq;

    check-cast p1, Lc/d/b/a/e/a/nj2;

    .line 1
    iget-object p2, p2, Lc/d/b/a/e/a/vq;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final bridge synthetic h(Ljava/lang/Object;I)V
    .locals 0

    return-void
.end method

.method public final i(Ljava/lang/String;)Z
    .locals 23

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    iput-object v8, v7, Lc/d/b/a/e/a/wq;->e:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, Lc/d/b/a/e/a/wq;->r(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "error"

    const/4 v0, 0x0

    :try_start_0
    new-instance v13, Lc/d/b/a/e/a/nj2;

    iget-object v1, v7, Lc/d/b/a/e/a/qq;->c:Ljava/lang/String;

    iget-object v2, v7, Lc/d/b/a/e/a/wq;->f:Lc/d/b/a/e/a/ro;

    iget v3, v2, Lc/d/b/a/e/a/ro;->d:I

    iget v2, v2, Lc/d/b/a/e/a/ro;->e:I

    invoke-direct {v13, v1, v7, v3, v2}, Lc/d/b/a/e/a/nj2;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/vj2;II)V

    iget-object v1, v7, Lc/d/b/a/e/a/wq;->f:Lc/d/b/a/e/a/ro;

    iget-boolean v1, v1, Lc/d/b/a/e/a/ro;->i:Z

    if-eqz v1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/mp;

    iget-object v12, v7, Lc/d/b/a/e/a/qq;->b:Landroid/content/Context;

    iget-object v14, v7, Lc/d/b/a/e/a/wq;->m:Ljava/lang/String;

    iget v15, v7, Lc/d/b/a/e/a/wq;->n:I

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object v11, v1

    invoke-direct/range {v11 .. v17}, Lc/d/b/a/e/a/mp;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/jj2;Ljava/lang/String;ILc/d/b/a/e/a/vj2;Lc/d/b/a/e/a/wp;)V

    move-object v13, v1

    :cond_0
    invoke-static/range {p1 .. p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v15

    new-instance v1, Lc/d/b/a/e/a/lj2;

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const-wide/16 v21, -0x1

    move-object v14, v1

    invoke-direct/range {v14 .. v22}, Lc/d/b/a/e/a/lj2;-><init>(Landroid/net/Uri;[BJJJ)V

    invoke-interface {v13, v1}, Lc/d/b/a/e/a/jj2;->a(Lc/d/b/a/e/a/lj2;)J

    iget-object v1, v7, Lc/d/b/a/e/a/qq;->d:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/so;

    if-eqz v1, :cond_1

    invoke-interface {v1, v9, v7}, Lc/d/b/a/e/a/so;->u(Ljava/lang/String;Lc/d/b/a/e/a/qq;)V

    .line 1
    :cond_1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v2

    sget-object v4, Lc/d/b/a/e/a/w2;->r:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v6, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v6, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v11

    sget-object v4, Lc/d/b/a/e/a/w2;->q:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    iget-object v6, v7, Lc/d/b/a/e/a/wq;->f:Lc/d/b/a/e/a/ro;

    iget v6, v6, Lc/d/b/a/e/a/ro;->c:I

    invoke-static {v6}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v6

    iput-object v6, v7, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    const/16 v6, 0x2000

    new-array v14, v6, [B
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    move-wide v15, v2

    move-object/from16 v17, v10

    :goto_0
    :try_start_1
    iget-object v10, v7, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v10

    invoke-static {v10, v6}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-interface {v13, v14, v0, v6}, Lc/d/b/a/e/a/jj2;->d([BII)I

    move-result v0

    const/4 v6, -0x1

    if-ne v0, v6, :cond_2

    const/4 v0, 0x1

    iput-boolean v0, v7, Lc/d/b/a/e/a/wq;->o:Z

    iget-object v0, v7, Lc/d/b/a/e/a/wq;->i:Lc/d/b/a/e/a/bq;

    iget-object v1, v7, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/bq;->a(Ljava/nio/ByteBuffer;)J

    move-result-wide v0

    long-to-int v0, v0

    int-to-long v5, v0

    .line 7
    sget-object v0, Lc/d/b/a/e/a/im;->b:Landroid/os/Handler;

    new-instance v10, Lc/d/b/a/e/a/oq;

    move-object v1, v10

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object v4, v9

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/oq;-><init>(Lc/d/b/a/e/a/qq;Ljava/lang/String;Ljava/lang/String;J)V

    invoke-virtual {v0, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_2

    .line 8
    :cond_2
    iget-object v6, v7, Lc/d/b/a/e/a/wq;->l:Ljava/lang/Object;

    monitor-enter v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    iget-boolean v10, v7, Lc/d/b/a/e/a/wq;->g:Z

    if-nez v10, :cond_3

    iget-object v10, v7, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    move-object/from16 v18, v13

    const/4 v13, 0x0

    invoke-virtual {v10, v14, v13, v0}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    goto :goto_1

    :cond_3
    move-object/from16 v18, v13

    :goto_1
    monitor-exit v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v0, v7, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v0

    if-gtz v0, :cond_4

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wq;->s()V

    :goto_2
    const/4 v0, 0x1

    return v0

    :cond_4
    iget-boolean v0, v7, Lc/d/b/a/e/a/wq;->g:Z

    if-nez v0, :cond_7

    invoke-interface {v1}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v19

    sub-long v21, v19, v15

    cmp-long v0, v21, v11

    if-ltz v0, :cond_5

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wq;->s()V

    move-wide/from16 v15, v19

    :cond_5
    sub-long v19, v19, v2

    const-wide/16 v21, 0x3e8

    mul-long v21, v21, v4

    cmp-long v0, v19, v21

    if-gtz v0, :cond_6

    const/4 v0, 0x0

    const/16 v6, 0x2000

    move-object/from16 v13, v18

    goto :goto_0

    :cond_6
    const-string v1, "downloadTimeout"
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    :try_start_4
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v2, 0x31

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Timeout exceeded. Limit: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " sec"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/io/IOException;

    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :cond_7
    :try_start_5
    const-string v1, "externalAbort"
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    :try_start_6
    new-instance v0, Ljava/io/IOException;

    iget-object v2, v7, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->limit()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    const/16 v4, 0x23

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v4, "Precache abort at "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " bytes"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :catch_0
    move-exception v0

    move-object v10, v1

    goto :goto_4

    :catchall_0
    move-exception v0

    :try_start_7
    monitor-exit v6
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :try_start_8
    throw v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1

    :catch_1
    move-exception v0

    goto :goto_3

    :catch_2
    move-exception v0

    move-object/from16 v17, v10

    :goto_3
    move-object/from16 v10, v17

    :goto_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    add-int/2addr v2, v3

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, ":"

    invoke-static {v4, v1, v2, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x22

    add-int/2addr v1, v2

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "Failed to preload url "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " Exception: "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lb/v/c;->t1(Ljava/lang/String;)V

    invoke-virtual {v7, v8, v9, v10, v0}, Lc/d/b/a/e/a/qq;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    return v0
.end method

.method public final o()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/wq;->g:Z

    return-void
.end method

.method public final s()V
    .locals 16

    move-object/from16 v13, p0

    iget-object v0, v13, Lc/d/b/a/e/a/wq;->h:Lc/d/b/a/e/a/vq;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/vq;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/nj2;

    .line 2
    iget-object v2, v2, Lc/d/b/a/e/a/nj2;->g:Ljava/net/HttpURLConnection;

    if-nez v2, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getHeaderFields()Ljava/util/Map;

    move-result-object v2

    :goto_1
    if-eqz v2, :cond_0

    .line 3
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :catch_0
    :cond_2
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    :try_start_0
    const-string v5, "content-length"

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v4

    iget-wide v6, v0, Lc/d/b/a/e/a/vq;->b:J

    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    iput-wide v4, v0, Lc/d/b/a/e/a/vq;->b:J
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_4
    iget-wide v0, v0, Lc/d/b/a/e/a/vq;->b:J

    long-to-int v5, v0

    .line 4
    iget-object v0, v13, Lc/d/b/a/e/a/wq;->i:Lc/d/b/a/e/a/bq;

    iget-object v1, v13, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/bq;->a(Ljava/nio/ByteBuffer;)J

    move-result-wide v0

    long-to-int v0, v0

    iget-object v1, v13, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->position()I

    move-result v4

    int-to-float v1, v0

    int-to-float v2, v4

    int-to-float v6, v5

    div-float/2addr v2, v6

    mul-float/2addr v2, v1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-lez v1, :cond_5

    const/4 v2, 0x1

    move v10, v2

    goto :goto_3

    :cond_5
    move v10, v3

    .line 5
    :goto_3
    sget v11, Lc/d/b/a/e/a/yp;->u:I

    .line 6
    sget v12, Lc/d/b/a/e/a/yp;->v:I

    .line 7
    iget-object v2, v13, Lc/d/b/a/e/a/wq;->e:Ljava/lang/String;

    invoke-static {v2}, Lc/d/b/a/e/a/wq;->r(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    int-to-long v6, v1

    int-to-long v8, v0

    .line 8
    sget-object v14, Lc/d/b/a/e/a/im;->b:Landroid/os/Handler;

    new-instance v15, Lc/d/b/a/e/a/mq;

    move-object v0, v15

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v12}, Lc/d/b/a/e/a/mq;-><init>(Lc/d/b/a/e/a/qq;Ljava/lang/String;Ljava/lang/String;IIJJZII)V

    invoke-virtual {v14, v15}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
