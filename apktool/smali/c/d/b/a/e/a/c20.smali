.class public final Lc/d/b/a/e/a/c20;
.super Ljava/lang/Object;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a(Lc/d/b/a/e/a/i20;)Lc/d/b/a/e/a/la0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/i20;",
            ")",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/j70;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/la0;

    sget-object v1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-direct {v0, p0, v1}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method
