.class public Lc/d/b/a/e/a/en0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/sm;

.field public final d:Z

.field public final e:Lc/d/b/a/e/a/wk1;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/sm;Lc/d/b/a/e/a/wk1;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lc/d/b/a/e/a/b4;->b:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/en0;->a:Ljava/util/Map;

    iput-object p1, p0, Lc/d/b/a/e/a/en0;->b:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lc/d/b/a/e/a/en0;->c:Lc/d/b/a/e/a/sm;

    sget-object p1, Lc/d/b/a/e/a/w2;->d1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lc/d/b/a/e/a/w2;->e1:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p2, Lc/d/b/a/e/a/ct2;->h:Ljava/util/Random;

    .line 6
    invoke-virtual {p1}, Ljava/util/Random;->nextFloat()F

    move-result p1

    float-to-double p1, p1

    sget-object v0, Lc/d/b/a/e/a/b4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    cmpg-double p1, p1, v0

    if-gtz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lc/d/b/a/e/a/en0;->d:Z

    iput-object p3, p0, Lc/d/b/a/e/a/en0;->e:Lc/d/b/a/e/a/wk1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/en0;->e:Lc/d/b/a/e/a/wk1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/wk1;->a(Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    iget-boolean v0, p0, Lc/d/b/a/e/a/en0;->d:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/en0;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Lc/d/b/a/e/a/dn0;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/a/dn0;-><init>(Lc/d/b/a/e/a/en0;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    return-void
.end method
