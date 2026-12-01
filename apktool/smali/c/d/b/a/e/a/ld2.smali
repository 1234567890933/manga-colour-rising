.class public final Lc/d/b/a/e/a/ld2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;
.implements Lc/d/b/a/e/a/bi2;
.implements Lc/d/b/a/e/a/dj2;
.implements Lc/d/b/a/e/a/di2;


# instance fields
.field public A:I

.field public B:Lc/d/b/a/e/a/jd2;

.field public C:J

.field public D:Lc/d/b/a/e/a/hd2;

.field public E:Lc/d/b/a/e/a/hd2;

.field public F:Lc/d/b/a/e/a/hd2;

.field public G:Lc/d/b/a/e/a/xd2;

.field public H:Z

.field public volatile I:I

.field public volatile J:I

.field public final K:Lc/d/b/a/e/a/np;

.field public final b:[Lc/d/b/a/e/a/sd2;

.field public final c:[Lc/d/b/a/e/a/ad2;

.field public final d:Lc/d/b/a/e/a/aj2;

.field public final e:Lc/d/b/a/e/a/fk2;

.field public final f:Landroid/os/Handler;

.field public final g:Landroid/os/HandlerThread;

.field public final h:Landroid/os/Handler;

.field public final i:Lc/d/b/a/e/a/gd2;

.field public final j:Lc/d/b/a/e/a/wd2;

.field public final k:Lc/d/b/a/e/a/vd2;

.field public l:Lc/d/b/a/e/a/id2;

.field public m:Lc/d/b/a/e/a/rd2;

.field public n:Lc/d/b/a/e/a/sd2;

.field public o:Lc/d/b/a/e/a/zj2;

.field public p:Lc/d/b/a/e/a/ei2;

.field public q:[Lc/d/b/a/e/a/sd2;

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:I

.field public w:I

.field public x:I

.field public y:I

.field public z:J


# direct methods
.method public constructor <init>([Lc/d/b/a/e/a/sd2;Lc/d/b/a/e/a/aj2;Lc/d/b/a/e/a/np;ZLandroid/os/Handler;Lc/d/b/a/e/a/id2;Lc/d/b/a/e/a/gd2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->b:[Lc/d/b/a/e/a/sd2;

    iput-object p2, p0, Lc/d/b/a/e/a/ld2;->d:Lc/d/b/a/e/a/aj2;

    iput-object p3, p0, Lc/d/b/a/e/a/ld2;->K:Lc/d/b/a/e/a/np;

    iput-boolean p4, p0, Lc/d/b/a/e/a/ld2;->s:Z

    const/4 p3, 0x0

    iput p3, p0, Lc/d/b/a/e/a/ld2;->w:I

    iput-object p5, p0, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    const/4 p4, 0x1

    iput p4, p0, Lc/d/b/a/e/a/ld2;->v:I

    iput-object p6, p0, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iput-object p7, p0, Lc/d/b/a/e/a/ld2;->i:Lc/d/b/a/e/a/gd2;

    const/4 p4, 0x2

    new-array p5, p4, [Lc/d/b/a/e/a/ad2;

    iput-object p5, p0, Lc/d/b/a/e/a/ld2;->c:[Lc/d/b/a/e/a/ad2;

    move p5, p3

    :goto_0
    if-ge p5, p4, :cond_0

    aget-object p6, p1, p5

    invoke-interface {p6, p5}, Lc/d/b/a/e/a/sd2;->L(I)V

    iget-object p6, p0, Lc/d/b/a/e/a/ld2;->c:[Lc/d/b/a/e/a/ad2;

    aget-object p7, p1, p5

    invoke-interface {p7}, Lc/d/b/a/e/a/sd2;->a()Lc/d/b/a/e/a/ad2;

    move-result-object p7

    aput-object p7, p6, p5

    add-int/lit8 p5, p5, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/fk2;

    invoke-direct {p1}, Lc/d/b/a/e/a/fk2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    new-array p1, p3, [Lc/d/b/a/e/a/sd2;

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    new-instance p1, Lc/d/b/a/e/a/wd2;

    invoke-direct {p1}, Lc/d/b/a/e/a/wd2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    new-instance p1, Lc/d/b/a/e/a/vd2;

    invoke-direct {p1}, Lc/d/b/a/e/a/vd2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    .line 1
    iput-object p0, p2, Lc/d/b/a/e/a/aj2;->a:Lc/d/b/a/e/a/dj2;

    .line 2
    sget-object p1, Lc/d/b/a/e/a/rd2;->c:Lc/d/b/a/e/a/rd2;

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->m:Lc/d/b/a/e/a/rd2;

    new-instance p1, Landroid/os/HandlerThread;

    const/16 p2, -0x10

    const-string p3, "ExoPlayerImplInternal:Handler"

    invoke-direct {p1, p3, p2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->g:Landroid/os/HandlerThread;

    invoke-virtual {p1}, Landroid/os/HandlerThread;->start()V

    new-instance p2, Landroid/os/Handler;

    invoke-virtual {p1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-direct {p2, p1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p2, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    return-void
.end method

.method public static final n(Lc/d/b/a/e/a/sd2;)V
    .locals 2

    invoke-interface {p0}, Lc/d/b/a/e/a/sd2;->c()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-interface {p0}, Lc/d/b/a/e/a/sd2;->u()V

    :cond_0
    return-void
.end method

.method public static final o(Lc/d/b/a/e/a/hd2;)V
    .locals 0

    :goto_0
    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/hd2;->e()V

    iget-object p0, p0, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-eqz v0, :cond_3

    iget-boolean v1, v0, Lc/d/b/a/e/a/hd2;->j:Z

    if-nez v1, :cond_3

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    if-ne v1, v0, :cond_3

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, v0, v2

    invoke-interface {v3}, Lc/d/b/a/e/a/sd2;->h()Z

    move-result v3

    if-nez v3, :cond_1

    return-void

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-object v0, v0, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {v0}, Lc/d/b/a/e/a/ci2;->d()V

    :cond_3
    return-void
.end method

.method public final a(Ljava/lang/Object;I)V
    .locals 4

    new-instance v0, Lc/d/b/a/e/a/id2;

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    invoke-direct {v0, v1, v2, v3}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v0, p0, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/ld2;->c(Ljava/lang/Object;I)V

    new-instance p1, Lc/d/b/a/e/a/id2;

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct {p1, v1, v2, v3}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    const/4 p1, 0x4

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ld2;->p(I)V

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/ld2;->y(Z)V

    return-void
.end method

.method public final b(Lc/d/b/a/e/a/ci2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/16 v1, 0x8

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method

.method public final c(Ljava/lang/Object;I)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    new-instance v1, Lc/d/b/a/e/a/kd2;

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v3, p0, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    invoke-direct {v1, v2, p1, v3, p2}, Lc/d/b/a/e/a/kd2;-><init>(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;Lc/d/b/a/e/a/id2;I)V

    const/4 p1, 0x6

    invoke-virtual {v0, p1, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method

.method public final d(ILc/d/b/a/e/a/xd2;Lc/d/b/a/e/a/xd2;)I
    .locals 6

    invoke-virtual {p2}, Lc/d/b/a/e/a/xd2;->c()I

    move-result v0

    const/4 v1, -0x1

    const/4 v2, 0x0

    move v3, v1

    :goto_0
    if-ge v2, v0, :cond_0

    if-ne v3, v1, :cond_0

    iget-object v3, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    iget-object v4, p0, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    iget v5, p0, Lc/d/b/a/e/a/ld2;->w:I

    invoke-virtual {p2, p1, v3, v4, v5}, Lc/d/b/a/e/a/xd2;->h(ILc/d/b/a/e/a/vd2;Lc/d/b/a/e/a/wd2;I)I

    move-result p1

    iget-object v3, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    const/4 v4, 0x1

    invoke-virtual {p2, p1, v3, v4}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v3

    iget-object v3, v3, Lc/d/b/a/e/a/vd2;->b:Ljava/lang/Object;

    invoke-virtual {p3, v3}, Lc/d/b/a/e/a/xd2;->e(Ljava/lang/Object;)I

    move-result v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return v3
.end method

.method public final bridge synthetic e(Lc/d/b/a/e/a/oi2;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/ci2;

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/16 v1, 0x9

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method

.method public final f(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V
    .locals 1

    iget-object p2, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    const/4 v0, 0x7

    invoke-virtual {p2, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method

.method public final g(I)Z
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, v2}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    invoke-virtual {v0, v2, v1}, Lc/d/b/a/e/a/xd2;->g(ILc/d/b/a/e/a/wd2;)Lc/d/b/a/e/a/wd2;

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    iget-object v3, p0, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    iget v4, p0, Lc/d/b/a/e/a/ld2;->w:I

    invoke-virtual {v0, p1, v1, v3, v4}, Lc/d/b/a/e/a/xd2;->h(ILc/d/b/a/e/a/vd2;Lc/d/b/a/e/a/wd2;I)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v2
.end method

.method public final h(Lc/d/b/a/e/a/jd2;)Landroid/util/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/jd2;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v0, p1, Lc/d/b/a/e/a/jd2;->a:Lc/d/b/a/e/a/xd2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/xd2;->f()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    :cond_0
    :try_start_0
    iget-wide v4, p1, Lc/d/b/a/e/a/jd2;->b:J

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    move-object v1, p0

    move-object v2, v0

    .line 1
    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/ld2;->j(Lc/d/b/a/e/a/xd2;IJJ)Landroid/util/Pair;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    if-ne v1, v0, :cond_1

    return-object p1

    :cond_1
    iget-object v2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v3, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    const/4 v4, 0x1

    invoke-virtual {v0, v2, v3, v4}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v2

    iget-object v2, v2, Lc/d/b/a/e/a/vd2;->b:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/xd2;->e(Ljava/lang/Object;)I

    move-result v1

    const/4 v2, -0x1

    const/4 v3, 0x0

    if-eq v1, v2, :cond_2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Long;

    invoke-static {v0, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    return-object p1

    :cond_2
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    invoke-virtual {p0, p1, v0, v1}, Lc/d/b/a/e/a/ld2;->d(ILc/d/b/a/e/a/xd2;Lc/d/b/a/e/a/xd2;)I

    move-result p1

    if-eq p1, v2, :cond_3

    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {p1, v3, v0, v3}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ld2;->i()Landroid/util/Pair;

    move-result-object p1

    return-object p1

    :cond_3
    const/4 p1, 0x0

    return-object p1

    :catch_0
    new-instance p1, Lc/d/b/a/e/a/pd2;

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/pd2;-><init>(Lc/d/b/a/e/a/xd2;)V

    throw p1
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 34

    move-object/from16 v8, p0

    move-object/from16 v1, p1

    const/4 v10, 0x1

    :try_start_0
    iget v2, v1, Landroid/os/Message;->what:I
    :try_end_0
    .catch Lc/d/b/a/e/a/cd2; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_2

    const-wide/16 v3, 0x0

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v13, 0x4

    const/4 v14, 0x7

    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v7, 0x3

    const/4 v15, 0x0

    const/4 v9, 0x2

    packed-switch v2, :pswitch_data_0

    move v1, v15

    return v1

    :pswitch_0
    :try_start_1
    iget v1, v1, Landroid/os/Message;->arg1:I

    iput v1, v8, Lc/d/b/a/e/a/ld2;->w:I

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-nez v2, :cond_0

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    :cond_0
    if-nez v2, :cond_1

    goto/16 :goto_5

    :cond_1
    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    if-ne v2, v3, :cond_2

    move v3, v10

    goto :goto_0

    :cond_2
    move v3, v15

    :goto_0
    iget-object v4, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-ne v2, v4, :cond_3

    move v4, v10

    goto :goto_1

    :cond_3
    move v4, v15

    :goto_1
    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget v11, v2, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v12, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    iget-object v14, v8, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    invoke-virtual {v7, v11, v12, v14, v1}, Lc/d/b/a/e/a/xd2;->h(ILc/d/b/a/e/a/vd2;Lc/d/b/a/e/a/wd2;I)I

    move-result v7

    :goto_2
    iget-object v11, v2, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    if-eqz v11, :cond_6

    if-eq v7, v5, :cond_6

    iget v12, v11, Lc/d/b/a/e/a/hd2;->g:I

    if-ne v12, v7, :cond_6

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    if-ne v11, v2, :cond_4

    move v2, v10

    goto :goto_3

    :cond_4
    move v2, v15

    :goto_3
    or-int/2addr v3, v2

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-ne v11, v2, :cond_5

    move v2, v10

    goto :goto_4

    :cond_5
    move v2, v15

    :goto_4
    or-int/2addr v4, v2

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    iget-object v14, v8, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    invoke-virtual {v2, v12, v7, v14, v1}, Lc/d/b/a/e/a/xd2;->h(ILc/d/b/a/e/a/vd2;Lc/d/b/a/e/a/wd2;I)I

    move-result v7

    move-object v2, v11

    goto :goto_2

    :cond_6
    if-eqz v11, :cond_7

    invoke-static {v11}, Lc/d/b/a/e/a/ld2;->o(Lc/d/b/a/e/a/hd2;)V

    iput-object v6, v2, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    :cond_7
    iget v5, v2, Lc/d/b/a/e/a/hd2;->g:I

    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/ld2;->g(I)Z

    move-result v5

    iput-boolean v5, v2, Lc/d/b/a/e/a/hd2;->i:Z

    if-nez v4, :cond_8

    iput-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    :cond_8
    if-nez v3, :cond_9

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-eqz v2, :cond_9

    iget v2, v2, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v3, v3, Lc/d/b/a/e/a/id2;->c:J

    invoke-virtual {v8, v2, v3, v4}, Lc/d/b/a/e/a/ld2;->v(IJ)J

    move-result-wide v3

    new-instance v5, Lc/d/b/a/e/a/id2;

    invoke-direct {v5, v2, v3, v4}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v5, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    :cond_9
    iget v2, v8, Lc/d/b/a/e/a/ld2;->v:I

    if-ne v2, v13, :cond_a

    if-eqz v1, :cond_a

    invoke-virtual {v8, v9}, Lc/d/b/a/e/a/ld2;->p(I)V

    :cond_a
    :goto_5
    return v10

    :pswitch_1
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, [Lc/d/b/a/e/a/ed2;
    :try_end_1
    .catch Lc/d/b/a/e/a/cd2; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2

    :try_start_2
    array-length v2, v1

    :goto_6
    if-ge v15, v2, :cond_b

    aget-object v3, v1, v15

    iget-object v4, v3, Lc/d/b/a/e/a/ed2;->a:Lc/d/b/a/e/a/sd2;

    iget v5, v3, Lc/d/b/a/e/a/ed2;->b:I

    iget-object v3, v3, Lc/d/b/a/e/a/ed2;->c:Ljava/lang/Object;

    invoke-interface {v4, v5, v3}, Lc/d/b/a/e/a/sd2;->o(ILjava/lang/Object;)V

    add-int/lit8 v15, v15, 0x1

    goto :goto_6

    :cond_b
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->p:Lc/d/b/a/e/a/ei2;

    if-eqz v1, :cond_c

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    invoke-virtual {v1, v9}, Landroid/os/Handler;->sendEmptyMessage(I)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_c
    :try_start_3
    monitor-enter p0
    :try_end_3
    .catch Lc/d/b/a/e/a/cd2; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_2

    :try_start_4
    iget v1, v8, Lc/d/b/a/e/a/ld2;->y:I

    add-int/2addr v1, v10

    iput v1, v8, Lc/d/b/a/e/a/ld2;->y:I

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->notifyAll()V

    monitor-exit p0

    return v10

    :catchall_0
    move-exception v0

    move-object v1, v0

    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    throw v1

    :catchall_1
    move-exception v0

    move-object v1, v0

    monitor-enter p0
    :try_end_5
    .catch Lc/d/b/a/e/a/cd2; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_2

    :try_start_6
    iget v2, v8, Lc/d/b/a/e/a/ld2;->y:I

    add-int/2addr v2, v10

    iput v2, v8, Lc/d/b/a/e/a/ld2;->y:I

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->notifyAll()V

    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    throw v1
    :try_end_7
    .catch Lc/d/b/a/e/a/cd2; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_2

    :catchall_2
    move-exception v0

    move-object v1, v0

    :try_start_8
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :try_start_9
    throw v1

    :pswitch_2
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-eqz v1, :cond_1c

    move v2, v10

    :goto_7
    if-eqz v1, :cond_1c

    iget-boolean v3, v1, Lc/d/b/a/e/a/hd2;->j:Z

    if-nez v3, :cond_d

    goto/16 :goto_f

    :cond_d
    invoke-virtual {v1}, Lc/d/b/a/e/a/hd2;->b()Z

    move-result v3

    if-eqz v3, :cond_1a

    if-eqz v2, :cond_17

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-eq v2, v3, :cond_e

    move v2, v10

    goto :goto_8

    :cond_e
    move v2, v15

    :goto_8
    iget-object v3, v3, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    invoke-static {v3}, Lc/d/b/a/e/a/ld2;->o(Lc/d/b/a/e/a/hd2;)V

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iput-object v6, v3, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    iput-object v3, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iput-object v3, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    new-array v4, v9, [Z

    iget-object v5, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v11, v5, Lc/d/b/a/e/a/id2;->c:J

    invoke-virtual {v3, v11, v12, v2, v4}, Lc/d/b/a/e/a/hd2;->d(JZ[Z)J

    move-result-wide v2

    iget-object v5, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v11, v5, Lc/d/b/a/e/a/id2;->c:J

    cmp-long v5, v2, v11

    if-eqz v5, :cond_f

    iget-object v5, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iput-wide v2, v5, Lc/d/b/a/e/a/id2;->c:J

    invoke-virtual {v8, v2, v3}, Lc/d/b/a/e/a/ld2;->w(J)V

    :cond_f
    new-array v2, v9, [Z

    move v3, v15

    move v5, v3

    :goto_9
    if-ge v3, v9, :cond_16

    iget-object v11, v8, Lc/d/b/a/e/a/ld2;->b:[Lc/d/b/a/e/a/sd2;

    aget-object v11, v11, v3

    invoke-interface {v11}, Lc/d/b/a/e/a/sd2;->c()I

    move-result v12

    if-eqz v12, :cond_10

    move v12, v10

    goto :goto_a

    :cond_10
    move v12, v15

    :goto_a
    aput-boolean v12, v2, v3

    iget-object v13, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v13, v13, Lc/d/b/a/e/a/hd2;->d:[Lc/d/b/a/e/a/xh2;

    aget-object v13, v13, v3

    if-eqz v13, :cond_11

    add-int/lit8 v5, v5, 0x1

    :cond_11
    if-eqz v12, :cond_15

    invoke-interface {v11}, Lc/d/b/a/e/a/sd2;->i()Lc/d/b/a/e/a/xh2;

    move-result-object v12

    if-eq v13, v12, :cond_14

    iget-object v12, v8, Lc/d/b/a/e/a/ld2;->n:Lc/d/b/a/e/a/sd2;

    if-ne v11, v12, :cond_13

    if-nez v13, :cond_12

    iget-object v12, v8, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    iget-object v13, v8, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    invoke-virtual {v12, v13}, Lc/d/b/a/e/a/fk2;->b(Lc/d/b/a/e/a/zj2;)V

    :cond_12
    iput-object v6, v8, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    iput-object v6, v8, Lc/d/b/a/e/a/ld2;->n:Lc/d/b/a/e/a/sd2;

    :cond_13
    invoke-static {v11}, Lc/d/b/a/e/a/ld2;->n(Lc/d/b/a/e/a/sd2;)V

    invoke-interface {v11}, Lc/d/b/a/e/a/sd2;->n()V

    goto :goto_b

    :cond_14
    aget-boolean v12, v4, v3

    if-eqz v12, :cond_15

    iget-wide v12, v8, Lc/d/b/a/e/a/ld2;->C:J

    invoke-interface {v11, v12, v13}, Lc/d/b/a/e/a/sd2;->b(J)V

    :cond_15
    :goto_b
    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_16
    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    iget-object v1, v1, Lc/d/b/a/e/a/hd2;->m:Lc/d/b/a/e/a/ej2;

    invoke-virtual {v3, v7, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    invoke-virtual {v8, v2, v5}, Lc/d/b/a/e/a/ld2;->m([ZI)V

    goto :goto_d

    :cond_17
    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    :goto_c
    iget-object v1, v1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    if-eqz v1, :cond_18

    invoke-virtual {v1}, Lc/d/b/a/e/a/hd2;->e()V

    goto :goto_c

    :cond_18
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iput-object v6, v1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    iget-boolean v2, v1, Lc/d/b/a/e/a/hd2;->j:Z

    if-eqz v2, :cond_19

    iget-wide v2, v1, Lc/d/b/a/e/a/hd2;->h:J

    iget-wide v4, v8, Lc/d/b/a/e/a/ld2;->C:J

    iget-wide v6, v1, Lc/d/b/a/e/a/hd2;->f:J

    sub-long/2addr v6, v2

    sub-long/2addr v4, v6

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    invoke-virtual {v3, v1, v2}, Lc/d/b/a/e/a/hd2;->c(J)J

    :cond_19
    :goto_d
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->k()V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->t()V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    invoke-virtual {v1, v9}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    goto :goto_f

    :cond_1a
    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    if-ne v1, v3, :cond_1b

    move v3, v15

    goto :goto_e

    :cond_1b
    move v3, v10

    :goto_e
    and-int/2addr v2, v3

    iget-object v1, v1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    goto/16 :goto_7

    :cond_1c
    :goto_f
    return v10

    :pswitch_3
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/ci2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-eqz v2, :cond_1d

    iget-object v2, v2, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    if-ne v2, v1, :cond_1d

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->k()V

    :cond_1d
    return v10

    :pswitch_4
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/ci2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-eqz v2, :cond_20

    iget-object v3, v2, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    if-eq v3, v1, :cond_1e

    goto :goto_10

    :cond_1e
    iput-boolean v10, v2, Lc/d/b/a/e/a/hd2;->j:Z

    invoke-virtual {v2}, Lc/d/b/a/e/a/hd2;->b()Z

    iget-wide v3, v2, Lc/d/b/a/e/a/hd2;->h:J

    invoke-virtual {v2, v3, v4}, Lc/d/b/a/e/a/hd2;->c(J)J

    move-result-wide v3

    iput-wide v3, v2, Lc/d/b/a/e/a/hd2;->h:J

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-nez v1, :cond_1f

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iget-wide v1, v1, Lc/d/b/a/e/a/hd2;->h:J

    invoke-virtual {v8, v1, v2}, Lc/d/b/a/e/a/ld2;->w(J)V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/ld2;->l(Lc/d/b/a/e/a/hd2;)V

    :cond_1f
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->k()V

    :cond_20
    :goto_10
    return v10

    :pswitch_5
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroid/util/Pair;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Lc/d/b/a/e/a/xd2;

    iput-object v3, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    if-nez v2, :cond_24

    iget v4, v8, Lc/d/b/a/e/a/ld2;->A:I

    if-lez v4, :cond_22

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->B:Lc/d/b/a/e/a/jd2;

    invoke-virtual {v8, v3}, Lc/d/b/a/e/a/ld2;->h(Lc/d/b/a/e/a/jd2;)Landroid/util/Pair;

    move-result-object v3

    iget v4, v8, Lc/d/b/a/e/a/ld2;->A:I

    iput v15, v8, Lc/d/b/a/e/a/ld2;->A:I

    iput-object v6, v8, Lc/d/b/a/e/a/ld2;->B:Lc/d/b/a/e/a/jd2;

    if-nez v3, :cond_21

    goto :goto_12

    :cond_21
    new-instance v7, Lc/d/b/a/e/a/id2;

    iget-object v9, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v11

    invoke-direct {v7, v9, v11, v12}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v7, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    goto :goto_11

    :cond_22
    iget-object v4, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v13, v4, Lc/d/b/a/e/a/id2;->b:J

    cmp-long v4, v13, v11

    if-nez v4, :cond_24

    invoke-virtual {v3}, Lc/d/b/a/e/a/xd2;->f()Z

    move-result v3

    if-eqz v3, :cond_23

    invoke-virtual {v8, v1, v15}, Lc/d/b/a/e/a/ld2;->a(Ljava/lang/Object;I)V

    goto/16 :goto_19

    :cond_23
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->i()Landroid/util/Pair;

    move-result-object v3

    new-instance v4, Lc/d/b/a/e/a/id2;

    iget-object v7, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v11

    invoke-direct {v4, v7, v11, v12}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v4, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    :cond_24
    move v4, v15

    :goto_11
    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-nez v3, :cond_25

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    :cond_25
    if-nez v3, :cond_26

    goto/16 :goto_18

    :cond_26
    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v9, v3, Lc/d/b/a/e/a/hd2;->b:Ljava/lang/Object;

    invoke-virtual {v7, v9}, Lc/d/b/a/e/a/xd2;->e(Ljava/lang/Object;)I

    move-result v7

    if-ne v7, v5, :cond_2a

    iget v6, v3, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    invoke-virtual {v8, v6, v2, v7}, Lc/d/b/a/e/a/ld2;->d(ILc/d/b/a/e/a/xd2;Lc/d/b/a/e/a/xd2;)I

    move-result v2

    if-ne v2, v5, :cond_27

    :goto_12
    invoke-virtual {v8, v1, v4}, Lc/d/b/a/e/a/ld2;->a(Ljava/lang/Object;I)V

    goto/16 :goto_19

    :cond_27
    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v6, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {v2, v15, v6, v15}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->i()Landroid/util/Pair;

    move-result-object v2

    iget-object v6, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v11

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {v2, v6, v7, v10}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    iget-object v2, v2, Lc/d/b/a/e/a/vd2;->b:Ljava/lang/Object;

    iput v5, v3, Lc/d/b/a/e/a/hd2;->g:I

    :goto_13
    iget-object v3, v3, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    if-eqz v3, :cond_29

    iget-object v7, v3, Lc/d/b/a/e/a/hd2;->b:Ljava/lang/Object;

    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eq v10, v7, :cond_28

    move v7, v5

    goto :goto_14

    :cond_28
    move v7, v6

    :goto_14
    iput v7, v3, Lc/d/b/a/e/a/hd2;->g:I

    goto :goto_13

    :cond_29
    invoke-virtual {v8, v6, v11, v12}, Lc/d/b/a/e/a/ld2;->v(IJ)J

    move-result-wide v2

    new-instance v5, Lc/d/b/a/e/a/id2;

    invoke-direct {v5, v6, v2, v3}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v5, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    goto/16 :goto_18

    :cond_2a
    invoke-virtual {v8, v15}, Lc/d/b/a/e/a/ld2;->g(I)Z

    move-result v2

    iput v15, v3, Lc/d/b/a/e/a/hd2;->g:I

    iput-boolean v2, v3, Lc/d/b/a/e/a/hd2;->i:Z

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    if-ne v3, v2, :cond_2b

    move v2, v10

    goto :goto_15

    :cond_2b
    move v2, v15

    :goto_15
    iget-object v9, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget v11, v9, Lc/d/b/a/e/a/id2;->a:I

    if-eqz v11, :cond_2c

    new-instance v11, Lc/d/b/a/e/a/id2;

    iget-wide v12, v9, Lc/d/b/a/e/a/id2;->b:J

    invoke-direct {v11, v15, v12, v13}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iget-wide v12, v9, Lc/d/b/a/e/a/id2;->c:J

    iput-wide v12, v11, Lc/d/b/a/e/a/id2;->c:J

    iget-wide v12, v9, Lc/d/b/a/e/a/id2;->d:J

    iput-wide v12, v11, Lc/d/b/a/e/a/id2;->d:J

    iput-object v11, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    :cond_2c
    :goto_16
    iget-object v9, v3, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    if-eqz v9, :cond_30

    iget-object v11, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v12, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    iget-object v13, v8, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    iget v14, v8, Lc/d/b/a/e/a/ld2;->w:I

    invoke-virtual {v11, v7, v12, v13, v14}, Lc/d/b/a/e/a/xd2;->h(ILc/d/b/a/e/a/vd2;Lc/d/b/a/e/a/wd2;I)I

    move-result v7

    if-eq v7, v5, :cond_2e

    iget-object v11, v9, Lc/d/b/a/e/a/hd2;->b:Ljava/lang/Object;

    iget-object v12, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v13, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {v12, v7, v13, v10}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v12

    iget-object v12, v12, Lc/d/b/a/e/a/vd2;->b:Ljava/lang/Object;

    invoke-virtual {v11, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2e

    invoke-virtual {v8, v7}, Lc/d/b/a/e/a/ld2;->g(I)Z

    move-result v3

    iput v7, v9, Lc/d/b/a/e/a/hd2;->g:I

    iput-boolean v3, v9, Lc/d/b/a/e/a/hd2;->i:Z

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    if-ne v9, v3, :cond_2d

    move v3, v10

    goto :goto_17

    :cond_2d
    move v3, v15

    :goto_17
    or-int/2addr v2, v3

    move-object v3, v9

    goto :goto_16

    :cond_2e
    if-nez v2, :cond_2f

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget v2, v2, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v5, v3, Lc/d/b/a/e/a/id2;->c:J

    invoke-virtual {v8, v2, v5, v6}, Lc/d/b/a/e/a/ld2;->v(IJ)J

    move-result-wide v5

    new-instance v3, Lc/d/b/a/e/a/id2;

    invoke-direct {v3, v2, v5, v6}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v3, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    goto :goto_18

    :cond_2f
    iput-object v3, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iput-object v6, v3, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    invoke-static {v9}, Lc/d/b/a/e/a/ld2;->o(Lc/d/b/a/e/a/hd2;)V

    :cond_30
    :goto_18
    invoke-virtual {v8, v1, v4}, Lc/d/b/a/e/a/ld2;->c(Ljava/lang/Object;I)V

    :goto_19
    return v10

    :pswitch_6
    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/ld2;->y(Z)V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->K:Lc/d/b/a/e/a/np;

    invoke-virtual {v1}, Lc/d/b/a/e/a/np;->b()V

    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/ld2;->p(I)V

    monitor-enter p0
    :try_end_9
    .catch Lc/d/b/a/e/a/cd2; {:try_start_9 .. :try_end_9} :catch_1
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_9 .. :try_end_9} :catch_2

    :try_start_a
    iput-boolean v10, v8, Lc/d/b/a/e/a/ld2;->r:Z

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->notifyAll()V

    monitor-exit p0

    return v10

    :catchall_3
    move-exception v0

    move-object v1, v0

    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    :try_start_b
    throw v1

    :pswitch_7
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->x()V

    return v10

    :pswitch_8
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/rd2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    if-eqz v2, :cond_31

    invoke-interface {v2, v1}, Lc/d/b/a/e/a/zj2;->p(Lc/d/b/a/e/a/rd2;)Lc/d/b/a/e/a/rd2;

    move-result-object v1

    goto :goto_1a

    :cond_31
    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/fk2;->p(Lc/d/b/a/e/a/rd2;)Lc/d/b/a/e/a/rd2;

    :goto_1a
    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->m:Lc/d/b/a/e/a/rd2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    invoke-virtual {v2, v14, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    return v10

    :pswitch_9
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/jd2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    if-nez v2, :cond_32

    iget v2, v8, Lc/d/b/a/e/a/ld2;->A:I

    add-int/2addr v2, v10

    iput v2, v8, Lc/d/b/a/e/a/ld2;->A:I

    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->B:Lc/d/b/a/e/a/jd2;

    goto/16 :goto_1f

    :cond_32
    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/ld2;->h(Lc/d/b/a/e/a/jd2;)Landroid/util/Pair;

    move-result-object v2

    if-nez v2, :cond_33

    new-instance v1, Lc/d/b/a/e/a/id2;

    invoke-direct {v1, v15, v3, v4}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    invoke-virtual {v2, v13, v10, v15, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    new-instance v1, Lc/d/b/a/e/a/id2;

    invoke-direct {v1, v15, v11, v12}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    invoke-virtual {v8, v13}, Lc/d/b/a/e/a/ld2;->p(I)V

    invoke-virtual {v8, v15}, Lc/d/b/a/e/a/ld2;->y(Z)V

    goto :goto_1f

    :cond_33
    iget-wide v3, v1, Lc/d/b/a/e/a/jd2;->b:J

    cmp-long v1, v3, v11

    if-nez v1, :cond_34

    move v1, v10

    goto :goto_1b

    :cond_34
    move v1, v15

    :goto_1b
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4
    :try_end_b
    .catch Lc/d/b/a/e/a/cd2; {:try_start_b .. :try_end_b} :catch_1
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_b .. :try_end_b} :catch_2

    :try_start_c
    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget v6, v2, Lc/d/b/a/e/a/id2;->a:I

    if-ne v3, v6, :cond_35

    const-wide/16 v16, 0x3e8

    div-long v6, v4, v16

    iget-wide v11, v2, Lc/d/b/a/e/a/id2;->c:J

    div-long v11, v11, v16
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    cmp-long v2, v6, v11

    if-nez v2, :cond_35

    :try_start_d
    new-instance v2, Lc/d/b/a/e/a/id2;

    invoke-direct {v2, v3, v4, v5}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v2, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    :goto_1c
    invoke-virtual {v3, v13, v1, v15, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1
    :try_end_d
    .catch Lc/d/b/a/e/a/cd2; {:try_start_d .. :try_end_d} :catch_1
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_d .. :try_end_d} :catch_2

    goto :goto_1e

    :cond_35
    :try_start_e
    invoke-virtual {v8, v3, v4, v5}, Lc/d/b/a/e/a/ld2;->v(IJ)J

    move-result-wide v6
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    cmp-long v2, v4, v6

    if-eqz v2, :cond_36

    move v2, v10

    goto :goto_1d

    :cond_36
    move v2, v15

    :goto_1d
    or-int/2addr v1, v2

    :try_start_f
    new-instance v2, Lc/d/b/a/e/a/id2;

    invoke-direct {v2, v3, v6, v7}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v2, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    goto :goto_1c

    :goto_1e
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    :goto_1f
    return v10

    :catchall_4
    move-exception v0

    move-object v2, v0

    new-instance v6, Lc/d/b/a/e/a/id2;

    invoke-direct {v6, v3, v4, v5}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v6, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    invoke-virtual {v3, v13, v1, v15, v6}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    throw v2

    :pswitch_a
    const-wide/16 v16, 0x3e8

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    if-nez v1, :cond_37

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->p:Lc/d/b/a/e/a/ei2;

    invoke-interface {v1}, Lc/d/b/a/e/a/ei2;->a()V

    move-wide/from16 v20, v5

    goto/16 :goto_31

    :cond_37
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-nez v1, :cond_38

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget v1, v1, Lc/d/b/a/e/a/id2;->a:I

    goto :goto_20

    :cond_38
    iget v2, v1, Lc/d/b/a/e/a/hd2;->g:I

    iget-boolean v7, v1, Lc/d/b/a/e/a/hd2;->i:Z

    if-nez v7, :cond_40

    invoke-virtual {v1}, Lc/d/b/a/e/a/hd2;->a()Z

    move-result v1

    if-eqz v1, :cond_40

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {v1, v2, v7, v15}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v1

    iget-wide v13, v1, Lc/d/b/a/e/a/vd2;->c:J

    cmp-long v1, v13, v11

    if-eqz v1, :cond_40

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-eqz v1, :cond_39

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget v7, v7, Lc/d/b/a/e/a/hd2;->c:I

    iget v1, v1, Lc/d/b/a/e/a/hd2;->c:I

    sub-int/2addr v7, v1

    const/16 v1, 0x64

    if-eq v7, v1, :cond_40

    :cond_39
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    iget-object v13, v8, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    iget v14, v8, Lc/d/b/a/e/a/ld2;->w:I

    invoke-virtual {v1, v2, v7, v13, v14}, Lc/d/b/a/e/a/xd2;->h(ILc/d/b/a/e/a/vd2;Lc/d/b/a/e/a/wd2;I)I

    move-result v1

    :goto_20
    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    invoke-virtual {v2}, Lc/d/b/a/e/a/xd2;->c()I

    move-result v2

    if-lt v1, v2, :cond_3a

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->p:Lc/d/b/a/e/a/ei2;

    invoke-interface {v1}, Lc/d/b/a/e/a/ei2;->a()V

    goto/16 :goto_26

    :cond_3a
    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-nez v2, :cond_3b

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v3, v2, Lc/d/b/a/e/a/id2;->c:J

    goto :goto_21

    :cond_3b
    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {v2, v1, v7, v15}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    invoke-virtual {v2, v15, v7}, Lc/d/b/a/e/a/xd2;->g(ILc/d/b/a/e/a/wd2;)Lc/d/b/a/e/a/wd2;

    if-eqz v1, :cond_3c

    :goto_21
    move-wide v11, v5

    goto :goto_22

    :cond_3c
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-wide v13, v1, Lc/d/b/a/e/a/hd2;->f:J

    iget-wide v11, v1, Lc/d/b/a/e/a/hd2;->h:J

    sub-long/2addr v13, v11

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget v1, v1, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {v2, v1, v7, v15}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v1

    iget-wide v1, v1, Lc/d/b/a/e/a/vd2;->c:J

    add-long/2addr v13, v1

    iget-wide v1, v8, Lc/d/b/a/e/a/ld2;->C:J

    sub-long/2addr v13, v1

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    const/4 v7, 0x0

    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    invoke-static {v3, v4, v13, v14}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v13

    move-object/from16 v1, p0

    move v3, v7

    move-wide v6, v5

    move-wide v4, v11

    move-wide v11, v6

    move-wide v6, v13

    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/ld2;->j(Lc/d/b/a/e/a/xd2;IJJ)Landroid/util/Pair;

    move-result-object v1

    if-eqz v1, :cond_41

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    move v1, v2

    :goto_22
    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-nez v2, :cond_3d

    const-wide/32 v5, 0x3938700

    add-long/2addr v5, v3

    :goto_23
    move-wide/from16 v23, v5

    goto :goto_24

    :cond_3d
    iget-wide v5, v2, Lc/d/b/a/e/a/hd2;->f:J

    iget-wide v13, v2, Lc/d/b/a/e/a/hd2;->h:J

    sub-long/2addr v5, v13

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget v2, v2, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v13, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {v7, v2, v13, v15}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v2

    iget-wide v13, v2, Lc/d/b/a/e/a/vd2;->c:J

    add-long/2addr v5, v13

    goto :goto_23

    :goto_24
    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-nez v2, :cond_3e

    move/from16 v29, v15

    goto :goto_25

    :cond_3e
    iget v2, v2, Lc/d/b/a/e/a/hd2;->c:I

    add-int/2addr v2, v10

    move/from16 v29, v2

    :goto_25
    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/ld2;->g(I)Z

    move-result v31

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v5, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {v2, v1, v5, v10}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    new-instance v2, Lc/d/b/a/e/a/hd2;

    iget-object v5, v8, Lc/d/b/a/e/a/ld2;->b:[Lc/d/b/a/e/a/sd2;

    iget-object v6, v8, Lc/d/b/a/e/a/ld2;->c:[Lc/d/b/a/e/a/ad2;

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->d:Lc/d/b/a/e/a/aj2;

    iget-object v13, v8, Lc/d/b/a/e/a/ld2;->K:Lc/d/b/a/e/a/np;

    iget-object v14, v8, Lc/d/b/a/e/a/ld2;->p:Lc/d/b/a/e/a/ei2;

    iget-object v9, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    iget-object v9, v9, Lc/d/b/a/e/a/vd2;->b:Ljava/lang/Object;

    move-object/from16 v20, v2

    move-object/from16 v21, v5

    move-object/from16 v22, v6

    move-object/from16 v25, v7

    move-object/from16 v26, v13

    move-object/from16 v27, v14

    move-object/from16 v28, v9

    move/from16 v30, v1

    move-wide/from16 v32, v3

    invoke-direct/range {v20 .. v33}, Lc/d/b/a/e/a/hd2;-><init>([Lc/d/b/a/e/a/sd2;[Lc/d/b/a/e/a/ad2;JLc/d/b/a/e/a/aj2;Lc/d/b/a/e/a/np;Lc/d/b/a/e/a/ei2;Ljava/lang/Object;IIZJ)V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-eqz v1, :cond_3f

    iput-object v2, v1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    :cond_3f
    iput-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-object v1, v2, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {v1, v8, v3, v4}, Lc/d/b/a/e/a/ci2;->c(Lc/d/b/a/e/a/bi2;J)V

    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/ld2;->q(Z)V

    goto :goto_27

    :cond_40
    :goto_26
    move-wide v11, v5

    :cond_41
    :goto_27
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-eqz v1, :cond_43

    invoke-virtual {v1}, Lc/d/b/a/e/a/hd2;->a()Z

    move-result v1

    if-eqz v1, :cond_42

    goto :goto_28

    :cond_42
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-eqz v1, :cond_44

    iget-boolean v1, v8, Lc/d/b/a/e/a/ld2;->u:Z

    if-nez v1, :cond_44

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->k()V

    goto :goto_29

    :cond_43
    :goto_28
    invoke-virtual {v8, v15}, Lc/d/b/a/e/a/ld2;->q(Z)V

    :cond_44
    :goto_29
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-eqz v1, :cond_4f

    :goto_2a
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    if-eq v1, v2, :cond_45

    iget-wide v3, v8, Lc/d/b/a/e/a/ld2;->C:J

    iget-object v5, v1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    iget-wide v5, v5, Lc/d/b/a/e/a/hd2;->f:J

    cmp-long v3, v3, v5

    if-ltz v3, :cond_45

    invoke-virtual {v1}, Lc/d/b/a/e/a/hd2;->e()V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v1, v1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/ld2;->l(Lc/d/b/a/e/a/hd2;)V

    new-instance v1, Lc/d/b/a/e/a/id2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget v3, v2, Lc/d/b/a/e/a/hd2;->g:I

    iget-wide v4, v2, Lc/d/b/a/e/a/hd2;->h:J

    invoke-direct {v1, v3, v4, v5}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->t()V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    const/4 v2, 0x5

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    goto :goto_2a

    :cond_45
    iget-boolean v1, v2, Lc/d/b/a/e/a/hd2;->i:Z

    if-eqz v1, :cond_47

    move v1, v15

    :goto_2b
    const/4 v2, 0x2

    if-ge v1, v2, :cond_4f

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->b:[Lc/d/b/a/e/a/sd2;

    aget-object v2, v2, v1

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iget-object v3, v3, Lc/d/b/a/e/a/hd2;->d:[Lc/d/b/a/e/a/xh2;

    aget-object v3, v3, v1

    if-eqz v3, :cond_46

    invoke-interface {v2}, Lc/d/b/a/e/a/sd2;->i()Lc/d/b/a/e/a/xh2;

    move-result-object v4

    if-ne v4, v3, :cond_46

    invoke-interface {v2}, Lc/d/b/a/e/a/sd2;->h()Z

    move-result v3

    if-eqz v3, :cond_46

    invoke-interface {v2}, Lc/d/b/a/e/a/sd2;->j()V

    :cond_46
    add-int/lit8 v1, v1, 0x1

    goto :goto_2b

    :cond_47
    move v1, v15

    :goto_2c
    const/4 v2, 0x2

    if-ge v1, v2, :cond_49

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->b:[Lc/d/b/a/e/a/sd2;

    aget-object v2, v2, v1

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iget-object v3, v3, Lc/d/b/a/e/a/hd2;->d:[Lc/d/b/a/e/a/xh2;

    aget-object v3, v3, v1

    invoke-interface {v2}, Lc/d/b/a/e/a/sd2;->i()Lc/d/b/a/e/a/xh2;

    move-result-object v4

    if-ne v4, v3, :cond_4f

    if-eqz v3, :cond_48

    invoke-interface {v2}, Lc/d/b/a/e/a/sd2;->h()Z

    move-result v2

    if-eqz v2, :cond_4f

    :cond_48
    add-int/lit8 v1, v1, 0x1

    goto :goto_2c

    :cond_49
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iget-object v2, v1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    if-eqz v2, :cond_4f

    iget-boolean v3, v2, Lc/d/b/a/e/a/hd2;->j:Z

    if-eqz v3, :cond_4f

    iget-object v1, v1, Lc/d/b/a/e/a/hd2;->m:Lc/d/b/a/e/a/ej2;

    iput-object v2, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iget-object v3, v2, Lc/d/b/a/e/a/hd2;->m:Lc/d/b/a/e/a/ej2;

    iget-object v2, v2, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {v2}, Lc/d/b/a/e/a/ci2;->i()J

    move-result-wide v4

    move v2, v15

    const/4 v6, 0x2

    :goto_2d
    if-ge v2, v6, :cond_4f

    iget-object v6, v8, Lc/d/b/a/e/a/ld2;->b:[Lc/d/b/a/e/a/sd2;

    aget-object v6, v6, v2

    iget-object v7, v1, Lc/d/b/a/e/a/ej2;->b:Lc/d/b/a/e/a/cj2;

    invoke-virtual {v7, v2}, Lc/d/b/a/e/a/cj2;->a(I)Lc/d/b/a/e/a/ui2;

    move-result-object v7

    if-nez v7, :cond_4b

    :cond_4a
    :goto_2e
    move-wide/from16 v20, v11

    goto :goto_30

    :cond_4b
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v7, v4, v13

    if-eqz v7, :cond_4c

    invoke-interface {v6}, Lc/d/b/a/e/a/sd2;->j()V

    goto :goto_2e

    :cond_4c
    invoke-interface {v6}, Lc/d/b/a/e/a/sd2;->k()Z

    move-result v7

    if-nez v7, :cond_4a

    iget-object v7, v3, Lc/d/b/a/e/a/ej2;->b:Lc/d/b/a/e/a/cj2;

    invoke-virtual {v7, v2}, Lc/d/b/a/e/a/cj2;->a(I)Lc/d/b/a/e/a/ui2;

    move-result-object v7

    iget-object v9, v1, Lc/d/b/a/e/a/ej2;->d:[Lc/d/b/a/e/a/td2;

    aget-object v9, v9, v2

    iget-object v13, v3, Lc/d/b/a/e/a/ej2;->d:[Lc/d/b/a/e/a/td2;

    aget-object v13, v13, v2

    if-eqz v7, :cond_4e

    invoke-virtual {v13, v9}, Lc/d/b/a/e/a/td2;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4e

    invoke-virtual {v7}, Lc/d/b/a/e/a/ui2;->a()I

    move-result v9

    new-array v13, v9, [Lc/d/b/a/e/a/nd2;

    move v14, v15

    :goto_2f
    if-ge v14, v9, :cond_4d

    invoke-virtual {v7, v14}, Lc/d/b/a/e/a/ui2;->b(I)Lc/d/b/a/e/a/nd2;

    move-result-object v20

    aput-object v20, v13, v14

    add-int/lit8 v14, v14, 0x1

    goto :goto_2f

    :cond_4d
    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iget-object v9, v7, Lc/d/b/a/e/a/hd2;->d:[Lc/d/b/a/e/a/xh2;

    aget-object v9, v9, v2

    move-wide/from16 v20, v11

    iget-wide v10, v7, Lc/d/b/a/e/a/hd2;->f:J

    iget-wide v14, v7, Lc/d/b/a/e/a/hd2;->h:J

    sub-long/2addr v10, v14

    invoke-interface {v6, v13, v9, v10, v11}, Lc/d/b/a/e/a/sd2;->l([Lc/d/b/a/e/a/nd2;Lc/d/b/a/e/a/xh2;J)V

    goto :goto_30

    :cond_4e
    move-wide/from16 v20, v11

    invoke-interface {v6}, Lc/d/b/a/e/a/sd2;->j()V

    :goto_30
    add-int/lit8 v2, v2, 0x1

    move-wide/from16 v11, v20

    const/4 v6, 0x2

    const/4 v10, 0x1

    const/4 v15, 0x0

    goto :goto_2d

    :cond_4f
    move-wide/from16 v20, v11

    :goto_31
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    const-wide/16 v2, 0xa

    if-nez v1, :cond_50

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->A()V

    move-wide/from16 v4, v20

    invoke-virtual {v8, v4, v5, v2, v3}, Lc/d/b/a/e/a/ld2;->u(JJ)V

    goto/16 :goto_41

    :cond_50
    move-wide/from16 v4, v20

    const-string v1, "doSomeWork"

    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->U(Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->t()V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v1, v1, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    iget-object v6, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v6, v6, Lc/d/b/a/e/a/id2;->c:J

    invoke-interface {v1, v6, v7}, Lc/d/b/a/e/a/ci2;->k(J)V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v6, v1

    const/4 v7, 0x0

    const/4 v9, 0x1

    const/4 v14, 0x1

    :goto_32
    if-ge v7, v6, :cond_56

    aget-object v10, v1, v7

    iget-wide v2, v8, Lc/d/b/a/e/a/ld2;->C:J

    iget-wide v12, v8, Lc/d/b/a/e/a/ld2;->z:J

    invoke-interface {v10, v2, v3, v12, v13}, Lc/d/b/a/e/a/sd2;->f(JJ)V

    if-eqz v9, :cond_51

    invoke-interface {v10}, Lc/d/b/a/e/a/sd2;->x()Z

    move-result v2

    if-eqz v2, :cond_51

    const/4 v9, 0x1

    goto :goto_33

    :cond_51
    const/4 v9, 0x0

    :goto_33
    invoke-interface {v10}, Lc/d/b/a/e/a/sd2;->O()Z

    move-result v2

    if-nez v2, :cond_53

    invoke-interface {v10}, Lc/d/b/a/e/a/sd2;->x()Z

    move-result v2

    if-eqz v2, :cond_52

    goto :goto_34

    :cond_52
    const/4 v2, 0x0

    goto :goto_35

    :cond_53
    :goto_34
    const/4 v2, 0x1

    :goto_35
    if-nez v2, :cond_54

    invoke-interface {v10}, Lc/d/b/a/e/a/sd2;->m()V

    :cond_54
    if-eqz v14, :cond_55

    if-eqz v2, :cond_55

    const/4 v14, 0x1

    goto :goto_36

    :cond_55
    const/4 v14, 0x0

    :goto_36
    add-int/lit8 v7, v7, 0x1

    const-wide/16 v2, 0xa

    goto :goto_32

    :cond_56
    if-nez v14, :cond_57

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->A()V

    :cond_57
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    if-eqz v1, :cond_58

    invoke-interface {v1}, Lc/d/b/a/e/a/zj2;->q()Lc/d/b/a/e/a/rd2;

    move-result-object v1

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->m:Lc/d/b/a/e/a/rd2;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/rd2;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_58

    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->m:Lc/d/b/a/e/a/rd2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/fk2;->b(Lc/d/b/a/e/a/zj2;)V

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    const/4 v3, 0x7

    invoke-virtual {v2, v3, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    :cond_58
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget v2, v2, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    const/4 v6, 0x0

    invoke-virtual {v1, v2, v3, v6}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v1

    iget-wide v1, v1, Lc/d/b/a/e/a/vd2;->c:J

    if-eqz v9, :cond_5a

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, v1, v6

    if-eqz v3, :cond_59

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v6, v3, Lc/d/b/a/e/a/id2;->c:J

    cmp-long v3, v1, v6

    if-gtz v3, :cond_5a

    :cond_59
    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-boolean v3, v3, Lc/d/b/a/e/a/hd2;->i:Z

    if-eqz v3, :cond_5a

    const/4 v3, 0x4

    invoke-virtual {v8, v3}, Lc/d/b/a/e/a/ld2;->p(I)V

    const/4 v6, 0x3

    goto/16 :goto_3b

    :cond_5a
    iget v3, v8, Lc/d/b/a/e/a/ld2;->v:I

    const/4 v6, 0x2

    if-ne v3, v6, :cond_61

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v3, v3

    if-lez v3, :cond_60

    if-eqz v14, :cond_5f

    iget-boolean v1, v8, Lc/d/b/a/e/a/ld2;->t:Z

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-boolean v3, v2, Lc/d/b/a/e/a/hd2;->j:Z

    if-nez v3, :cond_5b

    iget-wide v2, v2, Lc/d/b/a/e/a/hd2;->h:J

    goto :goto_37

    :cond_5b
    iget-object v2, v2, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {v2}, Lc/d/b/a/e/a/ci2;->h()J

    move-result-wide v2

    :goto_37
    const-wide/high16 v6, -0x8000000000000000L

    cmp-long v6, v2, v6

    if-nez v6, :cond_5d

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-boolean v3, v2, Lc/d/b/a/e/a/hd2;->i:Z

    if-eqz v3, :cond_5c

    goto :goto_39

    :cond_5c
    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget v2, v2, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v6, v8, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    const/4 v7, 0x0

    invoke-virtual {v3, v2, v6, v7}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v2

    iget-wide v2, v2, Lc/d/b/a/e/a/vd2;->c:J

    :cond_5d
    iget-boolean v6, v8, Lc/d/b/a/e/a/ld2;->H:Z

    if-eqz v6, :cond_5e

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->K:Lc/d/b/a/e/a/np;

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v6, v3, Lc/d/b/a/e/a/id2;->d:J

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-wide v9, v8, Lc/d/b/a/e/a/ld2;->C:J

    iget-wide v13, v3, Lc/d/b/a/e/a/hd2;->f:J

    move-wide/from16 v18, v13

    iget-wide v12, v3, Lc/d/b/a/e/a/hd2;->h:J

    sub-long v13, v18, v12

    sub-long/2addr v9, v13

    sub-long/2addr v6, v9

    invoke-virtual {v2, v6, v7, v1}, Lc/d/b/a/e/a/np;->c(JZ)Z

    move-result v1

    goto :goto_38

    :cond_5e
    iget-object v6, v8, Lc/d/b/a/e/a/ld2;->K:Lc/d/b/a/e/a/np;

    iget-object v7, v8, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-wide v9, v8, Lc/d/b/a/e/a/ld2;->C:J

    iget-wide v12, v7, Lc/d/b/a/e/a/hd2;->f:J

    iget-wide v14, v7, Lc/d/b/a/e/a/hd2;->h:J

    sub-long/2addr v12, v14

    sub-long/2addr v9, v12

    sub-long/2addr v2, v9

    invoke-virtual {v6, v2, v3, v1}, Lc/d/b/a/e/a/np;->c(JZ)Z

    move-result v1

    :goto_38
    if-eqz v1, :cond_5f

    goto :goto_39

    :cond_5f
    const/4 v6, 0x3

    goto :goto_3c

    :cond_60
    invoke-virtual {v8, v1, v2}, Lc/d/b/a/e/a/ld2;->z(J)Z

    move-result v1

    if-eqz v1, :cond_5f

    :goto_39
    const/4 v6, 0x3

    invoke-virtual {v8, v6}, Lc/d/b/a/e/a/ld2;->p(I)V

    iget-boolean v1, v8, Lc/d/b/a/e/a/ld2;->s:Z

    if-eqz v1, :cond_63

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->r()V

    goto :goto_3c

    :cond_61
    const/4 v6, 0x3

    if-ne v3, v6, :cond_63

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v3, v3

    if-lez v3, :cond_62

    goto :goto_3a

    :cond_62
    invoke-virtual {v8, v1, v2}, Lc/d/b/a/e/a/ld2;->z(J)Z

    move-result v14

    :goto_3a
    if-nez v14, :cond_63

    iget-boolean v1, v8, Lc/d/b/a/e/a/ld2;->s:Z

    iput-boolean v1, v8, Lc/d/b/a/e/a/ld2;->t:Z

    const/4 v1, 0x2

    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/ld2;->p(I)V

    :goto_3b
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->s()V

    :cond_63
    :goto_3c
    iget v1, v8, Lc/d/b/a/e/a/ld2;->v:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_64

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v2, v1

    const/4 v15, 0x0

    :goto_3d
    if-ge v15, v2, :cond_64

    aget-object v3, v1, v15

    invoke-interface {v3}, Lc/d/b/a/e/a/sd2;->m()V

    add-int/lit8 v15, v15, 0x1

    goto :goto_3d

    :cond_64
    iget-boolean v1, v8, Lc/d/b/a/e/a/ld2;->s:Z

    if-eqz v1, :cond_65

    iget v1, v8, Lc/d/b/a/e/a/ld2;->v:I

    if-eq v1, v6, :cond_66

    :cond_65
    iget v1, v8, Lc/d/b/a/e/a/ld2;->v:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_68

    :cond_66
    iget v1, v8, Lc/d/b/a/e/a/ld2;->I:I

    if-lez v1, :cond_67

    iget v1, v8, Lc/d/b/a/e/a/ld2;->I:I

    int-to-long v2, v1

    goto :goto_3e

    :cond_67
    const-wide/16 v2, 0xa

    :goto_3e
    invoke-virtual {v8, v4, v5, v2, v3}, Lc/d/b/a/e/a/ld2;->u(JJ)V

    goto :goto_40

    :cond_68
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v1, v1

    if-eqz v1, :cond_6a

    iget v1, v8, Lc/d/b/a/e/a/ld2;->J:I

    if-lez v1, :cond_69

    iget v1, v8, Lc/d/b/a/e/a/ld2;->J:I

    int-to-long v11, v1

    goto :goto_3f

    :cond_69
    move-wide/from16 v11, v16

    :goto_3f
    invoke-virtual {v8, v4, v5, v11, v12}, Lc/d/b/a/e/a/ld2;->u(JJ)V

    goto :goto_40

    :cond_6a
    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/4 v2, 0x2

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    :goto_40
    invoke-static {}, Lc/d/b/a/e/a/wh1;->w0()V

    :goto_41
    const/4 v1, 0x1

    return v1

    :catch_0
    move-exception v0

    goto/16 :goto_46

    :catch_1
    move-exception v0

    move-object v1, v0

    goto :goto_45

    :pswitch_b
    move v6, v7

    iget v1, v1, Landroid/os/Message;->arg1:I

    if-eqz v1, :cond_6b

    const/4 v1, 0x0

    const/4 v11, 0x1

    goto :goto_42

    :cond_6b
    const/4 v1, 0x0

    const/4 v11, 0x0

    :goto_42
    iput-boolean v1, v8, Lc/d/b/a/e/a/ld2;->t:Z

    iput-boolean v11, v8, Lc/d/b/a/e/a/ld2;->s:Z

    if-nez v11, :cond_6c

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->s()V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->t()V

    goto :goto_44

    :cond_6c
    iget v1, v8, Lc/d/b/a/e/a/ld2;->v:I

    if-ne v1, v6, :cond_6d

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->r()V

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/4 v2, 0x2

    goto :goto_43

    :cond_6d
    const/4 v2, 0x2

    if-ne v1, v2, :cond_6e

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    :goto_43
    invoke-virtual {v1, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    :cond_6e
    :goto_44
    const/4 v1, 0x1

    return v1

    :pswitch_c
    iget-object v2, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v2, Lc/d/b/a/e/a/ei2;

    iget v1, v1, Landroid/os/Message;->arg1:I

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    const/4 v3, 0x1

    invoke-virtual {v8, v3}, Lc/d/b/a/e/a/ld2;->y(Z)V

    iget-object v3, v8, Lc/d/b/a/e/a/ld2;->K:Lc/d/b/a/e/a/np;

    invoke-virtual {v3}, Lc/d/b/a/e/a/np;->a()V

    if-eqz v1, :cond_6f

    new-instance v1, Lc/d/b/a/e/a/id2;

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v5, 0x0

    invoke-direct {v1, v5, v3, v4}, Lc/d/b/a/e/a/id2;-><init>(IJ)V

    iput-object v1, v8, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    :cond_6f
    iput-object v2, v8, Lc/d/b/a/e/a/ld2;->p:Lc/d/b/a/e/a/ei2;

    iget-object v1, v8, Lc/d/b/a/e/a/ld2;->i:Lc/d/b/a/e/a/gd2;

    const/4 v3, 0x1

    invoke-interface {v2, v1, v3, v8}, Lc/d/b/a/e/a/ei2;->d(Lc/d/b/a/e/a/gd2;ZLc/d/b/a/e/a/di2;)V

    const/4 v1, 0x2

    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/ld2;->p(I)V

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    invoke-virtual {v2, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z
    :try_end_f
    .catch Lc/d/b/a/e/a/cd2; {:try_start_f .. :try_end_f} :catch_1
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_f .. :try_end_f} :catch_2

    return v3

    :goto_45
    move-object v2, v1

    const/4 v1, 0x1

    const/16 v3, 0x8

    goto :goto_47

    :catch_2
    move-exception v0

    move-object v1, v0

    const-string v2, "ExoPlayerImplInternal"

    const-string v3, "Internal runtime error."

    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    invoke-static {v1}, Lc/d/b/a/e/a/cd2;->b(Ljava/lang/RuntimeException;)Lc/d/b/a/e/a/cd2;

    move-result-object v1

    const/16 v3, 0x8

    invoke-virtual {v2, v3, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->x()V

    const/4 v1, 0x1

    return v1

    :goto_46
    move-object v1, v0

    const-string v2, "ExoPlayerImplInternal"

    const-string v3, "Source error."

    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v2, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    invoke-static {v1}, Lc/d/b/a/e/a/cd2;->a(Ljava/io/IOException;)Lc/d/b/a/e/a/cd2;

    move-result-object v1

    const/16 v3, 0x8

    invoke-virtual {v2, v3, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->x()V

    const/4 v1, 0x1

    return v1

    :catch_3
    move-exception v0

    move v1, v10

    const/16 v3, 0x8

    move-object v2, v0

    :goto_47
    const-string v4, "ExoPlayerImplInternal"

    const-string v5, "Renderer error."

    invoke-static {v4, v5, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v4, v8, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    invoke-virtual {v4, v3, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Message;->sendToTarget()V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ld2;->x()V

    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final i()Landroid/util/Pair;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    const/4 v2, 0x0

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    const-wide/16 v5, 0x0

    move-object v0, p0

    .line 1
    invoke-virtual/range {v0 .. v6}, Lc/d/b/a/e/a/ld2;->j(Lc/d/b/a/e/a/xd2;IJJ)Landroid/util/Pair;

    move-result-object v0

    return-object v0
.end method

.method public final j(Lc/d/b/a/e/a/xd2;IJJ)Landroid/util/Pair;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/xd2;",
            "IJJ)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    invoke-virtual {p1}, Lc/d/b/a/e/a/xd2;->a()I

    move-result p2

    const/4 v0, 0x0

    invoke-static {v0, p2}, Lc/d/b/a/e/a/wh1;->I0(II)I

    iget-object v3, p0, Lc/d/b/a/e/a/ld2;->j:Lc/d/b/a/e/a/wd2;

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object v1, p1

    move-wide v5, p5

    invoke-virtual/range {v1 .. v6}, Lc/d/b/a/e/a/xd2;->b(ILc/d/b/a/e/a/wd2;ZJ)Lc/d/b/a/e/a/wd2;

    const-wide p5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p2, p3, p5

    if-nez p2, :cond_0

    const-wide/16 p3, 0x0

    :cond_0
    iget-object p2, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    invoke-virtual {p1, v0, p2, v0}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object p1

    iget-wide p1, p1, Lc/d/b/a/e/a/vd2;->c:J

    cmp-long p5, p1, p5

    if-eqz p5, :cond_1

    cmp-long p1, p3, p1

    :cond_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    return-object p1
.end method

.method public final k()V
    .locals 11

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-boolean v1, v0, Lc/d/b/a/e/a/hd2;->j:Z

    if-nez v1, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {v0}, Lc/d/b/a/e/a/ci2;->zza()J

    move-result-wide v0

    :goto_0
    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    invoke-virtual {p0, v3}, Lc/d/b/a/e/a/ld2;->q(Z)V

    return-void

    :cond_1
    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-wide v4, p0, Lc/d/b/a/e/a/ld2;->C:J

    iget-wide v6, v2, Lc/d/b/a/e/a/hd2;->f:J

    iget-wide v8, v2, Lc/d/b/a/e/a/hd2;->h:J

    sub-long/2addr v6, v8

    sub-long/2addr v4, v6

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->K:Lc/d/b/a/e/a/np;

    sub-long/2addr v0, v4

    .line 1
    monitor-enter v2

    :try_start_0
    iget-wide v6, v2, Lc/d/b/a/e/a/np;->c:J

    cmp-long v6, v0, v6

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-lez v6, :cond_2

    move v0, v3

    goto :goto_1

    :cond_2
    iget-wide v9, v2, Lc/d/b/a/e/a/np;->b:J

    cmp-long v0, v0, v9

    if-gez v0, :cond_3

    move v0, v7

    goto :goto_1

    :cond_3
    move v0, v8

    :goto_1
    iget-object v1, v2, Lc/d/b/a/e/a/np;->a:Lc/d/b/a/e/a/mj2;

    .line 2
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget v6, v1, Lc/d/b/a/e/a/mj2;->c:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/high16 v9, 0x10000

    mul-int/2addr v6, v9

    :try_start_2
    monitor-exit v1

    .line 3
    iget v1, v2, Lc/d/b/a/e/a/np;->f:I

    if-eq v0, v7, :cond_4

    if-ne v0, v8, :cond_5

    iget-boolean v0, v2, Lc/d/b/a/e/a/np;->g:Z

    if-eqz v0, :cond_5

    if-ge v6, v1, :cond_5

    :cond_4
    move v3, v8

    :cond_5
    iput-boolean v3, v2, Lc/d/b/a/e/a/np;->g:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v2

    .line 4
    invoke-virtual {p0, v3}, Lc/d/b/a/e/a/ld2;->q(Z)V

    if-eqz v3, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iget-object v0, v0, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {v0, v4, v5}, Lc/d/b/a/e/a/ci2;->a(J)Z

    :cond_6
    return-void

    :catchall_0
    move-exception v0

    .line 5
    :try_start_3
    monitor-exit v1

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit v2

    throw v0
.end method

.method public final l(Lc/d/b/a/e/a/hd2;)V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x2

    new-array v1, v0, [Z

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_0
    if-ge v3, v0, :cond_7

    iget-object v5, p0, Lc/d/b/a/e/a/ld2;->b:[Lc/d/b/a/e/a/sd2;

    aget-object v5, v5, v3

    invoke-interface {v5}, Lc/d/b/a/e/a/sd2;->c()I

    move-result v6

    if-eqz v6, :cond_1

    const/4 v6, 0x1

    goto :goto_1

    :cond_1
    move v6, v2

    :goto_1
    aput-boolean v6, v1, v3

    iget-object v6, p1, Lc/d/b/a/e/a/hd2;->m:Lc/d/b/a/e/a/ej2;

    iget-object v6, v6, Lc/d/b/a/e/a/ej2;->b:Lc/d/b/a/e/a/cj2;

    .line 1
    iget-object v6, v6, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    aget-object v6, v6, v3

    if-eqz v6, :cond_2

    add-int/lit8 v4, v4, 0x1

    .line 2
    :cond_2
    aget-boolean v7, v1, v3

    if-eqz v7, :cond_6

    if-eqz v6, :cond_3

    invoke-interface {v5}, Lc/d/b/a/e/a/sd2;->k()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v5}, Lc/d/b/a/e/a/sd2;->i()Lc/d/b/a/e/a/xh2;

    move-result-object v6

    iget-object v7, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v7, v7, Lc/d/b/a/e/a/hd2;->d:[Lc/d/b/a/e/a/xh2;

    aget-object v7, v7, v3

    if-ne v6, v7, :cond_6

    :cond_3
    iget-object v6, p0, Lc/d/b/a/e/a/ld2;->n:Lc/d/b/a/e/a/sd2;

    if-ne v5, v6, :cond_4

    iget-object v6, p0, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    iget-object v7, p0, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    invoke-virtual {v6, v7}, Lc/d/b/a/e/a/fk2;->b(Lc/d/b/a/e/a/zj2;)V

    const/4 v6, 0x0

    iput-object v6, p0, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    iput-object v6, p0, Lc/d/b/a/e/a/ld2;->n:Lc/d/b/a/e/a/sd2;

    .line 3
    :cond_4
    invoke-interface {v5}, Lc/d/b/a/e/a/sd2;->c()I

    move-result v6

    if-ne v6, v0, :cond_5

    invoke-interface {v5}, Lc/d/b/a/e/a/sd2;->u()V

    .line 4
    :cond_5
    invoke-interface {v5}, Lc/d/b/a/e/a/sd2;->n()V

    :cond_6
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_7
    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    const/4 v2, 0x3

    iget-object p1, p1, Lc/d/b/a/e/a/hd2;->m:Lc/d/b/a/e/a/ej2;

    invoke-virtual {v0, v2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    invoke-virtual {p0, v1, v4}, Lc/d/b/a/e/a/ld2;->m([ZI)V

    return-void
.end method

.method public final m([ZI)V
    .locals 18

    move-object/from16 v0, p0

    move/from16 v1, p2

    new-array v1, v1, [Lc/d/b/a/e/a/sd2;

    iput-object v1, v0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    const/4 v4, 0x2

    if-ge v2, v4, :cond_8

    iget-object v4, v0, Lc/d/b/a/e/a/ld2;->b:[Lc/d/b/a/e/a/sd2;

    aget-object v4, v4, v2

    iget-object v5, v0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v5, v5, Lc/d/b/a/e/a/hd2;->m:Lc/d/b/a/e/a/ej2;

    iget-object v5, v5, Lc/d/b/a/e/a/ej2;->b:Lc/d/b/a/e/a/cj2;

    .line 1
    iget-object v5, v5, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    aget-object v5, v5, v2

    if-eqz v5, :cond_7

    add-int/lit8 v14, v3, 0x1

    .line 2
    iget-object v6, v0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    aput-object v4, v6, v3

    invoke-interface {v4}, Lc/d/b/a/e/a/sd2;->c()I

    move-result v3

    if-nez v3, :cond_5

    iget-object v3, v0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v3, v3, Lc/d/b/a/e/a/hd2;->m:Lc/d/b/a/e/a/ej2;

    iget-object v3, v3, Lc/d/b/a/e/a/ej2;->d:[Lc/d/b/a/e/a/td2;

    aget-object v6, v3, v2

    iget-boolean v3, v0, Lc/d/b/a/e/a/ld2;->s:Z

    const/4 v7, 0x1

    if-eqz v3, :cond_0

    iget v3, v0, Lc/d/b/a/e/a/ld2;->v:I

    const/4 v8, 0x3

    if-ne v3, v8, :cond_0

    move v3, v7

    goto :goto_1

    :cond_0
    const/4 v3, 0x0

    :goto_1
    aget-boolean v8, p1, v2

    if-nez v8, :cond_1

    if-eqz v3, :cond_1

    move v11, v7

    goto :goto_2

    :cond_1
    const/4 v11, 0x0

    .line 3
    :goto_2
    iget-object v7, v5, Lc/d/b/a/e/a/ui2;->c:[I

    array-length v7, v7

    .line 4
    new-array v8, v7, [Lc/d/b/a/e/a/nd2;

    const/4 v9, 0x0

    :goto_3
    if-ge v9, v7, :cond_2

    .line 5
    iget-object v10, v5, Lc/d/b/a/e/a/ui2;->d:[Lc/d/b/a/e/a/nd2;

    aget-object v10, v10, v9

    .line 6
    aput-object v10, v8, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_2
    iget-object v5, v0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v7, v5, Lc/d/b/a/e/a/hd2;->d:[Lc/d/b/a/e/a/xh2;

    aget-object v9, v7, v2

    iget-wide v12, v0, Lc/d/b/a/e/a/ld2;->C:J

    move v15, v2

    iget-wide v1, v5, Lc/d/b/a/e/a/hd2;->f:J

    move/from16 v16, v14

    move/from16 v17, v15

    iget-wide v14, v5, Lc/d/b/a/e/a/hd2;->h:J

    sub-long/2addr v1, v14

    move-object v5, v4

    move-object v7, v8

    move-object v8, v9

    move-wide v9, v12

    move-wide v12, v1

    invoke-interface/range {v5 .. v13}, Lc/d/b/a/e/a/sd2;->d(Lc/d/b/a/e/a/td2;[Lc/d/b/a/e/a/nd2;Lc/d/b/a/e/a/xh2;JZJ)V

    invoke-interface {v4}, Lc/d/b/a/e/a/sd2;->e()Lc/d/b/a/e/a/zj2;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-object v2, v0, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    if-nez v2, :cond_3

    iput-object v1, v0, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    iput-object v4, v0, Lc/d/b/a/e/a/ld2;->n:Lc/d/b/a/e/a/sd2;

    iget-object v2, v0, Lc/d/b/a/e/a/ld2;->m:Lc/d/b/a/e/a/rd2;

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/zj2;->p(Lc/d/b/a/e/a/rd2;)Lc/d/b/a/e/a/rd2;

    goto :goto_4

    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Multiple renderer media clocks enabled."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 7
    new-instance v2, Lc/d/b/a/e/a/cd2;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 8
    throw v2

    :cond_4
    :goto_4
    if-eqz v3, :cond_6

    invoke-interface {v4}, Lc/d/b/a/e/a/sd2;->g()V

    goto :goto_5

    :cond_5
    move/from16 v17, v2

    move/from16 v16, v14

    :cond_6
    :goto_5
    move/from16 v3, v16

    goto :goto_6

    :cond_7
    move/from16 v17, v2

    :goto_6
    add-int/lit8 v2, v17, 0x1

    goto/16 :goto_0

    :cond_8
    return-void
.end method

.method public final p(I)V
    .locals 3

    iget v0, p0, Lc/d/b/a/e/a/ld2;->v:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lc/d/b/a/e/a/ld2;->v:I

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_0
    return-void
.end method

.method public final q(Z)V
    .locals 3

    iget-boolean v0, p0, Lc/d/b/a/e/a/ld2;->u:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, Lc/d/b/a/e/a/ld2;->u:Z

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->h:Landroid/os/Handler;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_0
    return-void
.end method

.method public final r()V
    .locals 4

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/ld2;->t:Z

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    .line 1
    iget-boolean v2, v1, Lc/d/b/a/e/a/fk2;->a:Z

    if-nez v2, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    iput-wide v2, v1, Lc/d/b/a/e/a/fk2;->c:J

    const/4 v2, 0x1

    iput-boolean v2, v1, Lc/d/b/a/e/a/fk2;->a:Z

    .line 2
    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v2, v1

    :goto_0
    if-ge v0, v2, :cond_1

    aget-object v3, v1, v0

    invoke-interface {v3}, Lc/d/b/a/e/a/sd2;->g()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final s()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/fk2;->a:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/fk2;->B()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lc/d/b/a/e/a/fk2;->a(J)V

    iput-boolean v2, v0, Lc/d/b/a/e/a/fk2;->a:Z

    .line 2
    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v1, v0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-static {v3}, Lc/d/b/a/e/a/ld2;->n(Lc/d/b/a/e/a/sd2;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final t()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {v0}, Lc/d/b/a/e/a/ci2;->i()J

    move-result-wide v0

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    if-eqz v2, :cond_1

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/ld2;->w(J)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->n:Lc/d/b/a/e/a/sd2;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lc/d/b/a/e/a/sd2;->x()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    invoke-interface {v0}, Lc/d/b/a/e/a/zj2;->B()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/ld2;->C:J

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    invoke-virtual {v2, v0, v1}, Lc/d/b/a/e/a/fk2;->a(J)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/fk2;->B()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/ld2;->C:J

    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-wide v1, p0, Lc/d/b/a/e/a/ld2;->C:J

    iget-wide v3, v0, Lc/d/b/a/e/a/hd2;->f:J

    iget-wide v5, v0, Lc/d/b/a/e/a/hd2;->h:J

    sub-long/2addr v3, v5

    sub-long v0, v1, v3

    :goto_1
    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iput-wide v0, v2, Lc/d/b/a/e/a/id2;->c:J

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    mul-long/2addr v0, v2

    iput-wide v0, p0, Lc/d/b/a/e/a/ld2;->z:J

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v0, v0

    const-wide/high16 v1, -0x8000000000000000L

    if-nez v0, :cond_3

    move-wide v3, v1

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object v0, v0, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {v0}, Lc/d/b/a/e/a/ci2;->h()J

    move-result-wide v3

    :goto_2
    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    cmp-long v1, v3, v1

    if-nez v1, :cond_4

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget v2, v2, Lc/d/b/a/e/a/hd2;->g:I

    iget-object v3, p0, Lc/d/b/a/e/a/ld2;->k:Lc/d/b/a/e/a/vd2;

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v3, v4}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    move-result-object v1

    iget-wide v3, v1, Lc/d/b/a/e/a/vd2;->c:J

    :cond_4
    iput-wide v3, v0, Lc/d/b/a/e/a/id2;->d:J

    return-void
.end method

.method public final u(JJ)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    add-long/2addr p1, p3

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide p3

    sub-long/2addr p1, p3

    const-wide/16 p3, 0x0

    cmp-long p3, p1, p3

    if-gtz p3, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-void

    :cond_0
    iget-object p3, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    invoke-virtual {p3, v1, p1, p2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    return-void
.end method

.method public final v(IJ)J
    .locals 7

    invoke-virtual {p0}, Lc/d/b/a/e/a/ld2;->s()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/ld2;->t:Z

    const/4 v1, 0x2

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/ld2;->p(I)V

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    const/4 v3, 0x0

    if-nez v2, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/hd2;->e()V

    :cond_0
    move-object v4, v3

    goto :goto_2

    :cond_1
    move-object v4, v3

    :goto_0
    if-eqz v2, :cond_3

    iget v5, v2, Lc/d/b/a/e/a/hd2;->g:I

    if-ne v5, p1, :cond_2

    iget-boolean v5, v2, Lc/d/b/a/e/a/hd2;->j:Z

    if-eqz v5, :cond_2

    move-object v4, v2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Lc/d/b/a/e/a/hd2;->e()V

    :goto_1
    iget-object v2, v2, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    goto :goto_0

    :cond_3
    :goto_2
    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-ne p1, v4, :cond_4

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    if-eq p1, v2, :cond_6

    :cond_4
    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v2, p1

    move v5, v0

    :goto_3
    if-ge v5, v2, :cond_5

    aget-object v6, p1, v5

    invoke-interface {v6}, Lc/d/b/a/e/a/sd2;->n()V

    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_5
    new-array p1, v0, [Lc/d/b/a/e/a/sd2;

    iput-object p1, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    iput-object v3, p0, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    iput-object v3, p0, Lc/d/b/a/e/a/ld2;->n:Lc/d/b/a/e/a/sd2;

    iput-object v3, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    :cond_6
    if-eqz v4, :cond_8

    iput-object v3, v4, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    iput-object v4, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iput-object v4, p0, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    invoke-virtual {p0, v4}, Lc/d/b/a/e/a/ld2;->l(Lc/d/b/a/e/a/hd2;)V

    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-boolean v0, p1, Lc/d/b/a/e/a/hd2;->k:Z

    if-eqz v0, :cond_7

    iget-object p1, p1, Lc/d/b/a/e/a/hd2;->a:Lc/d/b/a/e/a/ci2;

    invoke-interface {p1, p2, p3}, Lc/d/b/a/e/a/ci2;->f(J)J

    move-result-wide p2

    :cond_7
    invoke-virtual {p0, p2, p3}, Lc/d/b/a/e/a/ld2;->w(J)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/ld2;->k()V

    goto :goto_4

    :cond_8
    iput-object v3, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iput-object v3, p0, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iput-object v3, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    invoke-virtual {p0, p2, p3}, Lc/d/b/a/e/a/ld2;->w(J)V

    :goto_4
    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-wide p2
.end method

.method public final w(J)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-nez v0, :cond_0

    const-wide/32 v0, 0x3938700

    add-long/2addr p1, v0

    goto :goto_0

    :cond_0
    iget-wide v1, v0, Lc/d/b/a/e/a/hd2;->f:J

    iget-wide v3, v0, Lc/d/b/a/e/a/hd2;->h:J

    sub-long/2addr v1, v3

    add-long/2addr p1, v1

    :goto_0
    iput-wide p1, p0, Lc/d/b/a/e/a/ld2;->C:J

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/fk2;->a(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length p2, p1

    const/4 v0, 0x0

    :goto_1
    if-ge v0, p2, :cond_1

    aget-object v1, p1, v0

    iget-wide v2, p0, Lc/d/b/a/e/a/ld2;->C:J

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/sd2;->b(J)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final x()V
    .locals 2

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ld2;->y(Z)V

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->K:Lc/d/b/a/e/a/np;

    .line 1
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/np;->d(Z)V

    .line 2
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ld2;->p(I)V

    return-void
.end method

.method public final y(Z)V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/ld2;->t:Z

    iget-object v1, p0, Lc/d/b/a/e/a/ld2;->e:Lc/d/b/a/e/a/fk2;

    .line 1
    iget-boolean v2, v1, Lc/d/b/a/e/a/fk2;->a:Z

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/e/a/fk2;->B()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/fk2;->a(J)V

    iput-boolean v0, v1, Lc/d/b/a/e/a/fk2;->a:Z

    :cond_0
    const/4 v1, 0x0

    .line 2
    iput-object v1, p0, Lc/d/b/a/e/a/ld2;->o:Lc/d/b/a/e/a/zj2;

    iput-object v1, p0, Lc/d/b/a/e/a/ld2;->n:Lc/d/b/a/e/a/sd2;

    const-wide/32 v2, 0x3938700

    iput-wide v2, p0, Lc/d/b/a/e/a/ld2;->C:J

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    array-length v3, v2

    move v4, v0

    :goto_0
    if-ge v4, v3, :cond_1

    aget-object v5, v2, v4

    :try_start_0
    invoke-static {v5}, Lc/d/b/a/e/a/ld2;->n(Lc/d/b/a/e/a/sd2;)V

    invoke-interface {v5}, Lc/d/b/a/e/a/sd2;->n()V
    :try_end_0
    .catch Lc/d/b/a/e/a/cd2; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v5

    goto :goto_1

    :catch_1
    move-exception v5

    :goto_1
    const-string v6, "ExoPlayerImplInternal"

    const-string v7, "Stop failed."

    invoke-static {v6, v7, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    new-array v2, v0, [Lc/d/b/a/e/a/sd2;

    iput-object v2, p0, Lc/d/b/a/e/a/ld2;->q:[Lc/d/b/a/e/a/sd2;

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    if-nez v2, :cond_2

    iget-object v2, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    :cond_2
    invoke-static {v2}, Lc/d/b/a/e/a/ld2;->o(Lc/d/b/a/e/a/hd2;)V

    iput-object v1, p0, Lc/d/b/a/e/a/ld2;->D:Lc/d/b/a/e/a/hd2;

    iput-object v1, p0, Lc/d/b/a/e/a/ld2;->E:Lc/d/b/a/e/a/hd2;

    iput-object v1, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ld2;->q(Z)V

    if-eqz p1, :cond_4

    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->p:Lc/d/b/a/e/a/ei2;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lc/d/b/a/e/a/ei2;->e()V

    iput-object v1, p0, Lc/d/b/a/e/a/ld2;->p:Lc/d/b/a/e/a/ei2;

    :cond_3
    iput-object v1, p0, Lc/d/b/a/e/a/ld2;->G:Lc/d/b/a/e/a/xd2;

    :cond_4
    return-void
.end method

.method public final z(J)Z
    .locals 5

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, p1, v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/ld2;->l:Lc/d/b/a/e/a/id2;

    iget-wide v3, v0, Lc/d/b/a/e/a/id2;->c:J

    cmp-long p1, v3, p1

    if-ltz p1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/ld2;->F:Lc/d/b/a/e/a/hd2;

    iget-object p1, p1, Lc/d/b/a/e/a/hd2;->l:Lc/d/b/a/e/a/hd2;

    if-eqz p1, :cond_2

    iget-boolean p1, p1, Lc/d/b/a/e/a/hd2;->j:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    return v1

    :cond_1
    :goto_0
    move v1, v2

    :cond_2
    return v1
.end method
