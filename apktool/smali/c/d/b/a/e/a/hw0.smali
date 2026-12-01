.class public final synthetic Lc/d/b/a/e/a/hw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/jw0;

.field public final c:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/jw0;Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/hw0;->b:Lc/d/b/a/e/a/jw0;

    iput-object p2, p0, Lc/d/b/a/e/a/hw0;->c:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/hw0;->b:Lc/d/b/a/e/a/jw0;

    iget-object v1, p0, Lc/d/b/a/e/a/hw0;->c:Lc/d/b/a/e/a/ir;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->q0()V

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->f()Lc/d/b/a/e/a/es;

    move-result-object v1

    iget-object v0, v0, Lc/d/b/a/e/a/jw0;->d:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->a:Lc/d/b/a/e/a/d2;

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/es;->E3(Lc/d/b/a/e/a/d2;)V

    :cond_0
    return-void
.end method
