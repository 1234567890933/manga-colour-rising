.class public final Lc/d/b/a/e/a/ao0;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Landroid/os/IInterface;


# instance fields
.field public final b:Lc/d/b/a/e/a/co0;

.field public final c:Lc/d/b/a/e/a/yn0;

.field public final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Lc/d/b/a/e/a/vn0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/co0;Lc/d/b/a/e/a/yn0;)V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.h5.client.IH5AdsManager"

    .line 1
    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    iput-object p1, p0, Lc/d/b/a/e/a/ao0;->b:Lc/d/b/a/e/a/co0;

    iput-object p2, p0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    return-void
.end method

.method public static D3(Ljava/util/Map;)Lc/d/b/a/e/a/ds2;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lc/d/b/a/e/a/ds2;"
        }
    .end annotation

    .line 1
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    new-instance v15, Landroid/os/Bundle;

    invoke-direct {v15}, Landroid/os/Bundle;-><init>()V

    new-instance v22, Landroid/os/Bundle;

    invoke-direct/range {v22 .. v22}, Landroid/os/Bundle;-><init>()V

    new-instance v23, Ljava/util/ArrayList;

    invoke-direct/range {v23 .. v23}, Ljava/util/ArrayList;-><init>()V

    new-instance v30, Ljava/util/ArrayList;

    invoke-direct/range {v30 .. v30}, Ljava/util/ArrayList;-><init>()V

    const-string v0, "ad_request"

    move-object/from16 v1, p0

    .line 2
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v7, 0x0

    const/16 v21, -0x1

    const/16 v24, 0x0

    const v25, 0xea60

    if-nez v0, :cond_0

    .line 3
    new-instance v26, Lc/d/b/a/e/a/ds2;

    move-object/from16 v0, v26

    const/16 v1, 0x8

    const-wide/16 v2, -0x1

    const/4 v5, -0x1

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move/from16 v8, v21

    move-object v14, v15

    move-object/from16 v15, v22

    move-object/from16 v16, v23

    move-object/from16 v22, v24

    move-object/from16 v23, v30

    move/from16 v24, v25

    invoke-direct/range {v0 .. v24}, Lc/d/b/a/e/a/ds2;-><init>(IJLandroid/os/Bundle;ILjava/util/List;ZIZLjava/lang/String;Lc/d/b/a/e/a/a2;Landroid/location/Location;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/e/a/vr2;ILjava/lang/String;Ljava/util/List;I)V

    return-object v26

    .line 4
    :cond_0
    invoke-static {v0}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Landroid/util/JsonReader;

    new-instance v2, Ljava/io/StringReader;

    invoke-direct {v2, v0}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v2}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V

    const/4 v0, 0x1

    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {v1}, Landroid/util/JsonReader;->beginObject()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    move/from16 v3, v21

    :cond_1
    :goto_0
    :try_start_1
    invoke-virtual {v1}, Landroid/util/JsonReader;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v1}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v8
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    sparse-switch v8, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v8, "tagForChildDirectedTreatment"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/4 v5, 0x3

    goto :goto_2

    :sswitch_1
    const-string v8, "maxAdContentRating"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/4 v5, 0x5

    goto :goto_2

    :sswitch_2
    const-string v8, "keywords"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    move v5, v0

    goto :goto_2

    :sswitch_3
    const-string v8, "httpTimeoutMillis"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/4 v5, 0x6

    goto :goto_2

    :sswitch_4
    const-string v8, "tagForUnderAgeOfConsent"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/4 v5, 0x4

    goto :goto_2

    :sswitch_5
    const-string v8, "isTestDevice"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/4 v5, 0x2

    goto :goto_2

    :sswitch_6
    const-string v8, "extras"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    move v5, v2

    goto :goto_2

    :cond_2
    :goto_1
    const/4 v5, -0x1

    :goto_2
    packed-switch v5, :pswitch_data_0

    :try_start_2
    invoke-virtual {v1}, Landroid/util/JsonReader;->skipValue()V

    goto :goto_0

    :pswitch_0
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextInt()I

    move-result v25

    goto :goto_0

    :pswitch_1
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    move-result-object v5

    sget-object v8, Lc/d/b/a/a/o;->b:Ljava/util/List;

    invoke-interface {v8, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    move-object/from16 v24, v5

    goto :goto_0

    :pswitch_2
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextBoolean()Z

    move-result v5

    if-eqz v5, :cond_3

    move/from16 v21, v0

    goto :goto_0

    :cond_3
    move/from16 v21, v2

    goto :goto_0

    :pswitch_3
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextBoolean()Z

    move-result v3

    if-eqz v3, :cond_4

    move v3, v0

    goto/16 :goto_0

    :cond_4
    move v3, v2

    goto/16 :goto_0

    :pswitch_4
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextBoolean()Z

    move-result v7

    goto/16 :goto_0

    :pswitch_5
    invoke-virtual {v1}, Landroid/util/JsonReader;->beginArray()V

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    :goto_3
    invoke-virtual {v1}, Landroid/util/JsonReader;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_5

    invoke-virtual {v1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_5
    invoke-virtual {v1}, Landroid/util/JsonReader;->endArray()V

    move-object v6, v5

    goto/16 :goto_0

    :pswitch_6
    invoke-virtual {v1}, Landroid/util/JsonReader;->beginObject()V

    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    :goto_4
    invoke-virtual {v1}, Landroid/util/JsonReader;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-virtual {v1}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_4

    :cond_6
    invoke-virtual {v1}, Landroid/util/JsonReader;->endObject()V

    move-object v4, v5

    goto/16 :goto_0

    :cond_7
    invoke-virtual {v1}, Landroid/util/JsonReader;->endObject()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_5

    :catch_0
    move/from16 v3, v21

    :catch_1
    const-string v0, "Ad Request json was malformed, parsing ended early."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    :goto_5
    move-object v13, v6

    move v14, v7

    move/from16 v28, v21

    move-object/from16 v29, v24

    move/from16 v31, v25

    const/16 v8, 0x8

    const-wide/16 v9, -0x1

    const/4 v12, -0x1

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-string v0, "com.google.ads.mediation.admob.AdMobAdapter"

    invoke-virtual {v15, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v1

    if-nez v1, :cond_8

    invoke-virtual {v15, v0, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    move-object v11, v4

    goto :goto_6

    :cond_8
    move-object v11, v1

    :goto_6
    new-instance v0, Lc/d/b/a/e/a/ds2;

    move-object v7, v0

    move-object v1, v15

    move v15, v3

    move-object/from16 v21, v1

    invoke-direct/range {v7 .. v31}, Lc/d/b/a/e/a/ds2;-><init>(IJLandroid/os/Bundle;ILjava/util/List;ZIZLjava/lang/String;Lc/d/b/a/e/a/a2;Landroid/location/Location;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/e/a/vr2;ILjava/lang/String;Ljava/util/List;I)V

    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4cd5119d -> :sswitch_6
        -0x3203e9ae -> :sswitch_5
        -0x2bb75c13 -> :sswitch_4
        -0x5f434a1 -> :sswitch_3
        0x1f2e9faa -> :sswitch_2
        0x239f260f -> :sswitch_1
        0x54230b03 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p1

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eq v1, v4, :cond_1

    if-eq v1, v3, :cond_0

    goto/16 :goto_f

    .line 1
    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    goto/16 :goto_e

    .line 2
    :cond_1
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    .line 3
    sget-object v5, Lc/d/b/a/e/a/w2;->w5:Lc/d/b/a/e/a/o2;

    .line 4
    sget-object v6, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v7, v6, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v7, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-nez v5, :cond_2

    goto/16 :goto_e

    :cond_2
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    const-string v7, "Received H5 gmsg: "

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v8

    if-eqz v8, :cond_3

    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    goto :goto_0

    :cond_3
    new-instance v5, Ljava/lang/String;

    invoke-direct {v5, v7}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {v5}, Lb/v/c;->w0(Ljava/lang/String;)V

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    .line 6
    sget-object v5, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v5, v5, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 7
    invoke-static {v1}, Lc/d/b/a/a/v/b/g1;->m(Landroid/net/Uri;)Ljava/util/Map;

    move-result-object v1

    const-string v5, "action"

    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_4

    const-string v1, "H5 gmsg did not contain an action"

    goto/16 :goto_c

    :cond_4
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    const/4 v7, -0x1

    const-string v8, "initialize"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_13

    const-string v8, "dispose_all"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_11

    const-string v8, "obj_id"

    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    :try_start_0
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v8
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v10

    sparse-switch v10, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v2, "create_rewarded_ad"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    const/4 v2, 0x3

    goto :goto_2

    :sswitch_1
    const-string v2, "dispose"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    const/4 v2, 0x6

    goto :goto_2

    :sswitch_2
    const-string v2, "load_interstitial_ad"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    move v2, v4

    goto :goto_2

    :sswitch_3
    const-string v3, "create_interstitial_ad"

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    goto :goto_2

    :sswitch_4
    const-string v2, "load_rewarded_ad"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    const/4 v2, 0x4

    goto :goto_2

    :sswitch_5
    const-string v2, "show_rewarded_ad"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    const/4 v2, 0x5

    goto :goto_2

    :sswitch_6
    const-string v2, "show_interstitial_ad"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    move v2, v3

    goto :goto_2

    :cond_5
    :goto_1
    move v2, v7

    :goto_2
    const-string v3, "nativeObjectCreated"

    const-string v7, "creation"

    const-string v10, "ad_unit"

    const-string v11, "rewarded"

    const-string v12, "Could not show H5 ad, object ID does not exist"

    const-string v13, "interstitial"

    const-string v14, "Could not load H5 ad, object ID does not exist"

    const-string v15, "onNativeAdObjectNotAvailable"

    packed-switch v2, :pswitch_data_0

    const-string v1, "H5 gmsg contained invalid action: "

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_f

    invoke-virtual {v1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto/16 :goto_c

    :pswitch_0
    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/vn0;

    if-nez v1, :cond_6

    const-string v1, "Could not dispose H5 ad, object ID does not exist"

    goto/16 :goto_c

    :cond_6
    invoke-interface {v1}, Lc/d/b/a/e/a/vn0;->b()V

    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0x24

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Disposed H5 ad #"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto/16 :goto_b

    :pswitch_1
    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/vn0;

    if-nez v1, :cond_a

    invoke-static {v12}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    .line 8
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/d/b/a/e/a/xn0;

    invoke-direct {v2, v11}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    goto :goto_3

    .line 9
    :pswitch_2
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/vn0;

    if-nez v2, :cond_b

    invoke-static {v14}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    .line 10
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/d/b/a/e/a/xn0;

    invoke-direct {v2, v11}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    :goto_3
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    .line 11
    iput-object v3, v2, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    .line 12
    iput-object v15, v2, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 13
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    goto/16 :goto_e

    .line 14
    :pswitch_3
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->size()I

    move-result v2

    sget-object v5, Lc/d/b/a/e/a/w2;->x5:Lc/d/b/a/e/a/o2;

    .line 15
    iget-object v6, v6, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 16
    invoke-virtual {v6, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-lt v2, v5, :cond_7

    goto/16 :goto_5

    :cond_7
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-interface {v2, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    goto/16 :goto_7

    :cond_8
    invoke-interface {v1, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_9

    goto/16 :goto_8

    :cond_9
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->b:Lc/d/b/a/e/a/co0;

    invoke-interface {v2}, Lc/d/b/a/e/a/co0;->a()Lc/d/b/a/e/a/su;

    move-result-object v2

    .line 17
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    iput-object v6, v2, Lc/d/b/a/e/a/su;->a:Ljava/lang/Long;

    .line 18
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v1, v2, Lc/d/b/a/e/a/su;->b:Ljava/lang/String;

    .line 19
    invoke-virtual {v2}, Lc/d/b/a/e/a/su;->a()Lc/d/b/a/e/a/tu;

    move-result-object v2

    .line 20
    iget-object v6, v2, Lc/d/b/a/e/a/tu;->a:Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v11

    iget-object v6, v2, Lc/d/b/a/e/a/tu;->c:Lc/d/b/a/e/a/uu;

    .line 21
    iget-object v13, v6, Lc/d/b/a/e/a/uu;->a:Landroid/content/Context;

    .line 22
    iget-object v10, v6, Lc/d/b/a/e/a/uu;->b:Lc/d/b/a/e/a/x8;

    .line 23
    new-instance v14, Lc/d/b/a/e/a/yn0;

    invoke-direct {v14, v10}, Lc/d/b/a/e/a/yn0;-><init>(Lc/d/b/a/e/a/x8;)V

    .line 24
    iget-object v15, v6, Lc/d/b/a/e/a/uu;->g:Lc/d/b/a/e/a/hv;

    iget-object v2, v2, Lc/d/b/a/e/a/tu;->b:Ljava/lang/String;

    .line 25
    new-instance v6, Lc/d/b/a/e/a/ho0;

    move-object v10, v6

    move-object/from16 v16, v2

    invoke-direct/range {v10 .. v16}, Lc/d/b/a/e/a/ho0;-><init>(JLandroid/content/Context;Lc/d/b/a/e/a/yn0;Lc/d/b/a/e/a/ct;Ljava/lang/String;)V

    .line 26
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v2, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    .line 27
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v5, Lc/d/b/a/e/a/xn0;

    invoke-direct {v5, v7}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    .line 28
    iput-object v6, v5, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    .line 29
    iput-object v3, v5, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 30
    invoke-virtual {v2, v5}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    .line 31
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x37

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Created H5 rewarded #"

    goto/16 :goto_a

    :pswitch_4
    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/vn0;

    if-nez v1, :cond_a

    invoke-static {v12}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    .line 32
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/d/b/a/e/a/xn0;

    invoke-direct {v2, v13}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    goto :goto_4

    .line 33
    :cond_a
    invoke-interface {v1}, Lc/d/b/a/e/a/vn0;->a()V

    goto/16 :goto_e

    :pswitch_5
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/vn0;

    if-nez v2, :cond_b

    invoke-static {v14}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    .line 34
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/d/b/a/e/a/xn0;

    invoke-direct {v2, v13}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    :goto_4
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    .line 35
    iput-object v3, v2, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    .line 36
    iput-object v15, v2, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 37
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    goto/16 :goto_e

    .line 38
    :cond_b
    invoke-static {v1}, Lc/d/b/a/e/a/ao0;->D3(Ljava/util/Map;)Lc/d/b/a/e/a/ds2;

    move-result-object v1

    invoke-interface {v2, v1}, Lc/d/b/a/e/a/vn0;->c(Lc/d/b/a/e/a/ds2;)V

    goto/16 :goto_e

    :pswitch_6
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->size()I

    move-result v2

    sget-object v5, Lc/d/b/a/e/a/w2;->x5:Lc/d/b/a/e/a/o2;

    .line 39
    iget-object v6, v6, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 40
    invoke-virtual {v6, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-lt v2, v5, :cond_c

    :goto_5
    const-string v1, "Could not create H5 ad, too many existing objects"

    :goto_6
    invoke-static {v1}, Lb/v/c;->t1(Ljava/lang/String;)V

    goto :goto_9

    :cond_c
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-interface {v2, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    :goto_7
    const-string v1, "Could not create H5 ad, object ID already exists"

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    goto :goto_9

    :cond_d
    invoke-interface {v1, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_e

    :goto_8
    const-string v1, "Could not create H5 ad, missing ad unit id"

    goto :goto_6

    :goto_9
    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    invoke-virtual {v1, v8, v9}, Lc/d/b/a/e/a/yn0;->a(J)V

    goto/16 :goto_e

    :cond_e
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->b:Lc/d/b/a/e/a/co0;

    invoke-interface {v2}, Lc/d/b/a/e/a/co0;->a()Lc/d/b/a/e/a/su;

    move-result-object v2

    .line 41
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    iput-object v6, v2, Lc/d/b/a/e/a/su;->a:Ljava/lang/Long;

    .line 42
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v1, v2, Lc/d/b/a/e/a/su;->b:Ljava/lang/String;

    .line 43
    invoke-virtual {v2}, Lc/d/b/a/e/a/su;->a()Lc/d/b/a/e/a/tu;

    move-result-object v2

    .line 44
    iget-object v6, v2, Lc/d/b/a/e/a/tu;->a:Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v11

    iget-object v6, v2, Lc/d/b/a/e/a/tu;->c:Lc/d/b/a/e/a/uu;

    .line 45
    iget-object v13, v6, Lc/d/b/a/e/a/uu;->a:Landroid/content/Context;

    .line 46
    iget-object v10, v6, Lc/d/b/a/e/a/uu;->b:Lc/d/b/a/e/a/x8;

    .line 47
    new-instance v14, Lc/d/b/a/e/a/yn0;

    invoke-direct {v14, v10}, Lc/d/b/a/e/a/yn0;-><init>(Lc/d/b/a/e/a/x8;)V

    .line 48
    iget-object v15, v6, Lc/d/b/a/e/a/uu;->g:Lc/d/b/a/e/a/hv;

    iget-object v2, v2, Lc/d/b/a/e/a/tu;->b:Ljava/lang/String;

    .line 49
    new-instance v6, Lc/d/b/a/e/a/eo0;

    move-object v10, v6

    move-object/from16 v16, v2

    invoke-direct/range {v10 .. v16}, Lc/d/b/a/e/a/eo0;-><init>(JLandroid/content/Context;Lc/d/b/a/e/a/yn0;Lc/d/b/a/e/a/ct;Ljava/lang/String;)V

    .line 50
    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v2, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    .line 51
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v5, Lc/d/b/a/e/a/xn0;

    invoke-direct {v5, v7}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    .line 52
    iput-object v6, v5, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    .line 53
    iput-object v3, v5, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 54
    invoke-virtual {v2, v5}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    .line 55
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x3b

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Created H5 interstitial #"

    :goto_a
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " with ad unit "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_b
    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    goto :goto_e

    :cond_f
    new-instance v2, Ljava/lang/String;

    invoke-direct {v2, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v1, v2

    goto :goto_c

    :catch_0
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "H5 gmsg did not contain a valid object id: "

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_10

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_c

    :cond_10
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_c
    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    goto :goto_e

    :cond_11
    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_12

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/vn0;

    invoke-interface {v2}, Lc/d/b/a/e/a/vn0;->b()V

    goto :goto_d

    :cond_12
    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    goto :goto_e

    :cond_13
    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->d:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    iget-object v1, v0, Lc/d/b/a/e/a/ao0;->c:Lc/d/b/a/e/a/yn0;

    .line 56
    new-instance v2, Lc/d/b/a/e/a/xn0;

    invoke-direct {v2, v8}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    .line 57
    :goto_e
    invoke-virtual/range {p3 .. p3}, Landroid/os/Parcel;->writeNoException()V

    move v2, v4

    :goto_f
    return v2

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6abfbf2c -> :sswitch_6
        -0x4b7b584e -> :sswitch_5
        -0xf5303e5 -> :sswitch_4
        0x177a28d3 -> :sswitch_3
        0x22e638bd -> :sswitch_2
        0x63a5261f -> :sswitch_1
        0x7db86731 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
