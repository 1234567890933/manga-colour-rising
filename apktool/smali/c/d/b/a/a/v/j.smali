.class public final Lc/d/b/a/a/v/j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Z

.field public final synthetic c:Lc/d/b/a/a/v/k;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/v/k;Z)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/a/v/j;->c:Lc/d/b/a/a/v/k;

    iput-boolean p2, p0, Lc/d/b/a/a/v/j;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :try_start_0
    iget-object v2, p0, Lc/d/b/a/a/v/j;->c:Lc/d/b/a/a/v/k;

    .line 1
    iget-object v3, v2, Lc/d/b/a/a/v/k;->l:Lc/d/b/a/e/a/tm;

    .line 2
    iget-object v3, v3, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    .line 3
    iget-object v2, v2, Lc/d/b/a/a/v/k;->j:Landroid/content/Context;

    .line 4
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v4

    .line 5
    :goto_0
    iget-boolean v4, p0, Lc/d/b/a/a/v/j;->b:Z

    invoke-static {v3, v2, v4}, Lc/d/b/a/e/a/g52;->h(Ljava/lang/String;Landroid/content/Context;Z)Lc/d/b/a/e/a/g52;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/g52;->j()V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v2

    iget-object v3, p0, Lc/d/b/a/a/v/j;->c:Lc/d/b/a/a/v/k;

    .line 6
    iget-object v3, v3, Lc/d/b/a/a/v/k;->h:Lc/d/b/a/e/a/pn1;

    const/16 v4, 0x7eb

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    sub-long/2addr v5, v0

    invoke-virtual {v3, v4, v5, v6, v2}, Lc/d/b/a/e/a/pn1;->c(IJLjava/lang/Exception;)Lc/d/b/a/g/f;

    return-void
.end method
