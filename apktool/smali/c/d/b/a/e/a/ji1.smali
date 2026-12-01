.class public final Lc/d/b/a/e/a/ji1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/zh1;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ni1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ni1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ji1;->a:Lc/d/b/a/e/a/ni1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ji1;->a:Lc/d/b/a/e/a/ni1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/ji1;->a:Lc/d/b/a/e/a/ni1;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/ni1;->c:Lc/d/b/a/e/a/jt1;

    .line 2
    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/jt1;->l(Ljava/lang/Throwable;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 4

    check-cast p1, Lc/d/b/a/e/a/zh1;

    iget-object v0, p0, Lc/d/b/a/e/a/ji1;->a:Lc/d/b/a/e/a/ni1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/ji1;->a:Lc/d/b/a/e/a/ni1;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/ni1;->f:Lc/d/b/a/e/a/uc1;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/uc1;->a:Lc/d/b/a/e/a/pd1;

    check-cast v1, Lc/d/b/a/e/a/qc1;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/qc1;->a:Lc/d/b/a/e/a/b40;

    .line 4
    invoke-interface {v1}, Lc/d/b/a/e/a/b40;->b()Lc/d/b/a/e/a/b20;

    move-result-object v1

    iput-object v1, p1, Lc/d/b/a/e/a/zh1;->a:Lc/d/b/a/e/a/b20;

    .line 5
    iget-object v1, p0, Lc/d/b/a/e/a/ji1;->a:Lc/d/b/a/e/a/ni1;

    .line 6
    iget v2, v1, Lc/d/b/a/e/a/ni1;->i:I

    const/4 v3, 0x2

    if-eq v2, v3, :cond_0

    .line 7
    iget-object v2, v1, Lc/d/b/a/e/a/ni1;->e:Lc/d/b/a/e/a/rh1;

    .line 8
    iget-object v1, v1, Lc/d/b/a/e/a/ni1;->b:Lc/d/b/a/e/a/mi1;

    .line 9
    invoke-interface {v1}, Lc/d/b/a/e/a/mi1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v2, Lc/d/b/a/e/a/sh1;

    :try_start_1
    invoke-virtual {v2, v1, p1}, Lc/d/b/a/e/a/sh1;->a(Lc/d/b/a/e/a/ai1;Lc/d/b/a/e/a/zh1;)Z

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/ji1;->a:Lc/d/b/a/e/a/ni1;

    .line 10
    iget v2, v1, Lc/d/b/a/e/a/ni1;->i:I

    const/4 v3, 0x1

    if-ne v2, v3, :cond_1

    .line 11
    iget-object v2, v1, Lc/d/b/a/e/a/ni1;->b:Lc/d/b/a/e/a/mi1;

    .line 12
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/ni1;->a(Lc/d/b/a/e/a/mi1;)V

    .line 13
    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/ji1;->a:Lc/d/b/a/e/a/ni1;

    .line 14
    iput v3, v1, Lc/d/b/a/e/a/ni1;->i:I

    .line 15
    iget-object v1, v1, Lc/d/b/a/e/a/ni1;->c:Lc/d/b/a/e/a/jt1;

    .line 16
    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/jt1;->k(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
