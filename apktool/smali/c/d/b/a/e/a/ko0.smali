.class public final synthetic Lc/d/b/a/e/a/ko0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/uo0;

.field public final c:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uo0;Lc/d/b/a/e/a/dn;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ko0;->b:Lc/d/b/a/e/a/uo0;

    iput-object p2, p0, Lc/d/b/a/e/a/ko0;->c:Lc/d/b/a/e/a/dn;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ko0;->b:Lc/d/b/a/e/a/uo0;

    iget-object v1, p0, Lc/d/b/a/e/a/ko0;->c:Lc/d/b/a/e/a/dn;

    .line 1
    iget-object v2, v0, Lc/d/b/a/e/a/uo0;->i:Ljava/util/concurrent/Executor;

    new-instance v3, Lc/d/b/a/e/a/po0;

    invoke-direct {v3, v0, v1}, Lc/d/b/a/e/a/po0;-><init>(Lc/d/b/a/e/a/uo0;Lc/d/b/a/e/a/dn;)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
