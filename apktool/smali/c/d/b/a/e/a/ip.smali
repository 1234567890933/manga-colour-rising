.class public final Lc/d/b/a/e/a/ip;
.super Lc/d/b/a/e/a/ao;
.source ""

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;
.implements Lc/d/b/a/e/a/xp;


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x10
.end annotation


# instance fields
.field public final d:Lc/d/b/a/e/a/so;

.field public final e:Lc/d/b/a/e/a/to;

.field public final f:Z

.field public final g:Lc/d/b/a/e/a/ro;

.field public h:Lc/d/b/a/e/a/zn;

.field public i:Landroid/view/Surface;

.field public j:Lc/d/b/a/e/a/yp;

.field public k:Ljava/lang/String;

.field public l:[Ljava/lang/String;

.field public m:Z

.field public n:I

.field public o:Lc/d/b/a/e/a/qo;

.field public final p:Z

.field public q:Z

.field public r:Z

.field public s:I

.field public t:I

.field public u:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/to;Lc/d/b/a/e/a/so;ZZLc/d/b/a/e/a/ro;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/ao;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x1

    iput p1, p0, Lc/d/b/a/e/a/ip;->n:I

    iput-boolean p5, p0, Lc/d/b/a/e/a/ip;->f:Z

    iput-object p3, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    iput-object p2, p0, Lc/d/b/a/e/a/ip;->e:Lc/d/b/a/e/a/to;

    iput-boolean p4, p0, Lc/d/b/a/e/a/ip;->p:Z

    iput-object p6, p0, Lc/d/b/a/e/a/ip;->g:Lc/d/b/a/e/a/ro;

    invoke-virtual {p0, p0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    invoke-virtual {p2, p0}, Lc/d/b/a/e/a/to;->a(Lc/d/b/a/e/a/ao;)V

    return-void
.end method

.method public static I(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;
    .locals 6

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    const/4 v5, 0x2

    invoke-static {v1, v5, v2, v3}, Lc/a/a/a/a;->b(IIII)I

    move-result v1

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "/"

    const-string v2, ":"

    invoke-static {v4, p0, v1, v0, v2}, Lc/a/a/a/a;->k(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final A(I)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->c:Lc/d/b/a/e/a/np;

    .line 2
    monitor-enter v0

    int-to-long v1, p1

    const-wide/16 v3, 0x3e8

    mul-long/2addr v1, v3

    :try_start_0
    iput-wide v1, v0, Lc/d/b/a/e/a/np;->e:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :cond_0
    return-void
.end method

.method public final B(I)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_2

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->t:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/kp;

    if-eqz v1, :cond_0

    .line 2
    iput p1, v1, Lc/d/b/a/e/a/kp;->o:I

    iget-object v2, v1, Lc/d/b/a/e/a/kp;->p:Ljava/util/Set;

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/net/Socket;

    invoke-virtual {v3}, Ljava/net/Socket;->isClosed()Z

    move-result v4

    if-nez v4, :cond_1

    :try_start_0
    iget v4, v1, Lc/d/b/a/e/a/kp;->o:I

    invoke-virtual {v3, v4}, Ljava/net/Socket;->setReceiveBufferSize(I)V
    :try_end_0
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    const-string v4, "Failed to update receive buffer size."

    invoke-static {v4, v3}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final C()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    if-eqz v0, :cond_0

    .line 2
    iget-boolean v0, p0, Lc/d/b/a/e/a/ip;->m:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final D()Z
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->C()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lc/d/b/a/e/a/ip;->n:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final E()V
    .locals 10

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->k:Ljava/lang/String;

    if-eqz v0, :cond_a

    iget-object v1, p0, Lc/d/b/a/e/a/ip;->i:Landroid/view/Surface;

    if-nez v1, :cond_1

    goto/16 :goto_4

    :cond_1
    const-string v1, "cache:"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    iget-object v2, p0, Lc/d/b/a/e/a/ip;->k:Ljava/lang/String;

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/so;->A(Ljava/lang/String;)Lc/d/b/a/e/a/qq;

    move-result-object v0

    instance-of v2, v0, Lc/d/b/a/e/a/yq;

    const/4 v3, 0x1

    if-eqz v2, :cond_3

    move-object v2, v0

    check-cast v2, Lc/d/b/a/e/a/yq;

    .line 1
    monitor-enter v2

    :try_start_0
    iput-boolean v3, v2, Lc/d/b/a/e/a/yq;->i:Z

    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, v2, Lc/d/b/a/e/a/yq;->e:Lc/d/b/a/e/a/yp;

    const/4 v3, 0x0

    .line 2
    iput-object v3, v0, Lc/d/b/a/e/a/yp;->l:Lc/d/b/a/e/a/xp;

    .line 3
    iput-object v3, v2, Lc/d/b/a/e/a/yq;->e:Lc/d/b/a/e/a/yp;

    .line 4
    iput-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    if-eqz v0, :cond_2

    goto/16 :goto_3

    :cond_2
    const-string v0, "Precached video player has been released."

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 6
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    .line 7
    :cond_3
    instance-of v2, v0, Lc/d/b/a/e/a/wq;

    if-eqz v2, :cond_6

    check-cast v0, Lc/d/b/a/e/a/wq;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->L()Ljava/lang/String;

    move-result-object v2

    .line 8
    iget-object v4, v0, Lc/d/b/a/e/a/wq;->l:Ljava/lang/Object;

    monitor-enter v4

    :try_start_2
    iget-object v5, v0, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    if-eqz v5, :cond_4

    iget-boolean v6, v0, Lc/d/b/a/e/a/wq;->k:Z

    if-nez v6, :cond_4

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    iput-boolean v3, v0, Lc/d/b/a/e/a/wq;->k:Z

    :cond_4
    iput-boolean v3, v0, Lc/d/b/a/e/a/wq;->g:Z

    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    iget-object v4, v0, Lc/d/b/a/e/a/wq;->j:Ljava/nio/ByteBuffer;

    .line 9
    iget-boolean v5, v0, Lc/d/b/a/e/a/wq;->o:Z

    .line 10
    iget-object v0, v0, Lc/d/b/a/e/a/wq;->e:Ljava/lang/String;

    if-nez v0, :cond_5

    const-string v0, "Stream cache URL is null."

    .line 11
    :goto_0
    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    .line 12
    :cond_5
    new-instance v6, Lc/d/b/a/e/a/yp;

    iget-object v7, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    invoke-interface {v7}, Lc/d/b/a/e/a/so;->getContext()Landroid/content/Context;

    move-result-object v7

    iget-object v8, p0, Lc/d/b/a/e/a/ip;->g:Lc/d/b/a/e/a/ro;

    iget-object v9, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    invoke-direct {v6, v7, v8, v9}, Lc/d/b/a/e/a/yp;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/ro;Lc/d/b/a/e/a/so;)V

    .line 13
    iput-object v6, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    new-array v3, v3, [Landroid/net/Uri;

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    aput-object v0, v3, v1

    invoke-virtual {v6, v3, v2, v4, v5}, Lc/d/b/a/e/a/yp;->n([Landroid/net/Uri;Ljava/lang/String;Ljava/nio/ByteBuffer;Z)V

    goto :goto_3

    :catchall_1
    move-exception v0

    .line 14
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0

    .line 15
    :cond_6
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->k:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Stream cache miss: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_7

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_7
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_1
    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    .line 16
    :cond_8
    new-instance v0, Lc/d/b/a/e/a/yp;

    iget-object v2, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    invoke-interface {v2}, Lc/d/b/a/e/a/so;->getContext()Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/a/ip;->g:Lc/d/b/a/e/a/ro;

    iget-object v4, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    invoke-direct {v0, v2, v3, v4}, Lc/d/b/a/e/a/yp;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/ro;Lc/d/b/a/e/a/so;)V

    .line 17
    iput-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->L()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, Lc/d/b/a/e/a/ip;->l:[Ljava/lang/String;

    array-length v2, v2

    new-array v2, v2, [Landroid/net/Uri;

    move v3, v1

    :goto_2
    iget-object v4, p0, Lc/d/b/a/e/a/ip;->l:[Ljava/lang/String;

    array-length v5, v4

    if-ge v3, v5, :cond_9

    aget-object v4, v4, v3

    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    aput-object v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_9
    iget-object v3, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 18
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v3, v2, v0, v4, v1}, Lc/d/b/a/e/a/yp;->n([Landroid/net/Uri;Ljava/lang/String;Ljava/nio/ByteBuffer;Z)V

    .line 19
    :goto_3
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 20
    iput-object p0, v0, Lc/d/b/a/e/a/yp;->l:Lc/d/b/a/e/a/xp;

    .line 21
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->i:Landroid/view/Surface;

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/ip;->F(Landroid/view/Surface;Z)V

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 22
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    if-eqz v0, :cond_a

    .line 23
    iget v0, v0, Lc/d/b/a/e/a/gd2;->k:I

    .line 24
    iput v0, p0, Lc/d/b/a/e/a/ip;->n:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_a

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->H()V

    :cond_a
    :goto_4
    return-void
.end method

.method public final F(Landroid/view/Surface;Z)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_2

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Lc/d/b/a/e/a/ed2;

    iget-object v0, v0, Lc/d/b/a/e/a/yp;->d:Lc/d/b/a/e/a/sd2;

    const/4 v3, 0x1

    invoke-direct {v2, v0, v3, p1}, Lc/d/b/a/e/a/ed2;-><init>(Lc/d/b/a/e/a/sd2;ILjava/lang/Object;)V

    const/4 p1, 0x0

    if-eqz p2, :cond_1

    new-array p2, v3, [Lc/d/b/a/e/a/ed2;

    aput-object v2, p2, p1

    invoke-virtual {v1, p2}, Lc/d/b/a/e/a/gd2;->c([Lc/d/b/a/e/a/ed2;)V

    goto :goto_0

    :cond_1
    new-array p2, v3, [Lc/d/b/a/e/a/ed2;

    aput-object v2, p2, p1

    invoke-virtual {v1, p2}, Lc/d/b/a/e/a/gd2;->b([Lc/d/b/a/e/a/ed2;)V

    :goto_0
    return-void

    :cond_2
    const-string p1, "Trying to set surface before player is initialized."

    .line 2
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void
.end method

.method public final G(FZ)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_2

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Lc/d/b/a/e/a/ed2;

    iget-object v2, v0, Lc/d/b/a/e/a/yp;->e:Lc/d/b/a/e/a/sd2;

    const/4 v3, 0x2

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-direct {v1, v2, v3, p1}, Lc/d/b/a/e/a/ed2;-><init>(Lc/d/b/a/e/a/sd2;ILjava/lang/Object;)V

    const/4 p1, 0x0

    const/4 v2, 0x1

    if-eqz p2, :cond_1

    iget-object p2, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    new-array v0, v2, [Lc/d/b/a/e/a/ed2;

    aput-object v1, v0, p1

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/gd2;->c([Lc/d/b/a/e/a/ed2;)V

    goto :goto_0

    :cond_1
    iget-object p2, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    new-array v0, v2, [Lc/d/b/a/e/a/ed2;

    aput-object v1, v0, p1

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/gd2;->b([Lc/d/b/a/e/a/ed2;)V

    :goto_0
    return-void

    :cond_2
    const-string p1, "Trying to set volume before player is initialized."

    .line 2
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void
.end method

.method public final H()V
    .locals 2

    iget-boolean v0, p0, Lc/d/b/a/e/a/ip;->q:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/ip;->q:Z

    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v1, Lc/d/b/a/e/a/xo;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/xo;-><init>(Lc/d/b/a/e/a/ip;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->l()V

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->e:Lc/d/b/a/e/a/to;

    invoke-virtual {v0}, Lc/d/b/a/e/a/to;->b()V

    iget-boolean v0, p0, Lc/d/b/a/e/a/ip;->r:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->j()V

    :cond_1
    return-void
.end method

.method public final J(II)V
    .locals 0

    if-lez p2, :cond_0

    int-to-float p1, p1

    int-to-float p2, p2

    div-float/2addr p1, p2

    goto :goto_0

    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    :goto_0
    iget p2, p0, Lc/d/b/a/e/a/ip;->u:F

    cmpl-float p2, p2, p1

    if-eqz p2, :cond_1

    iput p1, p0, Lc/d/b/a/e/a/ip;->u:F

    invoke-virtual {p0}, Landroid/view/TextureView;->requestLayout()V

    :cond_1
    return-void
.end method

.method public final K()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/yp;->k(Z)V

    :cond_0
    return-void
.end method

.method public final L()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    invoke-interface {v1}, Lc/d/b/a/e/a/so;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    invoke-interface {v2}, Lc/d/b/a/e/a/so;->o()Lc/d/b/a/e/a/tm;

    move-result-object v2

    iget-object v2, v2, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/a/v/b/g1;->B(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final a(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 2

    const-string p1, "onLoadException"

    invoke-static {p1, p2}, Lc/d/b/a/e/a/ip;->I(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    const-string v1, "ExoPlayerAdapter exception: "

    if-eqz v0, :cond_0

    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p2}, Lb/v/c;->t1(Ljava/lang/String;)V

    sget-object p2, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v0, Lc/d/b/a/e/a/yo;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/yo;-><init>(Lc/d/b/a/e/a/ip;Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final b(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 2

    invoke-static {p1, p2}, Lc/d/b/a/e/a/ip;->I(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    const-string v1, "ExoPlayerAdapter error: "

    if-eqz v0, :cond_0

    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p2}, Lb/v/c;->t1(Ljava/lang/String;)V

    const/4 p2, 0x1

    iput-boolean p2, p0, Lc/d/b/a/e/a/ip;->m:Z

    iget-object p2, p0, Lc/d/b/a/e/a/ip;->g:Lc/d/b/a/e/a/ro;

    iget-boolean p2, p2, Lc/d/b/a/e/a/ro;->a:Z

    if-eqz p2, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->K()V

    :cond_1
    sget-object p2, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v0, Lc/d/b/a/e/a/ap;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/ap;-><init>(Lc/d/b/a/e/a/ip;Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final c(ZJ)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    if-eqz v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/hp;

    invoke-direct {v1, p0, p1, p2, p3}, Lc/d/b/a/e/a/hp;-><init>(Lc/d/b/a/e/a/ip;ZJ)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public final d(II)V
    .locals 0

    iput p1, p0, Lc/d/b/a/e/a/ip;->s:I

    iput p2, p0, Lc/d/b/a/e/a/ip;->t:I

    .line 1
    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/ip;->J(II)V

    return-void
.end method

.method public final e()Ljava/lang/String;
    .locals 3

    iget-boolean v0, p0, Lc/d/b/a/e/a/ip;->p:Z

    const/4 v1, 0x1

    if-eq v1, v0, :cond_0

    const-string v0, ""

    goto :goto_0

    :cond_0
    const-string v0, " spherical"

    :goto_0
    const-string v1, "ExoPlayer/3"

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_1
    return-object v0
.end method

.method public final f(I)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/ip;->n:I

    if-eq v0, p1, :cond_3

    iput p1, p0, Lc/d/b/a/e/a/ip;->n:I

    const/4 v0, 0x3

    if-eq p1, v0, :cond_2

    const/4 v0, 0x4

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/ip;->g:Lc/d/b/a/e/a/ro;

    iget-boolean p1, p1, Lc/d/b/a/e/a/ro;->a:Z

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->K()V

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/ip;->e:Lc/d/b/a/e/a/to;

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p1, Lc/d/b/a/e/a/to;->m:Z

    .line 2
    iget-object p1, p0, Lc/d/b/a/e/a/ao;->c:Lc/d/b/a/e/a/wo;

    invoke-virtual {p1}, Lc/d/b/a/e/a/wo;->a()V

    sget-object p1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v0, Lc/d/b/a/e/a/zo;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/zo;-><init>(Lc/d/b/a/e/a/ip;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->H()V

    :cond_3
    :goto_0
    return-void
.end method

.method public final g(Lc/d/b/a/e/a/zn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ip;->h:Lc/d/b/a/e/a/zn;

    return-void
.end method

.method public final h(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_0

    iput-object p1, p0, Lc/d/b/a/e/a/ip;->k:Ljava/lang/String;

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    iput-object v0, p0, Lc/d/b/a/e/a/ip;->l:[Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->E()V

    :cond_0
    return-void
.end method

.method public final i()V
    .locals 4

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->C()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/gd2;->e:Lc/d/b/a/e/a/ld2;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/4 v2, 0x5

    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    const/4 v2, 0x1

    invoke-virtual {p0, v0, v2}, Lc/d/b/a/e/a/ip;->F(Landroid/view/Surface;Z)V

    iget-object v3, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v3, :cond_0

    .line 5
    iput-object v0, v3, Lc/d/b/a/e/a/yp;->l:Lc/d/b/a/e/a/xp;

    .line 6
    invoke-virtual {v3}, Lc/d/b/a/e/a/yp;->o()V

    iput-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    :cond_0
    iput v2, p0, Lc/d/b/a/e/a/ip;->n:I

    iput-boolean v1, p0, Lc/d/b/a/e/a/ip;->m:Z

    iput-boolean v1, p0, Lc/d/b/a/e/a/ip;->q:Z

    iput-boolean v1, p0, Lc/d/b/a/e/a/ip;->r:Z

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->e:Lc/d/b/a/e/a/to;

    .line 7
    iput-boolean v1, v0, Lc/d/b/a/e/a/to;->m:Z

    .line 8
    iget-object v0, p0, Lc/d/b/a/e/a/ao;->c:Lc/d/b/a/e/a/wo;

    invoke-virtual {v0}, Lc/d/b/a/e/a/wo;->a()V

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->e:Lc/d/b/a/e/a/to;

    invoke-virtual {v0}, Lc/d/b/a/e/a/to;->c()V

    return-void
.end method

.method public final j()V
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->D()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->g:Lc/d/b/a/e/a/ro;

    iget-boolean v0, v0, Lc/d/b/a/e/a/ro;->a:Z

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/yp;->k(Z)V

    .line 2
    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    .line 4
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/gd2;->a(Z)V

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->e:Lc/d/b/a/e/a/to;

    invoke-virtual {v0}, Lc/d/b/a/e/a/to;->e()V

    iget-object v0, p0, Lc/d/b/a/e/a/ao;->c:Lc/d/b/a/e/a/wo;

    .line 5
    iput-boolean v1, v0, Lc/d/b/a/e/a/wo;->d:Z

    invoke-virtual {v0}, Lc/d/b/a/e/a/wo;->b()V

    .line 6
    iget-object v0, p0, Lc/d/b/a/e/a/ao;->b:Lc/d/b/a/e/a/mo;

    .line 7
    iput-boolean v1, v0, Lc/d/b/a/e/a/mo;->c:Z

    .line 8
    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v1, Lc/d/b/a/e/a/bp;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/bp;-><init>(Lc/d/b/a/e/a/ip;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_1
    iput-boolean v1, p0, Lc/d/b/a/e/a/ip;->r:Z

    return-void
.end method

.method public final k()V
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->D()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->g:Lc/d/b/a/e/a/ro;

    iget-boolean v0, v0, Lc/d/b/a/e/a/ro;->a:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->K()V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/gd2;->a(Z)V

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->e:Lc/d/b/a/e/a/to;

    .line 3
    iput-boolean v1, v0, Lc/d/b/a/e/a/to;->m:Z

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/ao;->c:Lc/d/b/a/e/a/wo;

    invoke-virtual {v0}, Lc/d/b/a/e/a/wo;->a()V

    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v1, Lc/d/b/a/e/a/cp;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/cp;-><init>(Lc/d/b/a/e/a/ip;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method

.method public final l()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ao;->c:Lc/d/b/a/e/a/wo;

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/wo;->e:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    iget v1, v0, Lc/d/b/a/e/a/wo;->f:F

    :goto_0
    iget-boolean v0, v0, Lc/d/b/a/e/a/wo;->c:Z

    if-eqz v0, :cond_1

    move v2, v1

    :cond_1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v2, v0}, Lc/d/b/a/e/a/ip;->G(FZ)V

    return-void
.end method

.method public final m()I
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/gd2;->d()J

    move-result-wide v0

    long-to-int v0, v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final n()I
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/gd2;->e()J

    move-result-wide v0

    long-to-int v0, v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final o(I)V
    .locals 7

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->D()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    int-to-long v1, p1

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/gd2;->f()I

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/xd2;->f()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/xd2;->a()I

    move-result p1

    if-lez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/pd2;

    iget-object v0, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/pd2;-><init>(Lc/d/b/a/e/a/xd2;)V

    throw p1

    :cond_1
    :goto_0
    iget p1, v0, Lc/d/b/a/e/a/gd2;->l:I

    add-int/lit8 p1, p1, 0x1

    iput p1, v0, Lc/d/b/a/e/a/gd2;->l:I

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/xd2;->f()Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    iget-object v3, v0, Lc/d/b/a/e/a/gd2;->g:Lc/d/b/a/e/a/wd2;

    const/4 v4, 0x0

    invoke-virtual {p1, v4, v3}, Lc/d/b/a/e/a/xd2;->g(ILc/d/b/a/e/a/wd2;)Lc/d/b/a/e/a/wd2;

    invoke-static {v1, v2}, Lc/d/b/a/e/a/bd2;->b(J)J

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    iget-object v3, v0, Lc/d/b/a/e/a/gd2;->h:Lc/d/b/a/e/a/vd2;

    invoke-virtual {p1, v4, v3, v4}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object p1

    iget-wide v3, p1, Lc/d/b/a/e/a/vd2;->c:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, v3, v5

    :goto_1
    iput-wide v1, v0, Lc/d/b/a/e/a/gd2;->u:J

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->e:Lc/d/b/a/e/a/ld2;

    iget-object v3, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    invoke-static {v1, v2}, Lc/d/b/a/e/a/bd2;->b(J)J

    move-result-wide v1

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    new-instance v4, Lc/d/b/a/e/a/jd2;

    invoke-direct {v4, v3, v1, v2}, Lc/d/b/a/e/a/jd2;-><init>(Lc/d/b/a/e/a/xd2;J)V

    const/4 v1, 0x3

    invoke-virtual {p1, v1, v4}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 4
    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/dd2;

    invoke-interface {v0}, Lc/d/b/a/e/a/dd2;->d()V

    goto :goto_2

    :cond_3
    return-void
.end method

.method public final onMeasure(II)V
    .locals 4

    invoke-super {p0, p1, p2}, Landroid/view/TextureView;->onMeasure(II)V

    invoke-virtual {p0}, Landroid/view/TextureView;->getMeasuredWidth()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/TextureView;->getMeasuredHeight()I

    move-result p2

    iget v0, p0, Lc/d/b/a/e/a/ip;->u:F

    const/4 v1, 0x0

    cmpl-float v1, v0, v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    if-nez v1, :cond_1

    int-to-float v1, p1

    int-to-float v2, p2

    div-float v2, v1, v2

    cmpl-float v3, v0, v2

    if-lez v3, :cond_0

    div-float/2addr v1, v0

    float-to-int p2, v1

    :cond_0
    cmpg-float v1, v0, v2

    if-gez v1, :cond_1

    int-to-float p1, p2

    mul-float/2addr p1, v0

    float-to-int p1, p1

    :cond_1
    invoke-virtual {p0, p1, p2}, Landroid/view/TextureView;->setMeasuredDimension(II)V

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/qo;->a(II)V

    :cond_2
    return-void
.end method

.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 3

    iget-boolean v0, p0, Lc/d/b/a/e/a/ip;->p:Z

    if-eqz v0, :cond_2

    new-instance v0, Lc/d/b/a/e/a/qo;

    invoke-virtual {p0}, Landroid/view/TextureView;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/qo;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    .line 1
    iput p2, v0, Lc/d/b/a/e/a/qo;->n:I

    iput p3, v0, Lc/d/b/a/e/a/qo;->m:I

    iput-object p1, v0, Lc/d/b/a/e/a/qo;->p:Landroid/graphics/SurfaceTexture;

    .line 2
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/qo;->p:Landroid/graphics/SurfaceTexture;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v0, v2

    goto :goto_0

    :cond_0
    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/qo;->u:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    iget-object v0, v0, Lc/d/b/a/e/a/qo;->o:Landroid/graphics/SurfaceTexture;

    :goto_0
    if-eqz v0, :cond_1

    move-object p1, v0

    goto :goto_1

    .line 4
    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    invoke-virtual {v0}, Lc/d/b/a/e/a/qo;->b()V

    iput-object v2, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    :cond_2
    :goto_1
    new-instance v0, Landroid/view/Surface;

    invoke-direct {v0, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    iput-object v0, p0, Lc/d/b/a/e/a/ip;->i:Landroid/view/Surface;

    iget-object p1, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-nez p1, :cond_3

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->E()V

    goto :goto_2

    :cond_3
    const/4 p1, 0x1

    invoke-virtual {p0, v0, p1}, Lc/d/b/a/e/a/ip;->F(Landroid/view/Surface;Z)V

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->g:Lc/d/b/a/e/a/ro;

    iget-boolean v0, v0, Lc/d/b/a/e/a/ro;->a:Z

    if-nez v0, :cond_4

    .line 5
    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_4

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/yp;->k(Z)V

    .line 6
    :cond_4
    :goto_2
    iget p1, p0, Lc/d/b/a/e/a/ip;->s:I

    if-eqz p1, :cond_6

    iget v0, p0, Lc/d/b/a/e/a/ip;->t:I

    if-nez v0, :cond_5

    goto :goto_3

    .line 7
    :cond_5
    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/ip;->J(II)V

    goto :goto_4

    .line 8
    :cond_6
    :goto_3
    invoke-virtual {p0, p2, p3}, Lc/d/b/a/e/a/ip;->J(II)V

    :goto_4
    sget-object p1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance p2, Lc/d/b/a/e/a/dp;

    invoke-direct {p2, p0}, Lc/d/b/a/e/a/dp;-><init>(Lc/d/b/a/e/a/ip;)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->k()V

    iget-object p1, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/qo;->b()V

    iput-object v0, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    const/4 v1, 0x1

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->K()V

    iget-object p1, p0, Lc/d/b/a/e/a/ip;->i:Landroid/view/Surface;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/view/Surface;->release()V

    :cond_1
    iput-object v0, p0, Lc/d/b/a/e/a/ip;->i:Landroid/view/Surface;

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/ip;->F(Landroid/view/Surface;Z)V

    :cond_2
    sget-object p1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v0, Lc/d/b/a/e/a/fp;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/fp;-><init>(Lc/d/b/a/e/a/ip;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return v1
.end method

.method public final onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    if-eqz p1, :cond_0

    invoke-virtual {p1, p2, p3}, Lc/d/b/a/e/a/qo;->a(II)V

    :cond_0
    sget-object p1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v0, Lc/d/b/a/e/a/ep;

    invoke-direct {v0, p0, p2, p3}, Lc/d/b/a/e/a/ep;-><init>(Lc/d/b/a/e/a/ip;II)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->e:Lc/d/b/a/e/a/to;

    invoke-virtual {v0, p0}, Lc/d/b/a/e/a/to;->d(Lc/d/b/a/e/a/ao;)V

    iget-object v0, p0, Lc/d/b/a/e/a/ao;->b:Lc/d/b/a/e/a/mo;

    iget-object v1, p0, Lc/d/b/a/e/a/ip;->h:Lc/d/b/a/e/a/zn;

    invoke-virtual {v0, p1, v1}, Lc/d/b/a/e/a/mo;->a(Landroid/graphics/SurfaceTexture;Lc/d/b/a/e/a/zn;)V

    return-void
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x39

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "AdExoPlayerView3 window visibility changed to "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v1, Lc/d/b/a/e/a/gp;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/a/gp;-><init>(Lc/d/b/a/e/a/ip;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    invoke-super {p0, p1}, Landroid/view/TextureView;->onWindowVisibilityChanged(I)V

    return-void
.end method

.method public final p(FF)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->o:Lc/d/b/a/e/a/qo;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/qo;->c(FF)V

    :cond_0
    return-void
.end method

.method public final q()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/ip;->s:I

    return v0
.end method

.method public final r()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/ip;->t:I

    return v0
.end method

.method public final s()J
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_1

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/e/a/yp;->m()Z

    move-result v1

    if-nez v1, :cond_0

    iget v0, v0, Lc/d/b/a/e/a/yp;->m:I

    int-to-long v0, v0

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    :goto_0
    return-wide v0

    :cond_1
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public final t()J
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/yp;->p()J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public final u()J
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/yp;->q()J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public final v()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    .line 1
    iget v0, v0, Lc/d/b/a/e/a/yp;->n:I

    return v0

    :cond_0
    const/4 v0, -0x1

    return v0
.end method

.method public final w(Ljava/lang/String;[Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    .line 1
    iput-object p1, p0, Lc/d/b/a/e/a/ip;->k:Ljava/lang/String;

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    iput-object v0, p0, Lc/d/b/a/e/a/ip;->l:[Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->E()V

    .line 2
    :cond_0
    iput-object p1, p0, Lc/d/b/a/e/a/ip;->k:Ljava/lang/String;

    array-length p1, p2

    invoke-static {p2, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/ip;->l:[Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ip;->E()V

    :cond_1
    return-void
.end method

.method public final x(I)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->c:Lc/d/b/a/e/a/np;

    .line 2
    monitor-enter v0

    int-to-long v1, p1

    const-wide/16 v3, 0x3e8

    mul-long/2addr v1, v3

    :try_start_0
    iput-wide v1, v0, Lc/d/b/a/e/a/np;->b:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :cond_0
    return-void
.end method

.method public final y(I)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->c:Lc/d/b/a/e/a/np;

    .line 2
    monitor-enter v0

    int-to-long v1, p1

    const-wide/16 v3, 0x3e8

    mul-long/2addr v1, v3

    :try_start_0
    iput-wide v1, v0, Lc/d/b/a/e/a/np;->c:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :cond_0
    return-void
.end method

.method public final z(I)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ip;->j:Lc/d/b/a/e/a/yp;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->c:Lc/d/b/a/e/a/np;

    .line 2
    monitor-enter v0

    int-to-long v1, p1

    const-wide/16 v3, 0x3e8

    mul-long/2addr v1, v3

    :try_start_0
    iput-wide v1, v0, Lc/d/b/a/e/a/np;->d:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :cond_0
    return-void
.end method
