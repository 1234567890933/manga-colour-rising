.class public final Lc/d/b/a/e/a/gk1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/zb;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/tm;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fk1;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/fk1;",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/tm;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/gk1;->a:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/gk1;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/gk1;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/gt;

    invoke-virtual {v0}, Lc/d/b/a/e/a/gt;->b()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/gk1;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/pt;

    invoke-virtual {v1}, Lc/d/b/a/e/a/pt;->b()Lc/d/b/a/e/a/tm;

    move-result-object v1

    .line 1
    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 2
    monitor-enter v2

    :try_start_0
    new-instance v3, Lc/d/b/a/e/a/zb;

    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v4

    .line 4
    :goto_0
    sget-object v4, Lc/d/b/a/e/a/w2;->a:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-direct {v3, v0, v1, v4}, Lc/d/b/a/e/a/zb;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Ljava/lang/String;)V

    monitor-exit v2

    return-object v3

    :catchall_0
    move-exception v0

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
