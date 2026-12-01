.class public final Lc/d/b/a/e/a/uh2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Ljava/io/IOException;

.field public final synthetic c:Lc/d/b/a/e/a/yh2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yh2;Ljava/io/IOException;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/uh2;->c:Lc/d/b/a/e/a/yh2;

    iput-object p2, p0, Lc/d/b/a/e/a/uh2;->b:Ljava/io/IOException;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/uh2;->c:Lc/d/b/a/e/a/yh2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yh2;->f:Lc/d/b/a/e/a/zh2;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/uh2;->b:Ljava/io/IOException;

    check-cast v0, Lc/d/b/a/e/a/yp;

    .line 3
    iget-object v2, v0, Lc/d/b/a/e/a/yp;->l:Lc/d/b/a/e/a/xp;

    if-eqz v2, :cond_1

    iget-object v0, v0, Lc/d/b/a/e/a/yp;->g:Lc/d/b/a/e/a/ro;

    iget-boolean v0, v0, Lc/d/b/a/e/a/ro;->k:Z

    if-eqz v0, :cond_0

    const-string v0, "onLoadException"

    invoke-interface {v2, v0, v1}, Lc/d/b/a/e/a/xp;->a(Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    :cond_0
    const-string v0, "onLoadError"

    invoke-interface {v2, v0, v1}, Lc/d/b/a/e/a/xp;->b(Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_1
    :goto_0
    return-void
.end method
