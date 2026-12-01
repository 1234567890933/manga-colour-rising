.class public final Lc/d/b/a/e/a/pa;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ha;
.implements Lc/d/b/a/e/a/ga;


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;)V
    .locals 15

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->d:Lc/d/b/a/e/a/ur;

    .line 2
    invoke-static {}, Lc/d/b/a/e/a/ws;->b()Lc/d/b/a/e/a/ws;

    move-result-object v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    .line 3
    new-instance v12, Lc/d/b/a/e/a/yn2;

    invoke-direct {v12}, Lc/d/b/a/e/a/yn2;-><init>()V

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-string v3, ""

    move-object/from16 v1, p1

    move-object/from16 v8, p2

    .line 4
    invoke-static/range {v1 .. v14}, Lc/d/b/a/e/a/ur;->a(Landroid/content/Context;Lc/d/b/a/e/a/ws;Ljava/lang/String;ZZLc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/j3;Lc/d/b/a/a/v/n;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v0

    move-object v1, p0

    iput-object v0, v1, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v0

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Landroid/view/View;->setWillNotDraw(Z)V

    return-void
.end method

.method public static final a(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 2
    invoke-static {}, Lc/d/b/a/e/a/im;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    return-void

    :cond_0
    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method


# virtual methods
.method public final K(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lb/v/c;->M0(Lc/d/b/a/e/a/ga;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final M0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ob;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    new-instance v1, Lc/d/b/a/e/a/oa;

    invoke-direct {v1, p0, p2}, Lc/d/b/a/e/a/oa;-><init>(Lc/d/b/a/e/a/pa;Lc/d/b/a/e/a/f8;)V

    invoke-interface {v0, p1, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-virtual {v0, p2}, Lc/d/b/a/a/v/b/g1;->C(Ljava/util/Map;)Lorg/json/JSONObject;

    move-result-object p2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    invoke-static {p0, p1, p2}, Lb/v/c;->Y0(Lc/d/b/a/e/a/ga;Ljava/lang/String;Lorg/json/JSONObject;)V

    goto :goto_0

    :catch_0
    const-string p1, "Could not convert parameters to JSON."

    .line 4
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final g(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ia;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/ia;-><init>(Lc/d/b/a/e/a/pa;Ljava/lang/String;)V

    invoke-static {v0}, Lc/d/b/a/e/a/pa;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final h()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->f0()Z

    move-result v0

    return v0
.end method

.method public final h0(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lb/v/c;->Y0(Lc/d/b/a/e/a/ga;Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method

.method public final i()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->destroy()V

    return-void
.end method

.method public final j()Lc/d/b/a/e/a/pb;
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/pb;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/pb;-><init>(Lc/d/b/a/e/a/ob;)V

    return-object v0
.end method

.method public final t(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    .line 2
    invoke-static {p0, p1, p2}, Lb/v/c;->M0(Lc/d/b/a/e/a/ga;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final x0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ob;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    new-instance v1, Lc/d/b/a/e/a/ma;

    invoke-direct {v1, p2}, Lc/d/b/a/e/a/ma;-><init>(Lc/d/b/a/e/a/f8;)V

    invoke-interface {v0, p1, v1}, Lc/d/b/a/e/a/ir;->m0(Ljava/lang/String;Lc/d/b/a/e/a/ma;)V

    return-void
.end method
