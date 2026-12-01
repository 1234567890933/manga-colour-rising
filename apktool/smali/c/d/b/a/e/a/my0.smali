.class public abstract Lc/d/b/a/e/a/my0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AdT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hv0<",
        "TAdT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z
    .locals 1

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    const-string p2, "pubid"

    const-string v0, ""

    invoke-virtual {p1, p2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "TAdT;>;"
        }
    .end annotation

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    iget-object v2, v1, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    const-string v3, "pubid"

    const-string v4, ""

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, v0, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v3, v3, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    new-instance v4, Lc/d/b/a/e/a/lg1;

    invoke-direct {v4}, Lc/d/b/a/e/a/lg1;-><init>()V

    .line 1
    iget-object v5, v4, Lc/d/b/a/e/a/lg1;->o:Lc/d/b/a/e/a/cg1;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->o:Lc/d/b/a/e/a/dg1;

    iget v6, v6, Lc/d/b/a/e/a/dg1;->a:I

    .line 2
    iput v6, v5, Lc/d/b/a/e/a/cg1;->a:I

    .line 3
    iget-object v5, v3, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iput-object v5, v4, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->q:Lc/d/b/a/e/a/c0;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->r:Lc/d/b/a/e/a/c0;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->a:Lc/d/b/a/e/a/d2;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->d:Lc/d/b/a/e/a/d2;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->g:Ljava/util/ArrayList;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->f:Ljava/util/ArrayList;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->h:Ljava/util/ArrayList;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->g:Ljava/util/ArrayList;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->i:Lc/d/b/a/e/a/b5;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->h:Lc/d/b/a/e/a/b5;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->j:Lc/d/b/a/e/a/os2;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->i:Lc/d/b/a/e/a/os2;

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->l:Lc/d/b/a/a/t/a;

    .line 4
    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->j:Lc/d/b/a/a/t/a;

    if-eqz v6, :cond_0

    .line 5
    iget-boolean v6, v6, Lc/d/b/a/a/t/a;->b:Z

    .line 6
    iput-boolean v6, v4, Lc/d/b/a/e/a/lg1;->e:Z

    .line 7
    :cond_0
    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->m:Lc/d/b/a/a/t/f;

    .line 8
    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->k:Lc/d/b/a/a/t/f;

    if-eqz v6, :cond_1

    .line 9
    iget-boolean v7, v6, Lc/d/b/a/a/t/f;->b:Z

    .line 10
    iput-boolean v7, v4, Lc/d/b/a/e/a/lg1;->e:Z

    .line 11
    iget-object v6, v6, Lc/d/b/a/a/t/f;->c:Lc/d/b/a/e/a/y;

    .line 12
    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->l:Lc/d/b/a/e/a/y;

    .line 13
    :cond_1
    iget-boolean v6, v3, Lc/d/b/a/e/a/mg1;->p:Z

    iput-boolean v6, v4, Lc/d/b/a/e/a/lg1;->p:Z

    iget-object v6, v3, Lc/d/b/a/e/a/mg1;->c:Lc/d/b/a/e/a/m21;

    iput-object v6, v4, Lc/d/b/a/e/a/lg1;->q:Lc/d/b/a/e/a/m21;

    .line 14
    iput-object v2, v4, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    .line 15
    iget-object v2, v5, Lc/d/b/a/e/a/ds2;->n:Landroid/os/Bundle;

    if-nez v2, :cond_2

    .line 16
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    goto :goto_0

    :cond_2
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    move-object v2, v5

    :goto_0
    const-string v5, "com.google.ads.mediation.admob.AdMobAdapter"

    .line 17
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v6

    if-nez v6, :cond_3

    .line 18
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    move-object v10, v6

    goto :goto_1

    :cond_3
    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7, v6}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    move-object v10, v7

    :goto_1
    const-string v6, "gw"

    const/4 v15, 0x1

    .line 19
    invoke-virtual {v10, v6, v15}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v6, v1, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    const-string v7, "mad_hac"

    const/4 v8, 0x0

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_4

    invoke-virtual {v10, v7, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    iget-object v6, v1, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    const-string v7, "adJson"

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_5

    const-string v7, "_ad"

    invoke-virtual {v10, v7, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    const-string v6, "_noRefresh"

    invoke-virtual {v10, v6, v15}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    iget-object v6, v1, Lc/d/b/a/e/a/wf1;->C:Lorg/json/JSONObject;

    invoke-virtual {v6}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v6

    :cond_6
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iget-object v9, v1, Lc/d/b/a/e/a/wf1;->C:Lorg/json/JSONObject;

    invoke-virtual {v9, v7, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v7, :cond_6

    invoke-virtual {v10, v7, v9}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_7
    invoke-virtual {v2, v5, v10}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    new-instance v5, Lc/d/b/a/e/a/ds2;

    move-object v6, v5

    iget-object v3, v3, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget v7, v3, Lc/d/b/a/e/a/ds2;->b:I

    iget-wide v8, v3, Lc/d/b/a/e/a/ds2;->c:J

    iget v11, v3, Lc/d/b/a/e/a/ds2;->e:I

    iget-object v12, v3, Lc/d/b/a/e/a/ds2;->f:Ljava/util/List;

    iget-boolean v13, v3, Lc/d/b/a/e/a/ds2;->g:Z

    iget v14, v3, Lc/d/b/a/e/a/ds2;->h:I

    iget-boolean v15, v3, Lc/d/b/a/e/a/ds2;->i:Z

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->j:Ljava/lang/String;

    move-object/from16 v16, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->k:Lc/d/b/a/e/a/a2;

    move-object/from16 v17, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->l:Landroid/location/Location;

    move-object/from16 v18, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->m:Ljava/lang/String;

    move-object/from16 v19, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->o:Landroid/os/Bundle;

    move-object/from16 v21, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->p:Ljava/util/List;

    move-object/from16 v22, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->q:Ljava/lang/String;

    move-object/from16 v23, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->r:Ljava/lang/String;

    move-object/from16 v24, v1

    iget-boolean v1, v3, Lc/d/b/a/e/a/ds2;->s:Z

    move/from16 v25, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->t:Lc/d/b/a/e/a/vr2;

    move-object/from16 v26, v1

    iget v1, v3, Lc/d/b/a/e/a/ds2;->u:I

    move/from16 v27, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->v:Ljava/lang/String;

    move-object/from16 v28, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->w:Ljava/util/List;

    move-object/from16 v29, v1

    iget v1, v3, Lc/d/b/a/e/a/ds2;->x:I

    move/from16 v30, v1

    move-object/from16 v20, v2

    invoke-direct/range {v6 .. v30}, Lc/d/b/a/e/a/ds2;-><init>(IJLandroid/os/Bundle;ILjava/util/List;ZIZLjava/lang/String;Lc/d/b/a/e/a/a2;Landroid/location/Location;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/e/a/vr2;ILjava/lang/String;Ljava/util/List;I)V

    .line 20
    iput-object v5, v4, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    .line 21
    invoke-virtual {v4}, Lc/d/b/a/e/a/lg1;->a()Lc/d/b/a/e/a/mg1;

    move-result-object v1

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iget-object v3, v0, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v3, v3, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    new-instance v5, Ljava/util/ArrayList;

    iget-object v6, v3, Lc/d/b/a/e/a/zf1;->a:Ljava/util/List;

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v6, "nofill_urls"

    invoke-virtual {v4, v6, v5}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    iget v5, v3, Lc/d/b/a/e/a/zf1;->c:I

    const-string v6, "refresh_interval"

    invoke-virtual {v4, v6, v5}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v3, v3, Lc/d/b/a/e/a/zf1;->b:Ljava/lang/String;

    const-string v5, "gws_query_id"

    invoke-virtual {v4, v5, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "parent_common_config"

    invoke-virtual {v2, v3, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    iget-object v0, v0, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v0, v0, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    const-string v4, "initial_ad_unit_id"

    invoke-virtual {v3, v4, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v0, p2

    iget-object v4, v0, Lc/d/b/a/e/a/wf1;->v:Ljava/lang/String;

    const-string v5, "allocation_id"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v5, v0, Lc/d/b/a/e/a/wf1;->c:Ljava/util/List;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v5, "click_urls"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v5, v0, Lc/d/b/a/e/a/wf1;->d:Ljava/util/List;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v5, "imp_urls"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v5, v0, Lc/d/b/a/e/a/wf1;->o:Ljava/util/List;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v5, "manual_tracking_urls"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v5, v0, Lc/d/b/a/e/a/wf1;->m:Ljava/util/List;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v5, "fill_urls"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v5, v0, Lc/d/b/a/e/a/wf1;->g:Ljava/util/List;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v5, "video_start_urls"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v5, v0, Lc/d/b/a/e/a/wf1;->h:Ljava/util/List;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v5, "video_reward_urls"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v5, v0, Lc/d/b/a/e/a/wf1;->i:Ljava/util/List;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v5, "video_complete_urls"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    iget-object v4, v0, Lc/d/b/a/e/a/wf1;->j:Ljava/lang/String;

    const-string v5, "transaction_id"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v4, v0, Lc/d/b/a/e/a/wf1;->k:Ljava/lang/String;

    const-string v5, "valid_from_timestamp"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean v4, v0, Lc/d/b/a/e/a/wf1;->K:Z

    const-string v5, "is_closable_area_disabled"

    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    iget-object v4, v0, Lc/d/b/a/e/a/wf1;->l:Lc/d/b/a/e/a/wi;

    if-eqz v4, :cond_8

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    iget-object v5, v0, Lc/d/b/a/e/a/wf1;->l:Lc/d/b/a/e/a/wi;

    iget v5, v5, Lc/d/b/a/e/a/wi;->c:I

    const-string v6, "rb_amount"

    invoke-virtual {v4, v6, v5}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->l:Lc/d/b/a/e/a/wi;

    iget-object v0, v0, Lc/d/b/a/e/a/wi;->b:Ljava/lang/String;

    const-string v5, "rb_type"

    invoke-virtual {v4, v5, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v0, v0, [Landroid/os/Bundle;

    const/4 v5, 0x0

    aput-object v4, v0, v5

    const-string v4, "rewards"

    invoke-virtual {v3, v4, v0}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    :cond_8
    const-string v0, "parent_ad_config"

    invoke-virtual {v2, v0, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    move-object/from16 v0, p0

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/my0;->c(Lc/d/b/a/e/a/mg1;Landroid/os/Bundle;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    return-object v1
.end method

.method public abstract c(Lc/d/b/a/e/a/mg1;Landroid/os/Bundle;)Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/mg1;",
            "Landroid/os/Bundle;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "TAdT;>;"
        }
    .end annotation
.end method
