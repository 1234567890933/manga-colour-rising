.class public final Lc/d/b/a/e/a/em;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/am2;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lc/d/b/a/a/v/b/v0;

.field public final c:Lc/d/b/a/e/a/cm;

.field public final d:Lc/d/b/a/e/a/bm;

.field public final e:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lc/d/b/a/e/a/vl;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lc/d/b/a/e/a/dm;",
            ">;"
        }
    .end annotation
.end field

.field public g:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc/d/b/a/a/v/b/v0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/em;->a:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/em;->e:Ljava/util/HashSet;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/em;->f:Ljava/util/HashSet;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/em;->g:Z

    new-instance v0, Lc/d/b/a/e/a/bm;

    invoke-direct {v0, p1, p2}, Lc/d/b/a/e/a/bm;-><init>(Ljava/lang/String;Lc/d/b/a/a/v/b/v0;)V

    iput-object v0, p0, Lc/d/b/a/e/a/em;->d:Lc/d/b/a/e/a/bm;

    iput-object p2, p0, Lc/d/b/a/e/a/em;->b:Lc/d/b/a/a/v/b/v0;

    new-instance p1, Lc/d/b/a/e/a/cm;

    invoke-direct {p1}, Lc/d/b/a/e/a/cm;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/em;->c:Lc/d/b/a/e/a/cm;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 4

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v0

    if-eqz p1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/em;->b:Lc/d/b/a/a/v/b/v0;

    invoke-interface {p1}, Lc/d/b/a/a/v/b/v0;->l()J

    move-result-wide v2

    sget-object p1, Lc/d/b/a/e/a/w2;->z0:Lc/d/b/a/e/a/o2;

    sub-long/2addr v0, v2

    .line 3
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long p1, v0, v2

    if-lez p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/em;->d:Lc/d/b/a/e/a/bm;

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/em;->d:Lc/d/b/a/e/a/bm;

    iget-object v0, p0, Lc/d/b/a/e/a/em;->b:Lc/d/b/a/a/v/b/v0;

    invoke-interface {v0}, Lc/d/b/a/a/v/b/v0;->r()I

    move-result v0

    :goto_0
    iput v0, p1, Lc/d/b/a/e/a/bm;->d:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/em;->g:Z

    return-void

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/em;->b:Lc/d/b/a/a/v/b/v0;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/a/v/b/v0;->q0(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/em;->b:Lc/d/b/a/a/v/b/v0;

    iget-object v0, p0, Lc/d/b/a/e/a/em;->d:Lc/d/b/a/e/a/bm;

    iget v0, v0, Lc/d/b/a/e/a/bm;->d:I

    invoke-interface {p1, v0}, Lc/d/b/a/a/v/b/v0;->n0(I)V

    return-void
.end method

.method public final b(Lc/d/b/a/e/a/vl;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/em;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/em;->e:Ljava/util/HashSet;

    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
