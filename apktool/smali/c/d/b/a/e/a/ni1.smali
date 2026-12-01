.class public final Lc/d/b/a/e/a/ni1;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AdT:",
        "Lc/d/b/a/e/a/x00;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/nh1;

.field public b:Lc/d/b/a/e/a/mi1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public c:Lc/d/b/a/e/a/jt1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/jt1<",
            "Lc/d/b/a/e/a/zh1<",
            "TAdT;>;>;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public d:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/zh1<",
            "TAdT;>;>;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/rh1;

.field public final f:Lc/d/b/a/e/a/uc1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/uc1<",
            "TAdT;>;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lc/d/b/a/e/a/mi1;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Lc/d/b/a/e/a/us1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/us1<",
            "Lc/d/b/a/e/a/zh1<",
            "TAdT;>;>;"
        }
    .end annotation
.end field

.field public i:I
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rh1;Lc/d/b/a/e/a/nh1;Lc/d/b/a/e/a/uc1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/rh1;",
            "Lc/d/b/a/e/a/nh1;",
            "Lc/d/b/a/e/a/uc1<",
            "TAdT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/ni1;->i:I

    new-instance v0, Lc/d/b/a/e/a/ji1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/ji1;-><init>(Lc/d/b/a/e/a/ni1;)V

    iput-object v0, p0, Lc/d/b/a/e/a/ni1;->h:Lc/d/b/a/e/a/us1;

    iput-object p1, p0, Lc/d/b/a/e/a/ni1;->e:Lc/d/b/a/e/a/rh1;

    iput-object p2, p0, Lc/d/b/a/e/a/ni1;->a:Lc/d/b/a/e/a/nh1;

    iput-object p3, p0, Lc/d/b/a/e/a/ni1;->f:Lc/d/b/a/e/a/uc1;

    new-instance p1, Ljava/util/LinkedList;

    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ni1;->g:Ljava/util/LinkedList;

    new-instance p1, Lc/d/b/a/e/a/ii1;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/ii1;-><init>(Lc/d/b/a/e/a/ni1;)V

    .line 1
    iput-object p1, p2, Lc/d/b/a/e/a/nh1;->a:Lc/d/b/a/e/a/ii1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/mi1;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/ni1;->d:Lc/d/b/a/e/a/ct1;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v1

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v2

    :goto_1
    if-nez v0, :cond_3

    if-eqz p1, :cond_2

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/ni1;->g:Ljava/util/LinkedList;

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :cond_2
    return-void

    :cond_3
    if-nez p1, :cond_5

    iget-object v0, p0, Lc/d/b/a/e/a/ni1;->g:Ljava/util/LinkedList;

    invoke-virtual {v0}, Ljava/util/LinkedList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    return-void

    :cond_5
    :goto_2
    if-nez p1, :cond_6

    iget-object p1, p0, Lc/d/b/a/e/a/ni1;->g:Ljava/util/LinkedList;

    invoke-virtual {p1}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/mi1;

    :cond_6
    invoke-interface {p1}, Lc/d/b/a/e/a/mi1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v0

    if-eqz v0, :cond_9

    iget-object v0, p0, Lc/d/b/a/e/a/ni1;->e:Lc/d/b/a/e/a/rh1;

    invoke-interface {p1}, Lc/d/b/a/e/a/mi1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v3

    check-cast v0, Lc/d/b/a/e/a/sh1;

    .line 3
    monitor-enter v0

    :try_start_0
    iget-object v4, v0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v4, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/qh1;

    if-eqz v3, :cond_8

    invoke-virtual {v3}, Lc/d/b/a/e/a/qh1;->b()I

    move-result v3

    iget-object v4, v0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    iget v4, v4, Lc/d/b/a/e/a/xh1;->g:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ge v3, v4, :cond_7

    goto :goto_3

    :cond_7
    monitor-exit v0

    goto :goto_4

    :cond_8
    :goto_3
    monitor-exit v0

    move v1, v2

    :goto_4
    if-eqz v1, :cond_9

    .line 4
    invoke-interface {p1}, Lc/d/b/a/e/a/mi1;->b()Lc/d/b/a/e/a/mi1;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/ni1;->b:Lc/d/b/a/e/a/mi1;

    .line 5
    new-instance v0, Lc/d/b/a/e/a/jt1;

    invoke-direct {v0}, Lc/d/b/a/e/a/jt1;-><init>()V

    .line 6
    iput-object v0, p0, Lc/d/b/a/e/a/ni1;->c:Lc/d/b/a/e/a/jt1;

    iget-object v0, p0, Lc/d/b/a/e/a/ni1;->f:Lc/d/b/a/e/a/uc1;

    iget-object v1, p0, Lc/d/b/a/e/a/ni1;->b:Lc/d/b/a/e/a/mi1;

    .line 7
    iget-object v0, v0, Lc/d/b/a/e/a/uc1;->a:Lc/d/b/a/e/a/pd1;

    check-cast v1, Lc/d/b/a/e/a/vc1;

    iget-object v2, v1, Lc/d/b/a/e/a/vc1;->b:Lc/d/b/a/e/a/qd1;

    iget-object v1, v1, Lc/d/b/a/e/a/vc1;->a:Lc/d/b/a/e/a/od1;

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/pd1;->a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    .line 8
    iput-object v0, p0, Lc/d/b/a/e/a/ni1;->d:Lc/d/b/a/e/a/ct1;

    iget-object v1, p0, Lc/d/b/a/e/a/ni1;->h:Lc/d/b/a/e/a/us1;

    invoke-interface {p1}, Lc/d/b/a/e/a/mi1;->zza()Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/hu0;->w(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/us1;Ljava/util/concurrent/Executor;)V

    return-void

    :catchall_0
    move-exception p1

    .line 9
    monitor-exit v0

    throw p1

    :cond_9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ni1;->a(Lc/d/b/a/e/a/mi1;)V

    return-void
.end method
