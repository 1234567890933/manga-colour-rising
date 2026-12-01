.class public final synthetic Lc/d/b/a/e/a/yd0;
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

    iput-object p1, p0, Lc/d/b/a/e/a/yd0;->b:Lc/d/b/a/e/a/fe0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/yd0;->b:Lc/d/b/a/e/a/fe0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->j:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ke0;->r()I

    move-result v1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    const-string v2, "Google"

    const/4 v3, 0x1

    if-eq v1, v3, :cond_5

    const/4 v4, 0x2

    if-eq v1, v4, :cond_4

    const/4 v4, 0x3

    if-eq v1, v4, :cond_2

    const/4 v4, 0x6

    if-eq v1, v4, :cond_1

    const/4 v2, 0x7

    if-eq v1, v2, :cond_0

    :try_start_1
    const-string v0, "Wrong native template id!"

    invoke-static {v0}, Lb/v/c;->n1(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->e:Lc/d/b/a/e/a/ca;

    if-eqz v1, :cond_6

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/fe0;->r:Lc/d/b/a/e/a/m92;

    invoke-interface {v0}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/y9;

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/ca;->I1(Lc/d/b/a/e/a/y9;)V

    goto/16 :goto_0

    :cond_1
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    .line 4
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->c:Lc/d/b/a/e/a/r6;

    if-eqz v1, :cond_6

    .line 5
    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/fe0;->c(Ljava/lang/String;Z)V

    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->c:Lc/d/b/a/e/a/r6;

    .line 7
    iget-object v0, v0, Lc/d/b/a/e/a/fe0;->q:Lc/d/b/a/e/a/m92;

    invoke-interface {v0}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/a7;

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/r6;->A0(Lc/d/b/a/e/a/a7;)V

    goto :goto_0

    :cond_2
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    iget-object v4, v0, Lc/d/b/a/e/a/fe0;->j:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v4}, Lc/d/b/a/e/a/ke0;->h()Ljava/lang/String;

    move-result-object v4

    .line 8
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->f:Lb/f/h;

    const/4 v5, 0x0

    .line 9
    invoke-virtual {v1, v4, v5}, Lb/f/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 10
    check-cast v1, Lc/d/b/a/e/a/l6;

    if-eqz v1, :cond_6

    .line 11
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->j:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ke0;->i()Lc/d/b/a/e/a/ir;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/fe0;->c(Ljava/lang/String;Z)V

    :cond_3
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    iget-object v2, v0, Lc/d/b/a/e/a/fe0;->j:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v2}, Lc/d/b/a/e/a/ke0;->h()Ljava/lang/String;

    move-result-object v2

    .line 12
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->f:Lb/f/h;

    .line 13
    invoke-virtual {v1, v2, v5}, Lb/f/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 14
    check-cast v1, Lc/d/b/a/e/a/l6;

    .line 15
    iget-object v0, v0, Lc/d/b/a/e/a/fe0;->s:Lc/d/b/a/e/a/m92;

    invoke-interface {v0}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/z5;

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/l6;->V1(Lc/d/b/a/e/a/z5;)V

    goto :goto_0

    :cond_4
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    .line 16
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->b:Lc/d/b/a/e/a/d6;

    if-eqz v1, :cond_6

    .line 17
    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/fe0;->c(Ljava/lang/String;Z)V

    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    .line 18
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->b:Lc/d/b/a/e/a/d6;

    .line 19
    iget-object v0, v0, Lc/d/b/a/e/a/fe0;->p:Lc/d/b/a/e/a/m92;

    invoke-interface {v0}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/u5;

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/d6;->h1(Lc/d/b/a/e/a/u5;)V

    goto :goto_0

    :cond_5
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    .line 20
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->a:Lc/d/b/a/e/a/f6;

    if-eqz v1, :cond_6

    .line 21
    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/fe0;->c(Ljava/lang/String;Z)V

    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->n:Lc/d/b/a/e/a/ue0;

    .line 22
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->a:Lc/d/b/a/e/a/f6;

    .line 23
    iget-object v0, v0, Lc/d/b/a/e/a/fe0;->o:Lc/d/b/a/e/a/m92;

    invoke-interface {v0}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/w5;

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/f6;->X2(Lc/d/b/a/e/a/w5;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "RemoteException when notifyAdLoad is called"

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_6
    :goto_0
    return-void
.end method
