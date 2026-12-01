.class public final Lc/d/b/a/e/a/ut0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/qt0;

.field public final b:Lc/d/b/a/e/a/dt1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/qt0;Lc/d/b/a/e/a/dt1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ut0;->a:Lc/d/b/a/e/a/qt0;

    iput-object p2, p0, Lc/d/b/a/e/a/ut0;->b:Lc/d/b/a/e/a/dt1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/gj1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/gj1<",
            "Landroid/database/sqlite/SQLiteDatabase;",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/ut0;->b:Lc/d/b/a/e/a/dt1;

    iget-object v1, p0, Lc/d/b/a/e/a/ut0;->a:Lc/d/b/a/e/a/qt0;

    .line 1
    new-instance v2, Lc/d/b/a/e/a/st0;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/st0;-><init>(Lc/d/b/a/e/a/qt0;)V

    .line 2
    invoke-interface {v0, v2}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/tt0;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/tt0;-><init>(Lc/d/b/a/e/a/gj1;)V

    iget-object p1, p0, Lc/d/b/a/e/a/ut0;->b:Lc/d/b/a/e/a/dt1;

    .line 3
    new-instance v2, Lc/d/b/a/e/a/vs1;

    invoke-direct {v2, v0, v1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v0, v2, p1}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method
