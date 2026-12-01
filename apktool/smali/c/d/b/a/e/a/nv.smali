.class public final synthetic Lc/d/b/a/e/a/nv;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/pv;

.field public final c:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pv;Ljava/lang/Runnable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/nv;->b:Lc/d/b/a/e/a/pv;

    iput-object p2, p0, Lc/d/b/a/e/a/nv;->c:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/nv;->b:Lc/d/b/a/e/a/pv;

    iget-object v1, p0, Lc/d/b/a/e/a/nv;->c:Ljava/lang/Runnable;

    sget-object v2, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    new-instance v3, Lc/d/b/a/e/a/ov;

    invoke-direct {v3, v0, v1}, Lc/d/b/a/e/a/ov;-><init>(Lc/d/b/a/e/a/pv;Ljava/lang/Runnable;)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
