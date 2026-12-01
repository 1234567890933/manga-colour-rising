.class public Lc/d/b/a/e/a/lb0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/lc0;

.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lc0;Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/lb0;->a:Lc/d/b/a/e/a/lc0;

    iput-object p2, p0, Lc/d/b/a/e/a/lb0;->b:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public a(Lc/d/b/a/e/a/r30;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/r30;",
            ")",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/r40;",
            ">;>;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/la0;

    invoke-direct {v1, p1, v0}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-static {v1}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public b(Lc/d/b/a/e/a/r30;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/r30;",
            ")",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/da0;",
            ">;>;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/la0;

    invoke-direct {v1, p1, v0}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-static {v1}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method
