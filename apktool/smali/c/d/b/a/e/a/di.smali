.class public final Lc/d/b/a/e/a/di;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lc/d/b/a/e/a/ci;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lc/d/b/a/e/a/fi;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fi;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/di;->b:Lc/d/b/a/e/a/fi;

    iput-object p2, p0, Lc/d/b/a/e/a/di;->a:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/di;->b:Lc/d/b/a/e/a/fi;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/fi;->a:Ljava/util/WeakHashMap;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/di;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ei;

    if-eqz v0, :cond_1

    iget-wide v1, v0, Lc/d/b/a/e/a/ei;->a:J

    sget-object v3, Lc/d/b/a/e/a/y3;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v3}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    add-long/2addr v3, v1

    .line 3
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v1

    cmp-long v1, v3, v1

    if-gez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Lc/d/b/a/e/a/bi;

    iget-object v2, p0, Lc/d/b/a/e/a/di;->a:Landroid/content/Context;

    iget-object v0, v0, Lc/d/b/a/e/a/ei;->b:Lc/d/b/a/e/a/ci;

    invoke-direct {v1, v2, v0}, Lc/d/b/a/e/a/bi;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/ci;)V

    invoke-virtual {v1}, Lc/d/b/a/e/a/bi;->a()Lc/d/b/a/e/a/ci;

    move-result-object v0

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v0, Lc/d/b/a/e/a/bi;

    iget-object v1, p0, Lc/d/b/a/e/a/di;->a:Landroid/content/Context;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/bi;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/bi;->a()Lc/d/b/a/e/a/ci;

    move-result-object v0

    :goto_1
    iget-object v1, p0, Lc/d/b/a/e/a/di;->b:Lc/d/b/a/e/a/fi;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/fi;->a:Ljava/util/WeakHashMap;

    .line 6
    iget-object v2, p0, Lc/d/b/a/e/a/di;->a:Landroid/content/Context;

    new-instance v3, Lc/d/b/a/e/a/ei;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/ei;-><init>(Lc/d/b/a/e/a/ci;)V

    invoke-virtual {v1, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
