.class public final Lc/d/b/a/e/a/yp;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/vj2;
.implements Lc/d/b/a/e/a/zh2;
.implements Lc/d/b/a/e/a/bl2;
.implements Lc/d/b/a/e/a/ie2;
.implements Lc/d/b/a/e/a/dd2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/vj2;",
        "Lc/d/b/a/e/a/zh2;",
        "Lc/d/b/a/e/a/bl2;",
        "Lc/d/b/a/e/a/ie2;",
        "Lc/d/b/a/e/a/dd2;"
    }
.end annotation


# static fields
.field public static u:I

.field public static v:I


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/np;

.field public final d:Lc/d/b/a/e/a/sd2;

.field public final e:Lc/d/b/a/e/a/sd2;

.field public final f:Lc/d/b/a/e/a/aj2;

.field public final g:Lc/d/b/a/e/a/ro;

.field public h:Lc/d/b/a/e/a/gd2;

.field public i:Ljava/nio/ByteBuffer;

.field public j:Z

.field public final k:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lc/d/b/a/e/a/so;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lc/d/b/a/e/a/xp;

.field public m:I

.field public n:I

.field public o:J

.field public final p:Ljava/lang/String;

.field public final q:I

.field public final r:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/d/b/a/e/a/rj2;",
            ">;"
        }
    .end annotation
.end field

.field public volatile s:Lc/d/b/a/e/a/mp;

