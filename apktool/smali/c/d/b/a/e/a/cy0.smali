.class public final Lc/d/b/a/e/a/cy0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/vx0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/vx0<",
        "Lc/d/b/a/e/a/fe0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/zc0;

.field public final b:Lc/d/b/a/e/a/dt1;

.field public final c:Lc/d/b/a/e/a/xg0;

.field public final d:Lc/d/b/a/e/a/ah1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ah1<",
            "Lc/d/b/a/e/a/ej0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/zc0;Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/xg0;Lc/d/b/a/e/a/ah1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/zc0;",
            "Lc/d/b/a/e/a/dt1;",
            "Lc/d/b/a/e/a/xg0;",
            "Lc/d/b/a/e/a/ah1<",
            "Lc/d/b/a/e/a/ej0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cy0;->a:Lc/d/b/a/e/a/zc0;

    iput-object p2, p0, Lc/d/b/a/e/a/cy0;->b:Lc/d/b/a/e/a/dt1;

    iput-object p3, p0, Lc/d/b/a/e/a/cy0;->c:Lc/d/b/a/e/a/xg0;

    iput-object p4, p0, Lc/d/b/a/e/a/cy0;->d:Lc/d/b/a/e/a/ah1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z
    .locals 0

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lc/d/b/a/e/a/bg1;->c:Lorg/json/JSONObject;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/fe0;",
            ">;>;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/cy0;->d:Lc/d/b/a/e/a/ah1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ah1;->b()Lc/d/b/a/e/a/ct1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/xx0;

    invoke-direct {v1, p0, p2}, Lc/d/b/a/e/a/xx0;-><init>(Lc/d/b/a/e/a/cy0;Lc/d/b/a/e/a/wf1;)V

    iget-object v2, p0, Lc/d/b/a/e/a/cy0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/yx0;

    invoke-direct {v1, p0, p1, p2}, Lc/d/b/a/e/a/yx0;-><init>(Lc/d/b/a/e/a/cy0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V

    iget-object p1, p0, Lc/d/b/a/e/a/cy0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lorg/json/JSONObject;)Lc/d/b/a/e/a/ct1;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            "Lorg/json/JSONObject;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/fe0;",
            ">;"
        }
    .end annotation

    move-object/from16 v7, p0

    move-object/from16 v6, p3

    iget-object v0, v7, Lc/d/b/a/e/a/cy0;->d:Lc/d/b/a/e/a/ah1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ah1;->b()Lc/d/b/a/e/a/ct1;

    move-result-object v3

    iget-object v0, v7, Lc/d/b/a/e/a/cy0;->c:Lc/d/b/a/e/a/xg0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/xg0;->a:Lc/d/b/a/e/a/dt1;

    new-instance v2, Lc/d/b/a/e/a/ug0;

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    invoke-direct {v2, v0, v4, v5, v6}, Lc/d/b/a/e/a/ug0;-><init>(Lc/d/b/a/e/a/xg0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lorg/json/JSONObject;)V

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v10

    iget-object v1, v0, Lc/d/b/a/e/a/xg0;->b:Lc/d/b/a/e/a/hh0;

    .line 2
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "images"

    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v8

    iget-object v9, v1, Lc/d/b/a/e/a/hh0;->h:Lc/d/b/a/e/a/b5;

    iget-boolean v11, v9, Lc/d/b/a/e/a/b5;->c:Z

    iget-boolean v9, v9, Lc/d/b/a/e/a/b5;->e:Z

    invoke-virtual {v1, v8, v11, v9}, Lc/d/b/a/e/a/hh0;->a(Lorg/json/JSONArray;ZZ)Lc/d/b/a/e/a/ct1;

    move-result-object v11

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/xg0;->b:Lc/d/b/a/e/a/hh0;

    .line 4
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v8, "secondary_image"

    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v8

    iget-object v9, v1, Lc/d/b/a/e/a/hh0;->h:Lc/d/b/a/e/a/b5;

    iget-boolean v9, v9, Lc/d/b/a/e/a/b5;->c:Z

    invoke-virtual {v1, v8, v9}, Lc/d/b/a/e/a/hh0;->b(Lorg/json/JSONObject;Z)Lc/d/b/a/e/a/ct1;

    move-result-object v13

    .line 5
    iget-object v1, v0, Lc/d/b/a/e/a/xg0;->b:Lc/d/b/a/e/a/hh0;

    .line 6
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v8, "app_icon"

    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v8

    iget-object v9, v1, Lc/d/b/a/e/a/hh0;->h:Lc/d/b/a/e/a/b5;

    iget-boolean v9, v9, Lc/d/b/a/e/a/b5;->c:Z

    invoke-virtual {v1, v8, v9}, Lc/d/b/a/e/a/hh0;->b(Lorg/json/JSONObject;Z)Lc/d/b/a/e/a/ct1;

    move-result-object v12

    .line 7
    iget-object v1, v0, Lc/d/b/a/e/a/xg0;->b:Lc/d/b/a/e/a/hh0;

    .line 8
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v8, "attribution"

    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v8

    const/4 v15, 0x0

    const/4 v9, 0x0

    const-string v14, "image"

    if-nez v8, :cond_0

    invoke-static {v9}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-virtual {v8, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    invoke-virtual {v8, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    if-nez v2, :cond_1

    if-eqz v9, :cond_1

    new-instance v2, Lorg/json/JSONArray;

    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v2, v9}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    :cond_1
    const/4 v9, 0x1

    invoke-virtual {v1, v2, v15, v9}, Lc/d/b/a/e/a/hh0;->a(Lorg/json/JSONArray;ZZ)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    new-instance v9, Lc/d/b/a/e/a/bh0;

    invoke-direct {v9, v1, v8}, Lc/d/b/a/e/a/bh0;-><init>(Lc/d/b/a/e/a/hh0;Lorg/json/JSONObject;)V

    iget-object v1, v1, Lc/d/b/a/e/a/hh0;->g:Ljava/util/concurrent/Executor;

    invoke-static {v2, v9, v1}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    const-string v2, "require"

    invoke-virtual {v8, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v2

    invoke-static {v2, v1}, Lc/d/b/a/e/a/hh0;->d(ZLc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    .line 9
    :goto_0
    iget-object v2, v0, Lc/d/b/a/e/a/xg0;->b:Lc/d/b/a/e/a/hh0;

    .line 10
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v8, "html_containers"

    const-string v9, "instream"

    filled-new-array {v8, v9}, [Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v8}, Lc/d/b/a/a/v/b/h0;->h(Lorg/json/JSONObject;[Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v8

    if-nez v8, :cond_4

    const-string v8, "video"

    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v8

    if-nez v8, :cond_2

    goto :goto_1

    :cond_2
    const-string v9, "vast_xml"

    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_3

    const-string v2, "Required field \'vast_xml\' is missing"

    invoke-static {v2}, Lb/v/c;->t1(Ljava/lang/String;)V

    :goto_1
    const/4 v9, 0x0

    invoke-static {v9}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    goto :goto_2

    :cond_3
    const/4 v9, 0x0

    iget-object v15, v2, Lc/d/b/a/e/a/hh0;->i:Lc/d/b/a/e/a/ai0;

    .line 11
    invoke-static {v15}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v9}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    new-instance v9, Lc/d/b/a/e/a/qh0;

    invoke-direct {v9, v15}, Lc/d/b/a/e/a/qh0;-><init>(Lc/d/b/a/e/a/ai0;)V

    iget-object v5, v15, Lc/d/b/a/e/a/ai0;->b:Ljava/util/concurrent/Executor;

    invoke-static {v4, v9, v5}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    new-instance v5, Lc/d/b/a/e/a/oh0;

    invoke-direct {v5, v15, v8}, Lc/d/b/a/e/a/oh0;-><init>(Lc/d/b/a/e/a/ai0;Lorg/json/JSONObject;)V

    iget-object v8, v15, Lc/d/b/a/e/a/ai0;->b:Ljava/util/concurrent/Executor;

    invoke-static {v4, v5, v8}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    .line 12
    sget-object v5, Lc/d/b/a/e/a/w2;->M1:Lc/d/b/a/e/a/o2;

    .line 13
    sget-object v8, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v8, v8, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 14
    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    int-to-long v8, v5

    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v2, v2, Lc/d/b/a/e/a/hh0;->j:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v4, v8, v9, v5, v2}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    .line 15
    new-instance v4, Lc/d/b/a/e/a/eh0;

    invoke-direct {v4}, Lc/d/b/a/e/a/eh0;-><init>()V

    const-class v5, Ljava/lang/Exception;

    sget-object v8, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v2, v5, v4, v8}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    goto :goto_2

    .line 16
    :cond_4
    iget-object v2, v2, Lc/d/b/a/e/a/hh0;->i:Lc/d/b/a/e/a/ai0;

    const-string v4, "base_url"

    invoke-virtual {v8, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "html"

    invoke-virtual {v8, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 17
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v8, 0x0

    invoke-static {v8}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v9

    new-instance v8, Lc/d/b/a/e/a/ph0;

    invoke-direct {v8, v2, v4, v5}, Lc/d/b/a/e/a/ph0;-><init>(Lc/d/b/a/e/a/ai0;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v2, Lc/d/b/a/e/a/ai0;->b:Ljava/util/concurrent/Executor;

    invoke-static {v9, v8, v2}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    .line 18
    new-instance v4, Lc/d/b/a/e/a/dh0;

    invoke-direct {v4, v2}, Lc/d/b/a/e/a/dh0;-><init>(Lc/d/b/a/e/a/ct1;)V

    sget-object v5, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v2, v4, v5}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    .line 19
    :goto_2
    iget-object v4, v0, Lc/d/b/a/e/a/xg0;->b:Lc/d/b/a/e/a/hh0;

    const-string v5, "enable_omid"

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_3

    :cond_5
    const-string v5, "omid_settings"

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    if-nez v5, :cond_6

    goto :goto_3

    :cond_6
    const-string v8, "omid_html"

    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_7

    :goto_3
    const/4 v9, 0x0

    invoke-static {v9}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    :goto_4
    move-object/from16 v17, v4

    goto :goto_5

    :cond_7
    const/4 v9, 0x0

    invoke-static {v9}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v8

    new-instance v15, Lc/d/b/a/e/a/ch0;

    invoke-direct {v15, v4, v5}, Lc/d/b/a/e/a/ch0;-><init>(Lc/d/b/a/e/a/hh0;Ljava/lang/String;)V

    sget-object v4, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    invoke-static {v8, v15, v4}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    goto :goto_4

    :goto_5
    iget-object v4, v0, Lc/d/b/a/e/a/xg0;->c:Lc/d/b/a/e/a/mh0;

    .line 20
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "custom_assets"

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    if-nez v5, :cond_8

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v4

    invoke-static {v4}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    goto/16 :goto_b

    :cond_8
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v15

    const/4 v9, 0x0

    :goto_6
    if-ge v9, v15, :cond_d

    invoke-virtual {v5, v9}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v20, v5

    if-nez v6, :cond_9

    goto :goto_7

    :cond_9
    const-string v5, "name"

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_a

    :goto_7
    move/from16 v21, v15

    goto :goto_8

    :cond_a
    move/from16 v21, v15

    const-string v15, "type"

    invoke-virtual {v6, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    const-string v7, "string"

    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_b

    new-instance v7, Lc/d/b/a/e/a/lh0;

    const-string v15, "string_value"

    invoke-virtual {v6, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v7, v5, v6}, Lc/d/b/a/e/a/lh0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_9

    :cond_b
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_c

    iget-object v7, v4, Lc/d/b/a/e/a/mh0;->b:Lc/d/b/a/e/a/hh0;

    .line 21
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v15, "image_value"

    invoke-virtual {v6, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    iget-object v15, v7, Lc/d/b/a/e/a/hh0;->h:Lc/d/b/a/e/a/b5;

    iget-boolean v15, v15, Lc/d/b/a/e/a/b5;->c:Z

    invoke-virtual {v7, v6, v15}, Lc/d/b/a/e/a/hh0;->b(Lorg/json/JSONObject;Z)Lc/d/b/a/e/a/ct1;

    move-result-object v6

    .line 22
    new-instance v7, Lc/d/b/a/e/a/kh0;

    invoke-direct {v7, v5}, Lc/d/b/a/e/a/kh0;-><init>(Ljava/lang/String;)V

    iget-object v5, v4, Lc/d/b/a/e/a/mh0;->a:Ljava/util/concurrent/Executor;

    invoke-static {v6, v7, v5}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v5

    goto :goto_a

    :cond_c
    :goto_8
    const/4 v7, 0x0

    :goto_9
    invoke-static {v7}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v5

    :goto_a
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v7, p0

    move-object/from16 v6, p3

    move-object/from16 v5, v20

    move/from16 v15, v21

    goto :goto_6

    .line 23
    :cond_d
    new-instance v5, Lc/d/b/a/e/a/js1;

    .line 24
    sget-object v6, Lc/d/b/a/e/a/kq1;->c:Lc/d/b/a/e/a/fq1;

    invoke-static {v8}, Lc/d/b/a/e/a/kq1;->s(Ljava/util/Collection;)Lc/d/b/a/e/a/kq1;

    move-result-object v6

    .line 25
    invoke-direct {v5, v6}, Lc/d/b/a/e/a/js1;-><init>(Lc/d/b/a/e/a/hq1;)V

    .line 26
    sget-object v6, Lc/d/b/a/e/a/jh0;->a:Lc/d/b/a/e/a/tp1;

    iget-object v4, v4, Lc/d/b/a/e/a/mh0;->a:Ljava/util/concurrent/Executor;

    invoke-static {v5, v6, v4}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    :goto_b
    const/16 v5, 0x8

    new-array v5, v5, [Lc/d/b/a/e/a/ct1;

    const/4 v6, 0x0

    aput-object v10, v5, v6

    const/4 v7, 0x1

    aput-object v11, v5, v7

    const/4 v15, 0x2

    aput-object v13, v5, v15

    const/4 v8, 0x3

    aput-object v12, v5, v8

    const/4 v8, 0x4

    aput-object v1, v5, v8

    const/4 v8, 0x5

    aput-object v2, v5, v8

    const/4 v8, 0x6

    aput-object v17, v5, v8

    const/4 v8, 0x7

    aput-object v4, v5, v8

    .line 27
    sget-object v8, Lc/d/b/a/e/a/kq1;->c:Lc/d/b/a/e/a/fq1;

    invoke-virtual {v5}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Ljava/lang/Object;

    array-length v8, v5

    invoke-static {v5, v8}, Lc/d/b/a/e/a/wh1;->h0([Ljava/lang/Object;I)[Ljava/lang/Object;

    invoke-static {v5, v8}, Lc/d/b/a/e/a/kq1;->t([Ljava/lang/Object;I)Lc/d/b/a/e/a/kq1;

    move-result-object v5

    .line 28
    new-instance v14, Lc/d/b/a/e/a/vg0;

    move-object v8, v14

    move-object v9, v0

    move/from16 v19, v7

    move-object v7, v14

    move-object v14, v1

    move v1, v15

    move-object/from16 v15, p3

    move-object/from16 v16, v2

    move-object/from16 v18, v4

    invoke-direct/range {v8 .. v18}, Lc/d/b/a/e/a/vg0;-><init>(Lc/d/b/a/e/a/xg0;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lorg/json/JSONObject;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;)V

    iget-object v0, v0, Lc/d/b/a/e/a/xg0;->a:Lc/d/b/a/e/a/dt1;

    .line 29
    new-instance v2, Lc/d/b/a/e/a/ms1;

    invoke-direct {v2, v5, v6, v0, v7}, Lc/d/b/a/e/a/ms1;-><init>(Lc/d/b/a/e/a/hq1;ZLjava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)V

    new-array v0, v1, [Lc/d/b/a/e/a/ct1;

    aput-object v3, v0, v6

    aput-object v2, v0, v19

    .line 30
    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->u([Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ws1;

    move-result-object v7

    new-instance v8, Lc/d/b/a/e/a/by0;

    move-object v0, v8

    move-object/from16 v1, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/by0;-><init>(Lc/d/b/a/e/a/cy0;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lorg/json/JSONObject;)V

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/cy0;->b:Lc/d/b/a/e/a/dt1;

    invoke-virtual {v7, v8, v1}, Lc/d/b/a/e/a/ws1;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    return-object v1
.end method
