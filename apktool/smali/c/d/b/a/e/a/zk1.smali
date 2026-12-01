.class public final Lc/d/b/a/e/a/zk1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/mk1;


# instance fields
.field public final a:Lc/d/b/a/e/a/wk1;

.field public final b:Lc/d/b/a/e/a/uk1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/wk1;Lc/d/b/a/e/a/uk1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zk1;->a:Lc/d/b/a/e/a/wk1;

    iput-object p2, p0, Lc/d/b/a/e/a/zk1;->b:Lc/d/b/a/e/a/uk1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lk1;)Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/zk1;->a:Lc/d/b/a/e/a/wk1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/lk1;->f()Ljava/util/Map;

    move-result-object p1

    iget-object v1, p0, Lc/d/b/a/e/a/zk1;->b:Lc/d/b/a/e/a/uk1;

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/uk1;->a(Ljava/util/Map;)V

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/wk1;->a(Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final b(Lc/d/b/a/e/a/lk1;)V
    .locals 0

    return-void
.end method
