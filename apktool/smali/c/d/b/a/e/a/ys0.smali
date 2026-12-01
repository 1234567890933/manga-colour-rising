.class public final Lc/d/b/a/e/a/ys0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/xs0;",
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
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/hw;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ii;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/us0;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ji;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/hw;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ii;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/us0;",
            ">;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ys0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/ys0;->b:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/ys0;->c:Lc/d/b/a/e/a/w92;

    iput-object p5, p0, Lc/d/b/a/e/a/ys0;->d:Lc/d/b/a/e/a/w92;

    iput-object p6, p0, Lc/d/b/a/e/a/ys0;->e:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/ys0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/gt;

    invoke-virtual {v0}, Lc/d/b/a/e/a/gt;->b()Landroid/content/Context;

    move-result-object v2

    iget-object v0, p0, Lc/d/b/a/e/a/ys0;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/util/concurrent/Executor;

    new-instance v4, Lc/d/b/a/e/a/ji;

    invoke-direct {v4}, Lc/d/b/a/e/a/ji;-><init>()V

    iget-object v0, p0, Lc/d/b/a/e/a/ys0;->c:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/mt;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/mt;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Lc/d/b/a/e/a/ct;

    const-string v0, "Cannot return null from a non-@Nullable @Provides method"

    .line 2
    invoke-static {v5, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Lc/d/b/a/e/a/ys0;->d:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/vt;

    invoke-virtual {v0}, Lc/d/b/a/e/a/vt;->b()Lc/d/b/a/e/a/ii;

    move-result-object v6

    iget-object v0, p0, Lc/d/b/a/e/a/ys0;->e:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Ljava/util/HashMap;

    new-instance v0, Lc/d/b/a/e/a/xs0;

    move-object v1, v0

    invoke-direct/range {v1 .. v7}, Lc/d/b/a/e/a/xs0;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ji;Lc/d/b/a/e/a/hw;Lc/d/b/a/e/a/ii;Ljava/util/HashMap;)V

    return-object v0
.end method
