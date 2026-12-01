.class public final Lc/d/b/a/e/a/dd1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pd1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R::",
        "Lc/d/b/a/e/a/b40<",
        "TAdT;>;AdT:",
        "Lc/d/b/a/e/a/x00;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pd1<",
        "TR;",
        "Lc/d/b/a/e/a/cd1<",
        "TAdT;>;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/rh1;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/us1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/us1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rh1;Ljava/util/concurrent/Executor;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/bd1;

    invoke-direct {v0}, Lc/d/b/a/e/a/bd1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/dd1;->c:Lc/d/b/a/e/a/us1;

    iput-object p1, p0, Lc/d/b/a/e/a/dd1;->a:Lc/d/b/a/e/a/rh1;

    iput-object p2, p0, Lc/d/b/a/e/a/dd1;->b:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/qd1;",
            "Lc/d/b/a/e/a/od1<",
            "TR;>;)",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/cd1<",
            "TAdT;>;>;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/ld1;

    iget-object v1, p0, Lc/d/b/a/e/a/dd1;->a:Lc/d/b/a/e/a/rh1;

    iget-object v2, p1, Lc/d/b/a/e/a/qd1;->b:Lc/d/b/a/e/a/nd1;

    iget-object v3, p0, Lc/d/b/a/e/a/dd1;->b:Ljava/util/concurrent/Executor;

    invoke-direct {v0, v1, v2, p2, v3}, Lc/d/b/a/e/a/ld1;-><init>(Lc/d/b/a/e/a/rh1;Lc/d/b/a/e/a/nd1;Lc/d/b/a/e/a/od1;Ljava/util/concurrent/Executor;)V

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ld1;->e:Lc/d/b/a/e/a/kd1;

    if-nez v1, :cond_1

    sget-object v1, Lc/d/b/a/e/a/l4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/kd1;

    const/4 v2, 0x0

    invoke-virtual {v0}, Lc/d/b/a/e/a/ld1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lc/d/b/a/e/a/kd1;-><init>(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/ai1;)V

    iput-object v1, v0, Lc/d/b/a/e/a/ld1;->e:Lc/d/b/a/e/a/kd1;

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/ld1;->c:Lc/d/b/a/e/a/od1;

    iget-object v2, v0, Lc/d/b/a/e/a/ld1;->b:Lc/d/b/a/e/a/nd1;

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/od1;->a(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/yc1;

    iget-object v3, v0, Lc/d/b/a/e/a/ld1;->a:Lc/d/b/a/e/a/rh1;

    check-cast v3, Lc/d/b/a/e/a/sh1;

    .line 2
    iget-object v3, v3, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    .line 3
    iget-object v3, v3, Lc/d/b/a/e/a/xh1;->i:Ljava/lang/String;

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/yc1;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/a40;->b(Lc/d/b/a/e/a/yc1;)Lc/d/b/a/e/a/a40;

    invoke-interface {v1}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/b40;

    invoke-interface {v1}, Lc/d/b/a/e/a/b40;->b()Lc/d/b/a/e/a/b20;

    move-result-object v1

    iget-object v2, v0, Lc/d/b/a/e/a/ld1;->a:Lc/d/b/a/e/a/rh1;

    check-cast v2, Lc/d/b/a/e/a/sh1;

    .line 4
    iget-object v2, v2, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    .line 5
    iget-object v3, v1, Lc/d/b/a/e/a/b20;->c:Lc/d/b/a/e/a/bk1;

    sget-object v4, Lc/d/b/a/e/a/vj1;->w:Lc/d/b/a/e/a/vj1;

    iget-object v5, v1, Lc/d/b/a/e/a/b20;->i:Lc/d/b/a/e/a/y30;

    invoke-virtual {v5}, Lc/d/b/a/e/a/y30;->b()Lc/d/b/a/e/a/ct1;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object v3

    new-instance v4, Lc/d/b/a/e/a/y10;

    invoke-direct {v4, v1, v2}, Lc/d/b/a/e/a/y10;-><init>(Lc/d/b/a/e/a/b20;Lc/d/b/a/e/a/xh1;)V

    .line 6
    iget-object v2, v3, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 7
    iget-object v2, v2, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 8
    invoke-virtual {v3, v4, v2}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object v2

    .line 9
    invoke-virtual {v2}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/z10;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/z10;-><init>(Lc/d/b/a/e/a/b20;)V

    iget-object v1, v1, Lc/d/b/a/e/a/b20;->j:Ljava/util/concurrent/Executor;

    .line 10
    new-instance v4, Lc/d/b/a/e/a/vs1;

    invoke-direct {v4, v2, v3}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-virtual {v2, v4, v1}, Lc/d/b/a/e/a/ij1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 11
    invoke-static {v2}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/jd1;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/jd1;-><init>(Lc/d/b/a/e/a/ld1;)V

    iget-object v3, v0, Lc/d/b/a/e/a/ld1;->d:Ljava/util/concurrent/Executor;

    invoke-static {v1, v2, v3}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/id1;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/id1;-><init>(Lc/d/b/a/e/a/ld1;)V

    const-class v3, Lc/d/b/a/e/a/xr0;

    iget-object v4, v0, Lc/d/b/a/e/a/ld1;->d:Ljava/util/concurrent/Executor;

    invoke-static {v1, v3, v2, v4}, Lc/d/b/a/e/a/hu0;->p(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    :goto_0
    sget-object v2, Lc/d/b/a/e/a/hd1;->a:Lc/d/b/a/e/a/tp1;

    iget-object v0, v0, Lc/d/b/a/e/a/ld1;->d:Ljava/util/concurrent/Executor;

    invoke-static {v1, v2, v0}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    goto :goto_1

    :cond_1
    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    .line 12
    :goto_1
    invoke-static {v0}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/zc1;

    invoke-direct {v1, p0, p1, p2}, Lc/d/b/a/e/a/zc1;-><init>(Lc/d/b/a/e/a/dd1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)V

    iget-object p1, p0, Lc/d/b/a/e/a/dd1;->b:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    new-instance p2, Lc/d/b/a/e/a/ad1;

    invoke-direct {p2}, Lc/d/b/a/e/a/ad1;-><init>()V

    const-class v0, Ljava/lang/Exception;

    iget-object v1, p0, Lc/d/b/a/e/a/dd1;->b:Ljava/util/concurrent/Executor;

    invoke-static {p1, v0, p2, v1}, Lc/d/b/a/e/a/hu0;->p(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic b()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
