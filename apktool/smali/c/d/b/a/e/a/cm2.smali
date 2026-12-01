.class public final Lc/d/b/a/e/a/cm2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Lc/d/b/a/e/a/gm2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gm2;Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/cm2;->c:Lc/d/b/a/e/a/gm2;

    iput-object p2, p0, Lc/d/b/a/e/a/cm2;->b:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget-object v0, p0, Lc/d/b/a/e/a/cm2;->c:Lc/d/b/a/e/a/gm2;

    iget-object v1, p0, Lc/d/b/a/e/a/cm2;->b:Landroid/view/View;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    new-instance v11, Lc/d/b/a/e/a/vl2;

    iget v3, v0, Lc/d/b/a/e/a/gm2;->g:I

    iget v4, v0, Lc/d/b/a/e/a/gm2;->h:I

    iget v5, v0, Lc/d/b/a/e/a/gm2;->i:I

    iget v6, v0, Lc/d/b/a/e/a/gm2;->j:I

    iget v7, v0, Lc/d/b/a/e/a/gm2;->k:I

    iget v8, v0, Lc/d/b/a/e/a/gm2;->l:I

    iget v9, v0, Lc/d/b/a/e/a/gm2;->m:I

    iget-boolean v10, v0, Lc/d/b/a/e/a/gm2;->p:Z

    move-object v2, v11

    invoke-direct/range {v2 .. v10}, Lc/d/b/a/e/a/vl2;-><init>(IIIIIIIZ)V

    .line 2
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->f:Lc/d/b/a/e/a/bm2;

    .line 3
    invoke-virtual {v2}, Lc/d/b/a/e/a/bm2;->e()Landroid/content/Context;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object v3, v0, Lc/d/b/a/e/a/gm2;->n:Ljava/lang/String;

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    sget-object v4, Lc/d/b/a/e/a/w2;->N:Lc/d/b/a/e/a/o2;

    .line 4
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    const-string v5, "id"

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v4, v5, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_0

    iget-object v3, v0, Lc/d/b/a/e/a/gm2;->n:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    :cond_0
    invoke-virtual {v0, v1, v11}, Lc/d/b/a/e/a/gm2;->a(Landroid/view/View;Lc/d/b/a/e/a/vl2;)Lc/d/b/a/e/a/fm2;

    move-result-object v1

    invoke-virtual {v11}, Lc/d/b/a/e/a/vl2;->b()V

    iget v2, v1, Lc/d/b/a/e/a/fm2;->a:I

    if-nez v2, :cond_1

    iget v2, v1, Lc/d/b/a/e/a/fm2;->b:I

    if-eqz v2, :cond_5

    :cond_1
    iget v1, v1, Lc/d/b/a/e/a/fm2;->b:I

    if-nez v1, :cond_2

    .line 6
    iget v2, v11, Lc/d/b/a/e/a/vl2;->k:I

    if-eqz v2, :cond_5

    :cond_2
    if-nez v1, :cond_4

    .line 7
    iget-object v1, v0, Lc/d/b/a/e/a/gm2;->e:Lc/d/b/a/e/a/wl2;

    .line 8
    iget-object v2, v1, Lc/d/b/a/e/a/wl2;->a:Ljava/lang/Object;

    monitor-enter v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v1, v1, Lc/d/b/a/e/a/wl2;->c:Ljava/util/List;

    invoke-interface {v1, v11}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    monitor-exit v2

    const/4 v1, 0x1

    goto :goto_0

    :cond_3
    monitor-exit v2

    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_5

    goto :goto_1

    :catchall_0
    move-exception v0

    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw v0

    .line 9
    :cond_4
    :goto_1
    iget-object v0, v0, Lc/d/b/a/e/a/gm2;->e:Lc/d/b/a/e/a/wl2;

    invoke-virtual {v0, v11}, Lc/d/b/a/e/a/wl2;->b(Lc/d/b/a/e/a/vl2;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    const-string v1, "Exception in fetchContentOnUIThread"

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v2, "ContentFetchTask.fetchContent"

    .line 11
    iget-object v3, v1, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v1, v1, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v3, v1}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v1

    invoke-interface {v1, v0, v2}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    :cond_5
    :goto_2
    return-void
.end method