.field public final t:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/ref/WeakReference<",
            "Lc/d/b/a/e/a/kp;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/ro;Lc/d/b/a/e/a/so;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/yp;->t:Ljava/util/Set;

    iput-object p1, p0, Lc/d/b/a/e/a/yp;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/yp;->g:Lc/d/b/a/e/a/ro;

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Lc/d/b/a/e/a/yp;->k:Ljava/lang/ref/WeakReference;

    new-instance p2, Lc/d/b/a/e/a/np;

    invoke-direct {p2}, Lc/d/b/a/e/a/np;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/yp;->c:Lc/d/b/a/e/a/np;

    new-instance v0, Lc/d/b/a/e/a/pk2;

    sget-object v2, Lc/d/b/a/e/a/yg2;->a:Lc/d/b/a/e/a/yg2;

    sget-object v5, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    invoke-direct {v0, p1, v2, v5, p0}, Lc/d/b/a/e/a/pk2;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/yg2;Landroid/os/Handler;Lc/d/b/a/e/a/bl2;)V

    iput-object v0, p0, Lc/d/b/a/e/a/yp;->d:Lc/d/b/a/e/a/sd2;

    new-instance p1, Lc/d/b/a/e/a/ue2;

    const/4 v3, 0x0

    const/4 v4, 0x1

    move-object v1, p1

    move-object v6, p0

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/ue2;-><init>(Lc/d/b/a/e/a/yg2;Lc/d/b/a/e/a/gf2;ZLandroid/os/Handler;Lc/d/b/a/e/a/ie2;)V

    iput-object p1, p0, Lc/d/b/a/e/a/yp;->e:Lc/d/b/a/e/a/sd2;

    new-instance v1, Lc/d/b/a/e/a/wi2;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/wi2;-><init>(Lc/d/b/a/e/a/bj2;)V

    iput-object v1, p0, Lc/d/b/a/e/a/yp;->f:Lc/d/b/a/e/a/aj2;

    invoke-static {}, Lb/v/c;->a1()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1c

    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v4, "ExoPlayerAdapter initialize "

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lb/v/c;->w0(Ljava/lang/String;)V

    :cond_0
    sget v3, Lc/d/b/a/e/a/yp;->u:I

    const/4 v4, 0x1

    add-int/2addr v3, v4

    sput v3, Lc/d/b/a/e/a/yp;->u:I

    const/4 v3, 0x2

    new-array v3, v3, [Lc/d/b/a/e/a/sd2;

    const/4 v5, 0x0

    aput-object p1, v3, v5

    aput-object v0, v3, v4

    .line 1
    new-instance p1, Lc/d/b/a/e/a/gd2;

    invoke-direct {p1, v3, v1, p2, v2}, Lc/d/b/a/e/a/gd2;-><init>([Lc/d/b/a/e/a/sd2;Lc/d/b/a/e/a/aj2;Lc/d/b/a/e/a/np;[B)V

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1, p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 4
    iput v5, p0, Lc/d/b/a/e/a/yp;->m:I

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lc/d/b/a/e/a/yp;->o:J

    iput v5, p0, Lc/d/b/a/e/a/yp;->n:I

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yp;->r:Ljava/util/ArrayList;

    iput-object v2, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    if-eqz p3, :cond_1

    invoke-interface {p3}, Lc/d/b/a/e/a/so;->p()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p3}, Lc/d/b/a/e/a/so;->p()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_1
    const-string p1, ""

    :goto_0
    iput-object p1, p0, Lc/d/b/a/e/a/yp;->p:Ljava/lang/String;

    if-eqz p3, :cond_2

    invoke-interface {p3}, Lc/d/b/a/e/a/so;->n()I

    move-result v5

    :cond_2
    iput v5, p0, Lc/d/b/a/e/a/yp;->q:I

    sget-object p1, Lc/d/b/a/e/a/w2;->l:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    .line 7
    iget-object p1, p1, Lc/d/b/a/e/a/gd2;->e:Lc/d/b/a/e/a/ld2;

    .line 8
    iput-boolean v4, p1, Lc/d/b/a/e/a/ld2;->H:Z

    :cond_3
    if-eqz p3, :cond_4

    .line 9
    invoke-interface {p3}, Lc/d/b/a/e/a/so;->d0()I

    move-result p1

    if-lez p1, :cond_4

    iget-object p1, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    invoke-interface {p3}, Lc/d/b/a/e/a/so;->d0()I

    move-result p2

    .line 10
    iget-object p1, p1, Lc/d/b/a/e/a/gd2;->e:Lc/d/b/a/e/a/ld2;

    .line 11
    iput p2, p1, Lc/d/b/a/e/a/ld2;->I:I

    :cond_4
    if-eqz p3, :cond_5

    .line 12
    invoke-interface {p3}, Lc/d/b/a/e/a/so;->O()I

    move-result p1

    if-lez p1, :cond_5

    iget-object p1, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    invoke-interface {p3}, Lc/d/b/a/e/a/so;->O()I

    move-result p2

    .line 13
    iget-object p1, p1, Lc/d/b/a/e/a/gd2;->e:Lc/d/b/a/e/a/ld2;

    .line 14
    iput p2, p1, Lc/d/b/a/e/a/ld2;->J:I

    :cond_5
    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/rd2;)V
    .locals 0

    return-void
.end method

.method public final b(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public final c(Lc/d/b/a/e/a/ri2;Lc/d/b/a/e/a/cj2;)V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 0

    return-void
.end method

.method public final bridge synthetic e(Ljava/lang/Object;Lc/d/b/a/e/a/lj2;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/yp;->i(Lc/d/b/a/e/a/jj2;Lc/d/b/a/e/a/lj2;)V

    return-void
.end method

.method public final f(Lc/d/b/a/e/a/cd2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->l:Lc/d/b/a/e/a/xp;

    if-eqz v0, :cond_0

    const-string v1, "onPlayerError"

    invoke-interface {v0, v1, p1}, Lc/d/b/a/e/a/xp;->b(Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_0
    return-void
.end method

.method public final finalize()V
    .locals 3

    sget v0, Lc/d/b/a/e/a/yp;->u:I

    add-int/lit8 v0, v0, -0x1

    sput v0, Lc/d/b/a/e/a/yp;->u:I

    invoke-static {}, Lb/v/c;->a1()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1a

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "ExoPlayerAdapter finalize "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final g(ZI)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/yp;->l:Lc/d/b/a/e/a/xp;

    if-eqz p1, :cond_0

    invoke-interface {p1, p2}, Lc/d/b/a/e/a/xp;->f(I)V

    :cond_0
    return-void
.end method

.method public final bridge synthetic h(Ljava/lang/Object;I)V
    .locals 0

    iget p1, p0, Lc/d/b/a/e/a/yp;->m:I

    add-int/2addr p1, p2

    iput p1, p0, Lc/d/b/a/e/a/yp;->m:I

    return-void
.end method

.method public final i(Lc/d/b/a/e/a/jj2;Lc/d/b/a/e/a/lj2;)V
    .locals 2

    instance-of p2, p1, Lc/d/b/a/e/a/rj2;

    if-eqz p2, :cond_0

    iget-object p2, p0, Lc/d/b/a/e/a/yp;->r:Ljava/util/ArrayList;

    check-cast p1, Lc/d/b/a/e/a/rj2;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    instance-of p2, p1, Lc/d/b/a/e/a/mp;

    if-eqz p2, :cond_1

    check-cast p1, Lc/d/b/a/e/a/mp;

    iput-object p1, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    iget-object p1, p0, Lc/d/b/a/e/a/yp;->k:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/so;

    sget-object p2, Lc/d/b/a/e/a/w2;->d1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_1

    if-eqz p1, :cond_1

    iget-object p2, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    .line 3
    iget-boolean p2, p2, Lc/d/b/a/e/a/mp;->l:Z

    if-eqz p2, :cond_1

    .line 4
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    .line 5
    iget-boolean v0, v0, Lc/d/b/a/e/a/mp;->n:Z

    .line 6
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v0

    const-string v1, "gcacheHit"

    invoke-virtual {p2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    .line 7
    iget-boolean v0, v0, Lc/d/b/a/e/a/mp;->o:Z

    .line 8
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v0

    const-string v1, "gcacheDownloaded"

    invoke-virtual {p2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v1, Lc/d/b/a/e/a/op;

    invoke-direct {v1, p1, p2}, Lc/d/b/a/e/a/op;-><init>(Lc/d/b/a/e/a/so;Ljava/util/Map;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method

.method public final j(I)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/yp;->m:I

    add-int/2addr v0, p1

    iput v0, p0, Lc/d/b/a/e/a/yp;->m:I

    return-void
.end method

.method public final k(Z)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x2

    if-ge v0, v1, :cond_2

    iget-object v1, p0, Lc/d/b/a/e/a/yp;->f:Lc/d/b/a/e/a/aj2;

    xor-int/lit8 v2, p1, 0x1

    .line 1
    iget-object v3, v1, Lc/d/b/a/e/a/aj2;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v3, v0}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v3

    if-ne v3, v2, :cond_0

    goto :goto_1

    :cond_0
    iget-object v3, v1, Lc/d/b/a/e/a/aj2;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v3, v0, v2}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/aj2;->a:Lc/d/b/a/e/a/dj2;

    if-eqz v1, :cond_1

    check-cast v1, Lc/d/b/a/e/a/ld2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/16 v2, 0xa

    invoke-virtual {v1, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final l(Landroid/net/Uri;Ljava/lang/String;)Lc/d/b/a/e/a/ei2;
    .locals 9

    new-instance v8, Lc/d/b/a/e/a/ai2;

    iget-boolean v0, p0, Lc/d/b/a/e/a/yp;->j:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->i:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->limit()I

    move-result v0

    if-lez v0, :cond_0

    iget-object p2, p0, Lc/d/b/a/e/a/yp;->i:Ljava/nio/ByteBuffer;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->limit()I

    move-result p2

    new-array p2, p2, [B

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->i:Ljava/nio/ByteBuffer;

    invoke-virtual {v0, p2}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    new-instance v0, Lc/d/b/a/e/a/pp;

    invoke-direct {v0, p2}, Lc/d/b/a/e/a/pp;-><init>([B)V

    :goto_0
    move-object v2, v0

    goto :goto_3

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/w2;->f1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    sget-object v0, Lc/d/b/a/e/a/w2;->d1:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/yp;->g:Lc/d/b/a/e/a/ro;

    iget-boolean v0, v0, Lc/d/b/a/e/a/ro;->i:Z

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :cond_3
    :goto_1
    iget-object v0, p0, Lc/d/b/a/e/a/yp;->g:Lc/d/b/a/e/a/ro;

    iget v1, v0, Lc/d/b/a/e/a/ro;->h:I

    if-lez v1, :cond_4

    new-instance v1, Lc/d/b/a/e/a/qp;

    invoke-direct {v1, p0, p2, v2}, Lc/d/b/a/e/a/qp;-><init>(Lc/d/b/a/e/a/yp;Ljava/lang/String;Z)V

    goto :goto_2

    :cond_4
    new-instance v1, Lc/d/b/a/e/a/rp;

    invoke-direct {v1, p0, p2, v2}, Lc/d/b/a/e/a/rp;-><init>(Lc/d/b/a/e/a/yp;Ljava/lang/String;Z)V

    :goto_2
    iget-boolean p2, v0, Lc/d/b/a/e/a/ro;->i:Z

    if-eqz p2, :cond_5

    new-instance p2, Lc/d/b/a/e/a/sp;

    invoke-direct {p2, p0, v1}, Lc/d/b/a/e/a/sp;-><init>(Lc/d/b/a/e/a/yp;Lc/d/b/a/e/a/ij2;)V

    move-object v1, p2

    :cond_5
    iget-object p2, p0, Lc/d/b/a/e/a/yp;->i:Ljava/nio/ByteBuffer;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->limit()I

    move-result p2

    if-lez p2, :cond_6

    iget-object p2, p0, Lc/d/b/a/e/a/yp;->i:Ljava/nio/ByteBuffer;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->limit()I

    move-result p2

    new-array p2, p2, [B

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->i:Ljava/nio/ByteBuffer;

    invoke-virtual {v0, p2}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    new-instance v0, Lc/d/b/a/e/a/tp;

    invoke-direct {v0, v1, p2}, Lc/d/b/a/e/a/tp;-><init>(Lc/d/b/a/e/a/ij2;[B)V

    goto :goto_0

    :cond_6
    move-object v2, v1

    :goto_3
    sget-object p2, Lc/d/b/a/e/a/w2;->k:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_7

    sget-object p2, Lc/d/b/a/e/a/up;->a:Lc/d/b/a/e/a/kf2;

    goto :goto_4

    :cond_7
    sget-object p2, Lc/d/b/a/e/a/vp;->a:Lc/d/b/a/e/a/kf2;

    :goto_4
    move-object v3, p2

    iget-object p2, p0, Lc/d/b/a/e/a/yp;->g:Lc/d/b/a/e/a/ro;

    iget v4, p2, Lc/d/b/a/e/a/ro;->j:I

    sget-object v5, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    iget v7, p2, Lc/d/b/a/e/a/ro;->f:I

    move-object v0, v8

    move-object v1, p1

    move-object v6, p0

    invoke-direct/range {v0 .. v7}, Lc/d/b/a/e/a/ai2;-><init>(Landroid/net/Uri;Lc/d/b/a/e/a/ij2;Lc/d/b/a/e/a/kf2;ILandroid/os/Handler;Lc/d/b/a/e/a/zh2;I)V

    return-object v8
.end method

.method public final l0(Z)V
    .locals 0

    return-void
.end method

.method public final m()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    .line 1
    iget-boolean v0, v0, Lc/d/b/a/e/a/mp;->m:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final n([Landroid/net/Uri;Ljava/lang/String;Ljava/nio/ByteBuffer;Z)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iput-object p3, p0, Lc/d/b/a/e/a/yp;->i:Ljava/nio/ByteBuffer;

    iput-boolean p4, p0, Lc/d/b/a/e/a/yp;->j:Z

    array-length p3, p1

    const/4 p4, 0x0

    const/4 v0, 0x1

    if-ne p3, v0, :cond_1

    aget-object p1, p1, p4

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/yp;->l(Landroid/net/Uri;Ljava/lang/String;)Lc/d/b/a/e/a/ei2;

    move-result-object p1

    goto :goto_1

    :cond_1
    new-array p3, p3, [Lc/d/b/a/e/a/ei2;

    move v1, p4

    :goto_0
    array-length v2, p1

    if-ge v1, v2, :cond_2

    aget-object v2, p1, v1

    invoke-virtual {p0, v2, p2}, Lc/d/b/a/e/a/yp;->l(Landroid/net/Uri;Ljava/lang/String;)Lc/d/b/a/e/a/ei2;

    move-result-object v2

    aput-object v2, p3, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/ii2;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/ii2;-><init>([Lc/d/b/a/e/a/ei2;)V

    :goto_1
    iget-object p2, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    .line 1
    iget-object p3, p2, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    invoke-virtual {p3}, Lc/d/b/a/e/a/xd2;->f()Z

    move-result p3

    if-eqz p3, :cond_3

    iget-object p3, p2, Lc/d/b/a/e/a/gd2;->p:Ljava/lang/Object;

    if-eqz p3, :cond_4

    :cond_3
    sget-object p3, Lc/d/b/a/e/a/xd2;->a:Lc/d/b/a/e/a/xd2;

    iput-object p3, p2, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    const/4 p3, 0x0

    iput-object p3, p2, Lc/d/b/a/e/a/gd2;->p:Ljava/lang/Object;

    iget-object p3, p2, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p3}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_2
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dd2;

    iget-object v2, p2, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    iget-object v3, p2, Lc/d/b/a/e/a/gd2;->p:Ljava/lang/Object;

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/dd2;->b(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    iget-boolean p3, p2, Lc/d/b/a/e/a/gd2;->i:Z

    if-eqz p3, :cond_5

    iput-boolean p4, p2, Lc/d/b/a/e/a/gd2;->i:Z

    sget-object p3, Lc/d/b/a/e/a/ri2;->d:Lc/d/b/a/e/a/ri2;

    iput-object p3, p2, Lc/d/b/a/e/a/gd2;->q:Lc/d/b/a/e/a/ri2;

    iget-object p3, p2, Lc/d/b/a/e/a/gd2;->c:Lc/d/b/a/e/a/cj2;

    iput-object p3, p2, Lc/d/b/a/e/a/gd2;->r:Lc/d/b/a/e/a/cj2;

    iget-object p3, p2, Lc/d/b/a/e/a/gd2;->b:Lc/d/b/a/e/a/aj2;

    .line 2
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object p3, p2, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p3}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dd2;

    iget-object v2, p2, Lc/d/b/a/e/a/gd2;->q:Lc/d/b/a/e/a/ri2;

    iget-object v3, p2, Lc/d/b/a/e/a/gd2;->r:Lc/d/b/a/e/a/cj2;

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/dd2;->c(Lc/d/b/a/e/a/ri2;Lc/d/b/a/e/a/cj2;)V

    goto :goto_3

    :cond_5
    iget p3, p2, Lc/d/b/a/e/a/gd2;->m:I

    add-int/2addr p3, v0

    iput p3, p2, Lc/d/b/a/e/a/gd2;->m:I

    iget-object p2, p2, Lc/d/b/a/e/a/gd2;->e:Lc/d/b/a/e/a/ld2;

    .line 4
    iget-object p2, p2, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    invoke-virtual {p2, p4, v0, p4, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 5
    sget p1, Lc/d/b/a/e/a/yp;->v:I

    add-int/2addr p1, v0

    sput p1, Lc/d/b/a/e/a/yp;->v:I

    return-void
.end method

.method public final o()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    if-eqz v0, :cond_2

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/gd2;->e:Lc/d/b/a/e/a/ld2;

    .line 4
    monitor-enter v1

    :try_start_0
    iget-boolean v2, v1, Lc/d/b/a/e/a/ld2;->r:Z

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    iget-object v2, v1, Lc/d/b/a/e/a/ld2;->f:Landroid/os/Handler;

    const/4 v3, 0x6

    invoke-virtual {v2, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    :goto_0
    iget-boolean v2, v1, Lc/d/b/a/e/a/ld2;->r:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_1

    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    :try_start_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    goto :goto_0

    :cond_1
    iget-object v2, v1, Lc/d/b/a/e/a/ld2;->g:Landroid/os/HandlerThread;

    invoke-virtual {v2}, Landroid/os/HandlerThread;->quit()Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    monitor-exit v1

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/gd2;->d:Landroid/os/Handler;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 6
    iput-object v1, p0, Lc/d/b/a/e/a/yp;->h:Lc/d/b/a/e/a/gd2;

    sget v0, Lc/d/b/a/e/a/yp;->v:I

    add-int/lit8 v0, v0, -0x1

    sput v0, Lc/d/b/a/e/a/yp;->v:I

    return-void

    :catchall_0
    move-exception v0

    .line 7
    monitor-exit v1

    throw v0

    :cond_2
    return-void
.end method

.method public final p()J
    .locals 4

    invoke-virtual {p0}, Lc/d/b/a/e/a/yp;->m()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-nez v0, :cond_0

    return-wide v1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    .line 1
    iget-boolean v0, v0, Lc/d/b/a/e/a/mp;->n:Z

    if-nez v0, :cond_1

    return-wide v1

    .line 2
    :cond_1
    iget v0, p0, Lc/d/b/a/e/a/yp;->m:I

    int-to-long v0, v0

    iget-object v2, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    .line 3
    iget-wide v2, v2, Lc/d/b/a/e/a/mp;->p:J

    .line 4
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    return-wide v0
.end method

.method public final q()J
    .locals 15

    invoke-virtual {p0}, Lc/d/b/a/e/a/yp;->m()Z

    move-result v0

    if-nez v0, :cond_8

    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/yp;->r:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    iget-wide v0, p0, Lc/d/b/a/e/a/yp;->o:J

    iget-object v2, p0, Lc/d/b/a/e/a/yp;->r:Ljava/util/ArrayList;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/rj2;

    invoke-interface {v2}, Lc/d/b/a/e/a/rj2;->c()Ljava/util/Map;

    move-result-object v2

    const-wide/16 v4, 0x0

    if-eqz v2, :cond_6

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :catch_0
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    if-eqz v6, :cond_0

    :try_start_0
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_0

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    const-string v8, "content-length"

    const/16 v9, 0xe

    const/4 v10, 0x1

    if-ne v7, v8, :cond_1

    goto :goto_4

    .line 1
    :cond_1
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v11

    if-ne v9, v11, :cond_4

    move v11, v3

    :goto_1
    if-ge v11, v9, :cond_5

    invoke-virtual {v8, v11}, Ljava/lang/String;->charAt(I)C

    move-result v12

    invoke-interface {v7, v11}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v13

    if-ne v12, v13, :cond_2

    goto :goto_2

    :cond_2
    or-int/lit8 v12, v12, 0x20

    add-int/lit8 v12, v12, -0x61

    int-to-char v12, v12

    const/16 v14, 0x1a

    if-ge v12, v14, :cond_4

    or-int/lit8 v13, v13, 0x20

    add-int/lit8 v13, v13, -0x61

    int-to-char v13, v13

    if-eq v12, v13, :cond_3

    goto :goto_3

    :cond_3
    :goto_2
    add-int/lit8 v11, v11, 0x1

    goto :goto_1

    :cond_4
    :goto_3
    move v10, v3

    :cond_5
    :goto_4
    if-eqz v10, :cond_0

    .line 2
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_0

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_0

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v4
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_6
    add-long/2addr v0, v4

    iput-wide v0, p0, Lc/d/b/a/e/a/yp;->o:J

    goto/16 :goto_0

    :cond_7
    iget-wide v0, p0, Lc/d/b/a/e/a/yp;->o:J

    return-wide v0

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/yp;->s:Lc/d/b/a/e/a/mp;

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    const-wide/16 v2, -0x1

    if-nez v1, :cond_9

    goto :goto_6

    :cond_9
    iget-object v1, v0, Lc/d/b/a/e/a/mp;->r:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v4

    cmp-long v1, v4, v2

    if-eqz v1, :cond_a

    goto :goto_5

    :cond_a
    monitor-enter v0

    :try_start_1
    iget-object v1, v0, Lc/d/b/a/e/a/mp;->q:Lc/d/b/a/e/a/ct1;

    if-nez v1, :cond_b

    sget-object v1, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    new-instance v4, Lc/d/b/a/e/a/lp;

    invoke-direct {v4, v0}, Lc/d/b/a/e/a/lp;-><init>(Lc/d/b/a/e/a/mp;)V

    invoke-interface {v1, v4}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/mp;->q:Lc/d/b/a/e/a/ct1;

    :cond_b
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v1, v0, Lc/d/b/a/e/a/mp;->q:Lc/d/b/a/e/a/ct1;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v1

    if-nez v1, :cond_c

    goto :goto_6

    :cond_c
    :try_start_2
    iget-object v1, v0, Lc/d/b/a/e/a/mp;->r:Ljava/util/concurrent/atomic/AtomicLong;

    iget-object v4, v0, Lc/d/b/a/e/a/mp;->q:Lc/d/b/a/e/a/ct1;

    invoke-interface {v4}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-virtual {v1, v2, v3, v4, v5}, Ljava/util/concurrent/atomic/AtomicLong;->compareAndSet(JJ)Z
    :try_end_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1

    :goto_5
    iget-object v0, v0, Lc/d/b/a/e/a/mp;->r:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v2

    :catch_1
    :goto_6
    return-wide v2

    :catchall_0
    move-exception v1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v1
.end method
