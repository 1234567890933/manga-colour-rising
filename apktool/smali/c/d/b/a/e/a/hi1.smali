.class public final synthetic Lc/d/b/a/e/a/hi1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ni1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ni1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/hi1;->a:Lc/d/b/a/e/a/ni1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/hi1;->a:Lc/d/b/a/e/a/ni1;

    check-cast p1, Lc/d/b/a/e/a/zh1;

    .line 1
    monitor-enter v0

    :try_start_0
    new-instance v1, Lc/d/b/a/e/a/ki1;

    iget-object v2, v0, Lc/d/b/a/e/a/ni1;->b:Lc/d/b/a/e/a/mi1;

    invoke-direct {v1, p1, v2}, Lc/d/b/a/e/a/ki1;-><init>(Lc/d/b/a/e/a/zh1;Lc/d/b/a/e/a/mi1;)V

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
