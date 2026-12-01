.class public final Lc/d/b/a/e/a/sk1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/mk1;


# instance fields
.field public final a:Lc/d/b/a/e/a/wk1;

.field public final b:Lc/d/b/a/e/a/uk1;

.field public final c:Lc/d/b/a/e/a/ik1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ik1;Lc/d/b/a/e/a/wk1;Lc/d/b/a/e/a/uk1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sk1;->c:Lc/d/b/a/e/a/ik1;

    iput-object p2, p0, Lc/d/b/a/e/a/sk1;->a:Lc/d/b/a/e/a/wk1;

    iput-object p3, p0, Lc/d/b/a/e/a/sk1;->b:Lc/d/b/a/e/a/uk1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lk1;)Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/sk1;->a:Lc/d/b/a/e/a/wk1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/lk1;->f()Ljava/util/Map;

    move-result-object p1

    iget-object v1, p0, Lc/d/b/a/e/a/sk1;->b:Lc/d/b/a/e/a/uk1;

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/uk1;->a(Ljava/util/Map;)V

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/wk1;->a(Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final b(Lc/d/b/a/e/a/lk1;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/sk1;->c:Lc/d/b/a/e/a/ik1;

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/sk1;->a(Lc/d/b/a/e/a/lk1;)Ljava/lang/String;

    move-result-object p1

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ik1;->a:Ljava/util/concurrent/Executor;

    new-instance v2, Lc/d/b/a/e/a/hk1;

    invoke-direct {v2, v0, p1}, Lc/d/b/a/e/a/hk1;-><init>(Lc/d/b/a/e/a/ik1;Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
