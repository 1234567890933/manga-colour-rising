.class public final synthetic Lc/d/b/a/e/a/sh0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ss;


# instance fields
.field public final b:Lc/d/b/a/e/a/ai0;

.field public final c:Lc/d/b/a/e/a/ir;

.field public final d:Lc/d/b/a/e/a/cn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ai0;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/cn;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sh0;->b:Lc/d/b/a/e/a/ai0;

    iput-object p2, p0, Lc/d/b/a/e/a/sh0;->c:Lc/d/b/a/e/a/ir;

    iput-object p3, p0, Lc/d/b/a/e/a/sh0;->d:Lc/d/b/a/e/a/cn;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/sh0;->b:Lc/d/b/a/e/a/ai0;

    iget-object v1, p0, Lc/d/b/a/e/a/sh0;->c:Lc/d/b/a/e/a/ir;

    iget-object v2, p0, Lc/d/b/a/e/a/sh0;->d:Lc/d/b/a/e/a/cn;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_1

    iget-object p1, v0, Lc/d/b/a/e/a/ai0;->a:Lc/d/b/a/e/a/mg1;

    iget-object p1, p1, Lc/d/b/a/e/a/mg1;->a:Lc/d/b/a/e/a/d2;

    if-eqz p1, :cond_0

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->f()Lc/d/b/a/e/a/es;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->f()Lc/d/b/a/e/a/es;

    move-result-object p1

    iget-object v0, v0, Lc/d/b/a/e/a/ai0;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->a:Lc/d/b/a/e/a/d2;

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/es;->E3(Lc/d/b/a/e/a/d2;)V

    .line 2
    :cond_0
    iget-object p1, v2, Lc/d/b/a/e/a/cn;->c:Ljava/lang/Object;

    invoke-virtual {v2, p1}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    goto :goto_0

    .line 3
    :cond_1
    new-instance p1, Lc/d/b/a/e/a/yy0;

    const/4 v0, 0x1

    const-string v1, "Instream video Web View failed to load."

    invoke-direct {p1, v0, v1}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    invoke-virtual {v2, p1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    :goto_0
    return-void
.end method
