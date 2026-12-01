.class public final Lc/d/b/a/e/a/sh2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/yh2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yh2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/sh2;->b:Lc/d/b/a/e/a/yh2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/sh2;->b:Lc/d/b/a/e/a/yh2;

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/yh2;->G:Z

    if-nez v1, :cond_0

    .line 2
    iget-object v1, v0, Lc/d/b/a/e/a/yh2;->p:Lc/d/b/a/e/a/bi2;

    .line 3
    invoke-interface {v1, v0}, Lc/d/b/a/e/a/bi2;->e(Lc/d/b/a/e/a/oi2;)V

    :cond_0
    return-void
.end method
