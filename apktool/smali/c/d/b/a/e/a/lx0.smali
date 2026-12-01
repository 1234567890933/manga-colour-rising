.class public final Lc/d/b/a/e/a/lx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hv0<",
        "Lc/d/b/a/e/a/hb0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/hk0;

.field public final c:Lc/d/b/a/e/a/dc0;

.field public final d:Lc/d/b/a/e/a/mg1;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Lc/d/b/a/e/a/tm;

.field public final g:Lc/d/b/a/e/a/i8;

.field public final h:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/mg1;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/dc0;Lc/d/b/a/e/a/hk0;Lc/d/b/a/e/a/i8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/lx0;->a:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/lx0;->d:Lc/d/b/a/e/a/mg1;

    iput-object p5, p0, Lc/d/b/a/e/a/lx0;->c:Lc/d/b/a/e/a/dc0;

    iput-object p4, p0, Lc/d/b/a/e/a/lx0;->e:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lc/d/b/a/e/a/lx0;->f:Lc/d/b/a/e/a/tm;

    iput-object p6, p0, Lc/d/b/a/e/a/lx0;->b:Lc/d/b/a/e/a/hk0;

    iput-object p7, p0, Lc/d/b/a/e/a/lx0;->g:Lc/d/b/a/e/a/i8;

    sget-object p1, Lc/d/b/a/e/a/w2;->f5:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/lx0;->h:Z

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z
    .locals 0

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/hb0;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/lk0;

    invoke-direct {v0}, Lc/d/b/a/e/a/lk0;-><init>()V

    const/4 v1, 0x0

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/gx0;

    invoke-direct {v2, p0, p2, p1, v0}, Lc/d/b/a/e/a/gx0;-><init>(Lc/d/b/a/e/a/lx0;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/lk0;)V

    iget-object p1, p0, Lc/d/b/a/e/a/lx0;->e:Ljava/util/concurrent/Executor;

    invoke-static {v1, v2, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    .line 1
    new-instance p2, Lc/d/b/a/e/a/hx0;

    invoke-direct {p2, v0}, Lc/d/b/a/e/a/hx0;-><init>(Lc/d/b/a/e/a/lk0;)V

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/lx0;->e:Ljava/util/concurrent/Executor;

    move-object v1, p1

    check-cast v1, Lc/d/b/a/e/a/ur1;

    invoke-virtual {v1, p2, v0}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object p1
.end method
