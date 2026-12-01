.class public final synthetic Lc/d/b/a/e/a/ae0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/fe0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fe0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ae0;->b:Lc/d/b/a/e/a/fe0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ae0;->b:Lc/d/b/a/e/a/fe0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {v1}, Lc/d/b/a/e/a/se0;->A()V

    iget-object v0, v0, Lc/d/b/a/e/a/fe0;->j:Lc/d/b/a/e/a/ke0;

    .line 2
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/ke0;->i:Lc/d/b/a/e/a/ir;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->destroy()V

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->i:Lc/d/b/a/e/a/ir;

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/ke0;->j:Lc/d/b/a/e/a/ir;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->destroy()V

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->j:Lc/d/b/a/e/a/ir;

    :cond_1
    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->k:Lc/d/b/a/c/a;

    iget-object v1, v0, Lc/d/b/a/e/a/ke0;->r:Lb/f/h;

    invoke-virtual {v1}, Lb/f/h;->clear()V

    iget-object v1, v0, Lc/d/b/a/e/a/ke0;->s:Lb/f/h;

    invoke-virtual {v1}, Lb/f/h;->clear()V

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->b:Lc/d/b/a/e/a/a1;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->c:Lc/d/b/a/e/a/f5;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->d:Landroid/view/View;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->e:Ljava/util/List;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->h:Landroid/os/Bundle;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->l:Landroid/view/View;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->m:Lc/d/b/a/c/a;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->o:Lc/d/b/a/e/a/l5;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->p:Lc/d/b/a/e/a/l5;

    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->q:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
