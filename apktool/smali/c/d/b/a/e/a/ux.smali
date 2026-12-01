.class public final Lc/d/b/a/e/a/ux;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gl2;


# instance fields
.field public b:Lc/d/b/a/e/a/ir;

.field public final c:Ljava/util/concurrent/Executor;

.field public final d:Lc/d/b/a/e/a/gx;

.field public final e:Lc/d/b/a/b/k/b;

.field public f:Z

.field public g:Z

.field public final h:Lc/d/b/a/e/a/jx;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/gx;Lc/d/b/a/b/k/b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/ux;->f:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/ux;->g:Z

    new-instance v0, Lc/d/b/a/e/a/jx;

    invoke-direct {v0}, Lc/d/b/a/e/a/jx;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/ux;->h:Lc/d/b/a/e/a/jx;

    iput-object p1, p0, Lc/d/b/a/e/a/ux;->c:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lc/d/b/a/e/a/ux;->d:Lc/d/b/a/e/a/gx;

    iput-object p3, p0, Lc/d/b/a/e/a/ux;->e:Lc/d/b/a/b/k/b;

    return-void
.end method


# virtual methods
.method public final Y(Lc/d/b/a/e/a/fl2;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ux;->h:Lc/d/b/a/e/a/jx;

    iget-boolean v1, p0, Lc/d/b/a/e/a/ux;->g:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    iget-boolean v1, p1, Lc/d/b/a/e/a/fl2;->j:Z

    :goto_0
    iput-boolean v1, v0, Lc/d/b/a/e/a/jx;->a:Z

    iget-object v1, p0, Lc/d/b/a/e/a/ux;->e:Lc/d/b/a/b/k/b;

    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v1

    iput-wide v1, v0, Lc/d/b/a/e/a/jx;->c:J

    iget-object v0, p0, Lc/d/b/a/e/a/ux;->h:Lc/d/b/a/e/a/jx;

    iput-object p1, v0, Lc/d/b/a/e/a/jx;->e:Lc/d/b/a/e/a/fl2;

    iget-boolean p1, p0, Lc/d/b/a/e/a/ux;->f:Z

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/ux;->a()V

    :cond_1
    return-void
.end method

.method public final a()V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ux;->d:Lc/d/b/a/e/a/gx;

    iget-object v1, p0, Lc/d/b/a/e/a/ux;->h:Lc/d/b/a/e/a/jx;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/gx;->a(Lc/d/b/a/e/a/jx;)Lorg/json/JSONObject;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/ux;->b:Lc/d/b/a/e/a/ir;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/ux;->c:Ljava/util/concurrent/Executor;

    new-instance v2, Lc/d/b/a/e/a/tx;

    invoke-direct {v2, p0, v0}, Lc/d/b/a/e/a/tx;-><init>(Lc/d/b/a/e/a/ux;Lorg/json/JSONObject;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-void

    :catch_0
    move-exception v0

    const-string v1, "Failed to call video active view js"

    invoke-static {v1, v0}, Lb/v/c;->O0(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
