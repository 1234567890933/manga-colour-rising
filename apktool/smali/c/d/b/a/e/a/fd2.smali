.class public final Lc/d/b/a/e/a/fd2;
.super Landroid/os/Handler;
.source ""


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/gd2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gd2;Landroid/os/Looper;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/fd2;->a:Lc/d/b/a/e/a/gd2;

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/fd2;->a:Lc/d/b/a/e/a/gd2;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget v1, p1, Landroid/os/Message;->what:I

    const/4 v2, 0x1

    packed-switch v1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :pswitch_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/cd2;

    iget-object v0, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dd2;

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/dd2;->f(Lc/d/b/a/e/a/cd2;)V

    goto :goto_0

    :pswitch_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/rd2;

    iget-object v1, v0, Lc/d/b/a/e/a/gd2;->s:Lc/d/b/a/e/a/rd2;

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/rd2;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iput-object p1, v0, Lc/d/b/a/e/a/gd2;->s:Lc/d/b/a/e/a/rd2;

    iget-object v0, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dd2;

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/dd2;->a(Lc/d/b/a/e/a/rd2;)V

    goto :goto_1

    :pswitch_2
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/kd2;

    iget v1, v0, Lc/d/b/a/e/a/gd2;->l:I

    iget v2, p1, Lc/d/b/a/e/a/kd2;->d:I

    sub-int/2addr v1, v2

    iput v1, v0, Lc/d/b/a/e/a/gd2;->l:I

    iget v1, v0, Lc/d/b/a/e/a/gd2;->m:I

    if-nez v1, :cond_1

    iget-object v1, p1, Lc/d/b/a/e/a/kd2;->a:Lc/d/b/a/e/a/xd2;

    iput-object v1, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    iget-object v1, p1, Lc/d/b/a/e/a/kd2;->b:Ljava/lang/Object;

    iput-object v1, v0, Lc/d/b/a/e/a/gd2;->p:Ljava/lang/Object;

    iget-object p1, p1, Lc/d/b/a/e/a/kd2;->c:Lc/d/b/a/e/a/id2;

    iput-object p1, v0, Lc/d/b/a/e/a/gd2;->t:Lc/d/b/a/e/a/id2;

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dd2;

    iget-object v2, v0, Lc/d/b/a/e/a/gd2;->o:Lc/d/b/a/e/a/xd2;

    iget-object v3, v0, Lc/d/b/a/e/a/gd2;->p:Ljava/lang/Object;

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/dd2;->b(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V

    goto :goto_2

    :pswitch_3
    iget v1, v0, Lc/d/b/a/e/a/gd2;->l:I

    if-nez v1, :cond_1

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/id2;

    iput-object p1, v0, Lc/d/b/a/e/a/gd2;->t:Lc/d/b/a/e/a/id2;

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/dd2;

    invoke-interface {v0}, Lc/d/b/a/e/a/dd2;->d()V

    goto :goto_3

    :pswitch_4
    iget v1, v0, Lc/d/b/a/e/a/gd2;->l:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Lc/d/b/a/e/a/gd2;->l:I

    if-nez v1, :cond_1

    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/id2;

    iput-object v1, v0, Lc/d/b/a/e/a/gd2;->t:Lc/d/b/a/e/a/id2;

    iget p1, p1, Landroid/os/Message;->arg1:I

    if-eqz p1, :cond_1

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/dd2;

    invoke-interface {v0}, Lc/d/b/a/e/a/dd2;->d()V

    goto :goto_4

    :pswitch_5
    iget v1, v0, Lc/d/b/a/e/a/gd2;->m:I

    if-nez v1, :cond_1

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/ej2;

    iput-boolean v2, v0, Lc/d/b/a/e/a/gd2;->i:Z

    iget-object v1, p1, Lc/d/b/a/e/a/ej2;->a:Lc/d/b/a/e/a/ri2;

    iput-object v1, v0, Lc/d/b/a/e/a/gd2;->q:Lc/d/b/a/e/a/ri2;

    iget-object v1, p1, Lc/d/b/a/e/a/ej2;->b:Lc/d/b/a/e/a/cj2;

    iput-object v1, v0, Lc/d/b/a/e/a/gd2;->r:Lc/d/b/a/e/a/cj2;

    iget-object v1, v0, Lc/d/b/a/e/a/gd2;->b:Lc/d/b/a/e/a/aj2;

    iget-object p1, p1, Lc/d/b/a/e/a/ej2;->c:Ljava/lang/Object;

    .line 2
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/yi2;

    .line 3
    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dd2;

    iget-object v2, v0, Lc/d/b/a/e/a/gd2;->q:Lc/d/b/a/e/a/ri2;

    iget-object v3, v0, Lc/d/b/a/e/a/gd2;->r:Lc/d/b/a/e/a/cj2;

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/dd2;->c(Lc/d/b/a/e/a/ri2;Lc/d/b/a/e/a/cj2;)V

    goto :goto_5

    :pswitch_6
    iget p1, p1, Landroid/os/Message;->arg1:I

    if-eqz p1, :cond_0

    goto :goto_6

    :cond_0
    const/4 v2, 0x0

    :goto_6
    iput-boolean v2, v0, Lc/d/b/a/e/a/gd2;->n:Z

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dd2;

    iget-boolean v2, v0, Lc/d/b/a/e/a/gd2;->n:Z

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/dd2;->l0(Z)V

    goto :goto_7

    :pswitch_7
    iget p1, p1, Landroid/os/Message;->arg1:I

    iput p1, v0, Lc/d/b/a/e/a/gd2;->k:I

    iget-object p1, v0, Lc/d/b/a/e/a/gd2;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dd2;

    iget-boolean v2, v0, Lc/d/b/a/e/a/gd2;->j:Z

    iget v3, v0, Lc/d/b/a/e/a/gd2;->k:I

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/dd2;->g(ZI)V

    goto :goto_8

    :pswitch_8
    iget p1, v0, Lc/d/b/a/e/a/gd2;->m:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v0, Lc/d/b/a/e/a/gd2;->m:I

    :cond_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
