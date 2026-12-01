.class public final Lc/d/b/a/e/a/eu0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Landroid/os/Bundle;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lc/d/b/a/e/a/fu0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fu0;Z)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/eu0;->b:Lc/d/b/a/e/a/fu0;

    iput-boolean p2, p0, Lc/d/b/a/e/a/eu0;->a:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    const-string p1, "Failed to get signals bundle"

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 9

    check-cast p1, Landroid/os/Bundle;

    iget-object v0, p0, Lc/d/b/a/e/a/eu0;->b:Lc/d/b/a/e/a/fu0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/fu0;->f:Lc/d/b/a/a/v/b/v0;

    .line 2
    invoke-interface {v0}, Lc/d/b/a/a/v/b/v0;->C()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const-string v0, "ad_types"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/util/List;

    if-eqz v1, :cond_1

    check-cast v0, Ljava/util/List;

    goto :goto_0

    :cond_1
    instance-of v1, v0, [Ljava/lang/String;

    if-eqz v1, :cond_4

    check-cast v0, [Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :goto_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    goto :goto_2

    :cond_4
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    :goto_2
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, -0x1

    const/4 v3, 0x1

    const/4 v5, 0x0

    if-eqz v1, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_0

    goto :goto_4

    :sswitch_0
    const-string v3, "interstitial"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_4

    :cond_5
    const/4 v2, 0x3

    goto :goto_4

    :sswitch_1
    const-string v3, "rewarded"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    const/4 v2, 0x2

    goto :goto_4

    :sswitch_2
    const-string v5, "native"

    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto :goto_4

    :cond_7
    move v2, v3

    goto :goto_4

    :sswitch_3
    const-string v3, "banner"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_4

    :cond_8
    move v2, v5

    :goto_4
    packed-switch v2, :pswitch_data_0

    sget-object v1, Lc/d/b/a/e/a/uo2;->c:Lc/d/b/a/e/a/uo2;

    goto :goto_5

    :pswitch_0
    sget-object v1, Lc/d/b/a/e/a/uo2;->e:Lc/d/b/a/e/a/uo2;

    goto :goto_5

    :pswitch_1
    sget-object v1, Lc/d/b/a/e/a/uo2;->l:Lc/d/b/a/e/a/uo2;

    goto :goto_5

    :pswitch_2
    sget-object v1, Lc/d/b/a/e/a/uo2;->h:Lc/d/b/a/e/a/uo2;

    goto :goto_5

    :pswitch_3
    sget-object v1, Lc/d/b/a/e/a/uo2;->d:Lc/d/b/a/e/a/uo2;

    :goto_5
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_9
    const-string v0, "device"

    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_a

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    :cond_a
    const-string v1, "network"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_b

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    :cond_b
    const-string v1, "active_network_state"

    .line 4
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    sget-object v1, Lc/d/b/a/e/a/fu0;->h:Landroid/util/SparseArray;

    sget-object v6, Lc/d/b/a/e/a/hq2;->c:Lc/d/b/a/e/a/hq2;

    invoke-virtual {v1, v0, v6}, Landroid/util/SparseArray;->get(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lc/d/b/a/e/a/hq2;

    .line 5
    iget-object v0, p0, Lc/d/b/a/e/a/eu0;->b:Lc/d/b/a/e/a/fu0;

    .line 6
    invoke-static {}, Lc/d/b/a/e/a/zp2;->z()Lc/d/b/a/e/a/up2;

    move-result-object v1

    const/4 v7, -0x2

    const-string v8, "cnt"

    invoke-virtual {p1, v8, v7}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v7

    const-string v8, "gnt"

    invoke-virtual {p1, v8, v5}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result p1

    if-ne v7, v2, :cond_c

    sget-object p1, Lc/d/b/a/e/a/kp2;->d:Lc/d/b/a/e/a/kp2;

    iput-object p1, v0, Lc/d/b/a/e/a/fu0;->g:Lc/d/b/a/e/a/kp2;

    goto :goto_8

    :cond_c
    sget-object v2, Lc/d/b/a/e/a/kp2;->c:Lc/d/b/a/e/a/kp2;

    iput-object v2, v0, Lc/d/b/a/e/a/fu0;->g:Lc/d/b/a/e/a/kp2;

    if-eqz v7, :cond_e

    if-eq v7, v3, :cond_d

    sget-object v0, Lc/d/b/a/e/a/yp2;->c:Lc/d/b/a/e/a/yp2;

    goto :goto_6

    :cond_d
    sget-object v0, Lc/d/b/a/e/a/yp2;->e:Lc/d/b/a/e/a/yp2;

    goto :goto_6

    :cond_e
    sget-object v0, Lc/d/b/a/e/a/yp2;->d:Lc/d/b/a/e/a/yp2;

    :goto_6
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/up2;->l(Lc/d/b/a/e/a/yp2;)Lc/d/b/a/e/a/up2;

    packed-switch p1, :pswitch_data_1

    sget-object p1, Lc/d/b/a/e/a/wp2;->c:Lc/d/b/a/e/a/wp2;

    goto :goto_7

    :pswitch_4
    sget-object p1, Lc/d/b/a/e/a/wp2;->f:Lc/d/b/a/e/a/wp2;

    goto :goto_7

    :pswitch_5
    sget-object p1, Lc/d/b/a/e/a/wp2;->e:Lc/d/b/a/e/a/wp2;

    goto :goto_7

    :pswitch_6
    sget-object p1, Lc/d/b/a/e/a/wp2;->d:Lc/d/b/a/e/a/wp2;

    .line 7
    :goto_7
    iget-boolean v0, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_f

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_f
    iget-object v0, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/zp2;

    invoke-static {v0, p1}, Lc/d/b/a/e/a/zp2;->D(Lc/d/b/a/e/a/zp2;Lc/d/b/a/e/a/wp2;)V

    .line 8
    :goto_8
    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Lc/d/b/a/e/a/zp2;

    .line 9
    iget-object p1, p0, Lc/d/b/a/e/a/eu0;->b:Lc/d/b/a/e/a/fu0;

    .line 10
    iget-object p1, p1, Lc/d/b/a/e/a/fu0;->e:Lc/d/b/a/e/a/ut0;

    .line 11
    new-instance v0, Lc/d/b/a/e/a/du0;

    iget-boolean v3, p0, Lc/d/b/a/e/a/eu0;->a:Z

    move-object v1, v0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/du0;-><init>(Lc/d/b/a/e/a/eu0;ZLjava/util/ArrayList;Lc/d/b/a/e/a/zp2;Lc/d/b/a/e/a/hq2;)V

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/ut0;->a(Lc/d/b/a/e/a/gj1;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x533a80d4 -> :sswitch_3
        -0x3ebdafe9 -> :sswitch_2
        -0xe47b3f2 -> :sswitch_1
        0x240b672c -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_5
        :pswitch_6
        :pswitch_5
    .end packed-switch
.end method
