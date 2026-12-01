.class public final Lc/d/b/a/e/a/cn0;
.super Lc/d/b/a/e/a/en0;
.source ""


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final f:Lc/d/b/a/e/a/uk1;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/sm;Lc/d/b/a/e/a/uk1;Lc/d/b/a/e/a/wk1;)V
    .locals 0

    invoke-direct {p0, p1, p2, p4}, Lc/d/b/a/e/a/en0;-><init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/sm;Lc/d/b/a/e/a/wk1;)V

    iput-object p3, p0, Lc/d/b/a/e/a/cn0;->f:Lc/d/b/a/e/a/uk1;

    iget-object p1, p0, Lc/d/b/a/e/a/en0;->a:Ljava/util/Map;

    invoke-virtual {p3, p1}, Lc/d/b/a/e/a/uk1;->a(Ljava/util/Map;)V

    return-void
.end method
