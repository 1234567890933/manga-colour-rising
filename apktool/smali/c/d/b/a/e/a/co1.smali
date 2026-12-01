.class public final Lc/d/b/a/e/a/co1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/pn1;

.field public final d:Lc/d/b/a/e/a/qn1;

.field public final e:Lc/d/b/a/e/a/bo1;

.field public final f:Lc/d/b/a/e/a/bo1;

.field public g:Lc/d/b/a/g/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/g/f<",
            "Lc/d/b/a/e/a/w01;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lc/d/b/a/g/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/g/f<",
            "Lc/d/b/a/e/a/w01;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/pn1;Lc/d/b/a/e/a/qn1;Lc/d/b/a/e/a/zn1;Lc/d/b/a/e/a/ao1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/co1;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/co1;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/co1;->c:Lc/d/b/a/e/a/pn1;

    iput-object p4, p0, Lc/d/b/a/e/a/co1;->d:Lc/d/b/a/e/a/qn1;

    iput-object p5, p0, Lc/d/b/a/e/a/co1;->e:Lc/d/b/a/e/a/bo1;

    iput-object p6, p0, Lc/d/b/a/e/a/co1;->f:Lc/d/b/a/e/a/bo1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/concurrent/Callable;)Lc/d/b/a/g/f;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "Lc/d/b/a/e/a/w01;",
            ">;)",
            "Lc/d/b/a/g/f<",
            "Lc/d/b/a/e/a/w01;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/co1;->b:Ljava/util/concurrent/Executor;

    const-string v1, "Executor must not be null"

    .line 1
    invoke-static {v0, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "Callback must not be null"

    invoke-static {p1, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lc/d/b/a/g/t;

    invoke-direct {v1}, Lc/d/b/a/g/t;-><init>()V

    new-instance v2, Lc/d/b/a/g/v;

    invoke-direct {v2, v1, p1}, Lc/d/b/a/g/v;-><init>(Lc/d/b/a/g/t;Ljava/util/concurrent/Callable;)V

    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    iget-object p1, p0, Lc/d/b/a/e/a/co1;->b:Ljava/util/concurrent/Executor;

    new-instance v0, Lc/d/b/a/e/a/yn1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/yn1;-><init>(Lc/d/b/a/e/a/co1;)V

    .line 3
    iget-object v2, v1, Lc/d/b/a/g/t;->b:Lc/d/b/a/g/q;

    new-instance v3, Lc/d/b/a/g/n;

    .line 4
    sget v4, Lc/d/b/a/g/u;->a:I

    .line 5
    invoke-direct {v3, p1, v0}, Lc/d/b/a/g/n;-><init>(Ljava/util/concurrent/Executor;Lc/d/b/a/g/c;)V

    invoke-virtual {v2, v3}, Lc/d/b/a/g/q;->b(Lc/d/b/a/g/r;)V

    invoke-virtual {v1}, Lc/d/b/a/g/t;->g()V

    return-object v1
.end method
