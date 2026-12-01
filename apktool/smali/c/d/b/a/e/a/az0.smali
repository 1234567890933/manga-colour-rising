.class public final Lc/d/b/a/e/a/az0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AdT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/is1<",
        "Lc/d/b/a/e/a/hg1;",
        "TAdT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/bk1;

.field public final b:Lc/d/b/a/e/a/t40;

.field public final c:Lc/d/b/a/e/a/bl1;

.field public final d:Lc/d/b/a/e/a/el1;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Ljava/util/concurrent/ScheduledExecutorService;

.field public final g:Lc/d/b/a/e/a/a10;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/a10<",
            "TAdT;>;"
        }
    .end annotation
.end field

.field public final h:Lc/d/b/a/e/a/uy0;

.field public final i:Lc/d/b/a/e/a/mv0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/uy0;Lc/d/b/a/e/a/t40;Lc/d/b/a/e/a/bl1;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/a10;Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;Lc/d/b/a/e/a/mv0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/bk1;",
            "Lc/d/b/a/e/a/uy0;",
            "Lc/d/b/a/e/a/t40;",
            "Lc/d/b/a/e/a/bl1;",
            "Lc/d/b/a/e/a/el1;",
            "Lc/d/b/a/e/a/a10<",
            "TAdT;>;",
            "Ljava/util/concurrent/Executor;",
            "Ljava/util/concurrent/ScheduledExecutorService;",
            "Lc/d/b/a/e/a/mv0;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/az0;->a:Lc/d/b/a/e/a/bk1;

    iput-object p2, p0, Lc/d/b/a/e/a/az0;->h:Lc/d/b/a/e/a/uy0;

    iput-object p3, p0, Lc/d/b/a/e/a/az0;->b:Lc/d/b/a/e/a/t40;

    iput-object p4, p0, Lc/d/b/a/e/a/az0;->c:Lc/d/b/a/e/a/bl1;

    iput-object p5, p0, Lc/d/b/a/e/a/az0;->d:Lc/d/b/a/e/a/el1;

    iput-object p6, p0, Lc/d/b/a/e/a/az0;->g:Lc/d/b/a/e/a/a10;

    iput-object p7, p0, Lc/d/b/a/e/a/az0;->e:Ljava/util/concurrent/Executor;

    iput-object p8, p0, Lc/d/b/a/e/a/az0;->f:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p9, p0, Lc/d/b/a/e/a/az0;->i:Lc/d/b/a/e/a/mv0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lc/d/b/a/e/a/hg1;

    iget-object v2, v1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v2, v2, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget v2, v2, Lc/d/b/a/e/a/zf1;->e:I

    const/16 v3, 0xc8

    const/16 v4, 0x12c

    if-eqz v2, :cond_2

    if-lt v2, v3, :cond_0

    if-ge v2, v4, :cond_0

    sget-object v2, Lc/d/b/a/e/a/w2;->c3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v5, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "No fill."

    goto :goto_0

    :cond_0
    if-lt v2, v4, :cond_1

    const/16 v5, 0x190

    if-ge v2, v5, :cond_1

    const-string v2, "No location header to follow redirect or too many redirects."

    goto :goto_0

    :cond_1
    const/16 v5, 0x2e

    const-string v6, "Received error HTTP response code: "

    invoke-static {v5, v6, v2}, Lc/a/a/a/a;->o(ILjava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_2
    const-string v2, "No ad config."

    :goto_0
    iget-object v5, v1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v5, v5, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-object v5, v5, Lc/d/b/a/e/a/zf1;->h:Lc/d/b/a/e/a/yf1;

    if-eqz v5, :cond_3

    .line 3
    iget-object v2, v5, Lc/d/b/a/e/a/yf1;->a:Ljava/lang/String;

    .line 4
    :cond_3
    sget-object v5, Lc/d/b/a/e/a/w2;->N4:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v6, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v7, v6, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v7, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    const/4 v7, 0x3

    if-eqz v5, :cond_5

    iget-object v5, v1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v5, v5, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget v5, v5, Lc/d/b/a/e/a/zf1;->e:I

    if-eqz v5, :cond_5

    if-lt v5, v3, :cond_4

    if-lt v5, v4, :cond_5

    :cond_4
    new-instance v1, Lc/d/b/a/e/a/yy0;

    invoke-direct {v1, v7, v2}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    .line 7
    new-instance v2, Lc/d/b/a/e/a/xs1;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    goto/16 :goto_5

    .line 8
    :cond_5
    iget-object v3, v0, Lc/d/b/a/e/a/az0;->a:Lc/d/b/a/e/a/bk1;

    sget-object v4, Lc/d/b/a/e/a/vj1;->n:Lc/d/b/a/e/a/vj1;

    new-instance v5, Lc/d/b/a/e/a/yy0;

    invoke-direct {v5, v7, v2}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    .line 9
    new-instance v2, Lc/d/b/a/e/a/xs1;

    invoke-direct {v2, v5}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    .line 10
    invoke-static {v2, v4, v3}, Lc/d/b/a/e/a/wh1;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Object;Lc/d/b/a/e/a/tj1;)Lc/d/b/a/e/a/sj1;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v2

    iget-object v3, v0, Lc/d/b/a/e/a/az0;->b:Lc/d/b/a/e/a/t40;

    new-instance v4, Lc/d/b/a/e/a/vw;

    iget-object v5, v0, Lc/d/b/a/e/a/az0;->d:Lc/d/b/a/e/a/el1;

    iget-object v7, v0, Lc/d/b/a/e/a/az0;->c:Lc/d/b/a/e/a/bl1;

    invoke-direct {v4, v1, v5, v7}, Lc/d/b/a/e/a/vw;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/bl1;)V

    iget-object v5, v0, Lc/d/b/a/e/a/az0;->e:Ljava/util/concurrent/Executor;

    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    sget-object v3, Lc/d/b/a/e/a/w2;->O4:Lc/d/b/a/e/a/o2;

    .line 11
    iget-object v4, v6, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 12
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_a

    iget-object v3, v1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v3, v3, Lc/d/b/a/e/a/gg1;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/wf1;

    iget-object v5, v0, Lc/d/b/a/e/a/az0;->i:Lc/d/b/a/e/a/mv0;

    .line 13
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v6, v4, Lc/d/b/a/e/a/wf1;->v:Ljava/lang/String;

    iget-object v7, v5, Lc/d/b/a/e/a/mv0;->b:Ljava/util/Map;

    invoke-interface {v7, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    goto :goto_3

    :cond_6
    new-instance v13, Landroid/os/Bundle;

    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    iget-object v7, v4, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {v7}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v7

    :catch_0
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    :try_start_0
    iget-object v9, v4, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {v9, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v13, v8, v9}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :cond_7
    new-instance v7, Lc/d/b/a/e/a/ms2;

    iget-object v9, v4, Lc/d/b/a/e/a/wf1;->D:Ljava/lang/String;

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    move-object v8, v7

    invoke-direct/range {v8 .. v13}, Lc/d/b/a/e/a/ms2;-><init>(Ljava/lang/String;JLc/d/b/a/e/a/xr2;Landroid/os/Bundle;)V

    iget-object v8, v5, Lc/d/b/a/e/a/mv0;->a:Ljava/util/List;

    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v5, v5, Lc/d/b/a/e/a/mv0;->b:Ljava/util/Map;

    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    :goto_3
    iget-object v5, v4, Lc/d/b/a/e/a/wf1;->a:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_8
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    iget-object v7, v0, Lc/d/b/a/e/a/az0;->g:Lc/d/b/a/e/a/a10;

    iget v8, v4, Lc/d/b/a/e/a/wf1;->b:I

    invoke-interface {v7, v8, v6}, Lc/d/b/a/e/a/a10;->a(ILjava/lang/String;)Lc/d/b/a/e/a/hv0;

    move-result-object v6

    if-eqz v6, :cond_8

    invoke-interface {v6, v1, v4}, Lc/d/b/a/e/a/hv0;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z

    move-result v6

    if-eqz v6, :cond_8

    goto :goto_1

    :cond_9
    iget-object v5, v0, Lc/d/b/a/e/a/az0;->i:Lc/d/b/a/e/a/mv0;

    const-wide/16 v6, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    invoke-static {v8, v9, v9}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v8

    invoke-virtual {v5, v4, v6, v7, v8}, Lc/d/b/a/e/a/mv0;->a(Lc/d/b/a/e/a/wf1;JLc/d/b/a/e/a/xr2;)V

    goto/16 :goto_1

    :cond_a
    iget-object v3, v1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v3, v3, Lc/d/b/a/e/a/gg1;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v4, 0x0

    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc/d/b/a/e/a/wf1;

    iget-object v6, v5, Lc/d/b/a/e/a/wf1;->a:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_b
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iget-object v8, v0, Lc/d/b/a/e/a/az0;->g:Lc/d/b/a/e/a/a10;

    iget v9, v5, Lc/d/b/a/e/a/wf1;->b:I

    invoke-interface {v8, v9, v7}, Lc/d/b/a/e/a/a10;->a(ILjava/lang/String;)Lc/d/b/a/e/a/hv0;

    move-result-object v8

    if-eqz v8, :cond_b

    invoke-interface {v8, v1, v5}, Lc/d/b/a/e/a/hv0;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z

    move-result v9

    if-eqz v9, :cond_b

    iget-object v6, v0, Lc/d/b/a/e/a/az0;->a:Lc/d/b/a/e/a/bk1;

    sget-object v9, Lc/d/b/a/e/a/vj1;->o:Lc/d/b/a/e/a/vj1;

    invoke-virtual {v6, v9, v2}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object v2

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    new-instance v9, Ljava/lang/StringBuilder;

    add-int/lit8 v6, v6, 0x1a

    invoke-direct {v9, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v6, "render-config-"

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "-"

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    .line 15
    iget-object v11, v2, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    iget-object v12, v2, Lc/d/b/a/e/a/sj1;->a:Ljava/lang/Object;

    iget-object v14, v2, Lc/d/b/a/e/a/sj1;->c:Lc/d/b/a/e/a/ct1;

    iget-object v15, v2, Lc/d/b/a/e/a/sj1;->d:Ljava/util/List;

    iget-object v2, v2, Lc/d/b/a/e/a/sj1;->e:Lc/d/b/a/e/a/ct1;

    .line 16
    new-instance v6, Lc/d/b/a/e/a/zy0;

    invoke-direct {v6, v0, v1, v5, v8}, Lc/d/b/a/e/a/zy0;-><init>(Lc/d/b/a/e/a/az0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/hv0;)V

    const-class v5, Ljava/lang/Throwable;

    .line 17
    new-instance v7, Lc/d/b/a/e/a/sj1;

    .line 18
    iget-object v8, v11, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 19
    invoke-static {v2, v5, v6, v8}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v16

    move-object v10, v7

    invoke-direct/range {v10 .. v16}, Lc/d/b/a/e/a/sj1;-><init>(Lc/d/b/a/e/a/tj1;Ljava/lang/Object;Ljava/lang/String;Lc/d/b/a/e/a/ct1;Ljava/util/List;Lc/d/b/a/e/a/ct1;)V

    .line 20
    invoke-virtual {v7}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v2

    :cond_c
    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_d
    :goto_5
    return-object v2
.end method
