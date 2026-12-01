.class public final Lc/d/b/a/e/a/bt0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gj1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/gj1<",
        "Lc/d/b/a/e/a/zs0;",
        "Lc/d/b/a/e/a/at0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/ji;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/bt0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/bt0;->b:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/bt0;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v1, p0

    const-string v0, "Received error HTTP response code: "

    const-string v2, "doritos_v2"

    const-string v3, "doritos"

    move-object/from16 v4, p1

    check-cast v4, Lc/d/b/a/e/a/zs0;

    .line 1
    iget-object v5, v4, Lc/d/b/a/e/a/zs0;->b:Lc/d/b/a/e/a/ai;

    .line 2
    iget-object v6, v5, Lc/d/b/a/e/a/ai;->f:Ljava/lang/String;

    .line 3
    iget-object v4, v4, Lc/d/b/a/e/a/zs0;->a:Lorg/json/JSONObject;

    .line 4
    iget-object v7, v1, Lc/d/b/a/e/a/bt0;->c:Ljava/lang/String;

    :try_start_0
    const-string v8, "http_timeout_millis"

    const v9, 0xea60

    invoke-virtual {v4, v8, v9}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v8

    .line 5
    iget v9, v5, Lc/d/b/a/e/a/ai;->g:I

    const/4 v10, -0x2

    const/4 v15, 0x1

    if-ne v9, v10, :cond_13

    .line 6
    new-instance v9, Lc/d/b/a/e/a/at0;

    invoke-direct {v9}, Lc/d/b/a/e/a/at0;-><init>()V

    const-string v10, "SDK version: "

    iget-object v11, v1, Lc/d/b/a/e/a/bt0;->b:Ljava/lang/String;

    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v12

    if-eqz v12, :cond_0

    invoke-virtual {v10, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    goto :goto_0

    :cond_0
    new-instance v11, Ljava/lang/String;

    invoke-direct {v11, v10}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v10, v11

    :goto_0
    invoke-static {v10}, Lb/v/c;->s1(Ljava/lang/String;)V

    const-string v10, "AdRequestServiceImpl: Sending request: "

    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v12

    if-eqz v12, :cond_1

    invoke-virtual {v10, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    goto :goto_1

    :cond_1
    new-instance v11, Ljava/lang/String;

    invoke-direct {v11, v10}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v10, v11

    :goto_1
    invoke-static {v10}, Lb/v/c;->h1(Ljava/lang/String;)V

    new-instance v10, Ljava/net/URL;

    invoke-direct {v10, v6}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 7
    sget-object v11, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v11, v11, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 8
    invoke-interface {v11}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v17

    const/4 v14, 0x0

    move/from16 v19, v14

    :goto_2
    invoke-virtual {v10}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v10

    move-object v13, v10

    check-cast v13, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_7

    .line 9
    :try_start_1
    sget-object v10, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v10, v10, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 10
    iget-object v11, v1, Lc/d/b/a/e/a/bt0;->a:Landroid/content/Context;

    iget-object v12, v1, Lc/d/b/a/e/a/bt0;->b:Ljava/lang/String;
    :try_end_1
    .catch Lc/d/b/a/e/a/wp0; {:try_start_1 .. :try_end_1} :catch_6
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    const/16 v16, 0x0

    const/16 v20, 0x0

    move-object/from16 p1, v13

    move/from16 v13, v16

    move-object/from16 v14, p1

    move/from16 v15, v20

    move/from16 v16, v8

    :try_start_2
    invoke-virtual/range {v10 .. v16}, Lc/d/b/a/a/v/b/g1;->A(Landroid/content/Context;Ljava/lang/String;ZLjava/net/HttpURLConnection;ZI)V

    .line 11
    iget-boolean v10, v5, Lc/d/b/a/e/a/ai;->e:Z

    if-eqz v10, :cond_2

    .line 12
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_2

    const-string v10, "Cookie"
    :try_end_2
    .catch Lc/d/b/a/e/a/wp0; {:try_start_2 .. :try_end_2} :catch_5
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    move-object/from16 v11, p1

    :try_start_3
    invoke-virtual {v11, v10, v7}, Ljava/net/HttpURLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    :cond_2
    move-object/from16 v11, p1

    .line 13
    :goto_3
    iget-boolean v10, v5, Lc/d/b/a/e/a/ai;->d:Z
    :try_end_3
    .catch Lc/d/b/a/e/a/wp0; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    const-string v12, ""

    if-eqz v10, :cond_5

    :try_start_4
    const-string v10, "pii"

    .line 14
    invoke-virtual {v4, v10}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v10

    if-eqz v10, :cond_4

    invoke-virtual {v10, v3, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_3

    const-string v13, "x-afma-drt-cookie"

    invoke-virtual {v10, v3, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v11, v13, v14}, Ljava/net/HttpURLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    invoke-virtual {v10, v2, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_5

    const-string v13, "x-afma-drt-v2-cookie"

    invoke-virtual {v10, v2, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v11, v13, v10}, Ljava/net/HttpURLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_4

    :cond_4
    const-string v10, "DSID signal does not exist."

    invoke-static {v10}, Lb/v/c;->w0(Ljava/lang/String;)V

    .line 15
    :cond_5
    :goto_4
    iget-object v10, v5, Lc/d/b/a/e/a/ai;->c:Ljava/lang/String;

    .line 16
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v10

    const/4 v13, 0x0

    if-nez v10, :cond_7

    const/4 v10, 0x1

    invoke-virtual {v11, v10}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    .line 17
    iget-object v14, v5, Lc/d/b/a/e/a/ai;->c:Ljava/lang/String;

    .line 18
    invoke-virtual {v14}, Ljava/lang/String;->getBytes()[B

    move-result-object v14

    array-length v15, v14

    invoke-virtual {v11, v15}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V
    :try_end_4
    .catch Lc/d/b/a/e/a/wp0; {:try_start_4 .. :try_end_4} :catch_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    :try_start_5
    new-instance v15, Ljava/io/BufferedOutputStream;

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v10

    invoke-direct {v15, v10}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-virtual {v15, v14}, Ljava/io/BufferedOutputStream;->write([B)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 19
    :try_start_7
    invoke-interface {v15}, Ljava/io/Closeable;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Lc/d/b/a/e/a/wp0; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    goto :goto_6

    :catchall_0
    move-exception v0

    move-object v13, v15

    goto :goto_5

    :catchall_1
    move-exception v0

    :goto_5
    if-eqz v13, :cond_6

    :try_start_8
    invoke-interface {v13}, Ljava/io/Closeable;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0
    .catch Lc/d/b/a/e/a/wp0; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 20
    :catch_0
    :cond_6
    :try_start_9
    throw v0

    :cond_7
    move-object v14, v13

    :catch_1
    :goto_6
    new-instance v10, Lc/d/b/a/e/a/pm;

    invoke-direct {v10, v13}, Lc/d/b/a/e/a/pm;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v11, v14}, Lc/d/b/a/e/a/pm;->a(Ljava/net/HttpURLConnection;[B)V

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v14

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getHeaderFields()Ljava/util/Map;

    move-result-object v15

    invoke-interface {v15}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v15

    invoke-interface {v15}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_7
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_9

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/util/Map$Entry;

    invoke-interface/range {v16 .. v16}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v13, v20

    check-cast v13, Ljava/lang/String;

    invoke-interface/range {v16 .. v16}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v1, v16

    check-cast v1, Ljava/util/List;

    invoke-virtual {v6, v13}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_8

    invoke-virtual {v6, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/List;

    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    const/4 v13, 0x0

    move-object/from16 v1, p0

    goto :goto_7

    :cond_8
    move-object/from16 v16, v2

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v6, v13, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v1, p0

    move-object/from16 v2, v16

    const/4 v13, 0x0

    goto :goto_7

    :cond_9
    move-object/from16 v16, v2

    invoke-virtual {v10, v11, v14}, Lc/d/b/a/e/a/pm;->b(Ljava/net/HttpURLConnection;I)V

    iput v14, v9, Lc/d/b/a/e/a/at0;->a:I

    iput-object v6, v9, Lc/d/b/a/e/a/at0;->b:Ljava/util/Map;

    iput-object v12, v9, Lc/d/b/a/e/a/at0;->c:Ljava/lang/String;
    :try_end_9
    .catch Lc/d/b/a/e/a/wp0; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    const/16 v1, 0xc8

    const/16 v2, 0x12c

    if-lt v14, v1, :cond_e

    if-ge v14, v2, :cond_e

    :try_start_a
    new-instance v1, Ljava/io/InputStreamReader;

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 21
    :try_start_b
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v2, 0x2000

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v2, 0x800

    new-array v2, v2, [C

    :goto_8
    invoke-virtual {v1, v2}, Ljava/io/InputStreamReader;->read([C)I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_a

    const/4 v12, 0x0

    invoke-virtual {v0, v2, v12, v3}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    goto :goto_8

    :cond_a
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 23
    :try_start_c
    invoke-virtual {v1}, Ljava/io/InputStreamReader;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_2
    .catch Lc/d/b/a/e/a/wp0; {:try_start_c .. :try_end_c} :catch_4
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 24
    :catch_2
    :try_start_d
    invoke-virtual {v10, v0}, Lc/d/b/a/e/a/pm;->c(Ljava/lang/String;)V

    iput-object v0, v9, Lc/d/b/a/e/a/at0;->c:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_c

    sget-object v0, Lc/d/b/a/e/a/w2;->c3:Lc/d/b/a/e/a/o2;

    .line 25
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 26
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_b

    goto :goto_9

    :cond_b
    new-instance v0, Lc/d/b/a/e/a/wp0;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/wp0;-><init>(I)V

    throw v0

    .line 27
    :cond_c
    :goto_9
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 28
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    sub-long v0, v0, v17

    iput-wide v0, v9, Lc/d/b/a/e/a/at0;->d:J
    :try_end_d
    .catch Lc/d/b/a/e/a/wp0; {:try_start_d .. :try_end_d} :catch_4
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    goto/16 :goto_c

    :catchall_2
    move-exception v0

    move-object v13, v1

    goto :goto_a

    :catchall_3
    move-exception v0

    const/4 v13, 0x0

    :goto_a
    if-eqz v13, :cond_d

    .line 29
    :try_start_e
    invoke-interface {v13}, Ljava/io/Closeable;->close()V
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_3
    .catch Lc/d/b/a/e/a/wp0; {:try_start_e .. :try_end_e} :catch_4
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 30
    :catch_3
    :cond_d
    :try_start_f
    throw v0

    :cond_e
    const/4 v12, 0x0

    if-lt v14, v2, :cond_11

    const/16 v1, 0x190

    if-ge v14, v1, :cond_11

    const-string v1, "Location"

    invoke-virtual {v11, v1}, Ljava/net/HttpURLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_10

    new-instance v10, Ljava/net/URL;

    invoke-direct {v10, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x1

    add-int/lit8 v2, v19, 0x1

    sget-object v1, Lc/d/b/a/e/a/w2;->N2:Lc/d/b/a/e/a/o2;

    .line 31
    sget-object v13, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v13, v13, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 32
    invoke-virtual {v13, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1
    :try_end_f
    .catch Lc/d/b/a/e/a/wp0; {:try_start_f .. :try_end_f} :catch_4
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    if-gt v2, v1, :cond_f

    :try_start_10
    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_7

    move-object/from16 v1, p0

    move/from16 v19, v2

    move v14, v12

    move-object/from16 v2, v16

    const/4 v15, 0x1

    goto/16 :goto_2

    :cond_f
    :try_start_11
    const-string v0, "Too many redirects."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance v0, Lc/d/b/a/e/a/wp0;

    const-string v1, "Too many redirects"

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, Lc/d/b/a/e/a/wp0;-><init>(ILjava/lang/String;)V

    throw v0

    :cond_10
    const-string v0, "No location header to follow redirect."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance v0, Lc/d/b/a/e/a/wp0;

    const-string v1, "No location header to follow redirect"

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, Lc/d/b/a/e/a/wp0;-><init>(ILjava/lang/String;)V

    throw v0

    :cond_11
    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0x2e

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance v1, Lc/d/b/a/e/a/wp0;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x1

    invoke-direct {v1, v2, v0}, Lc/d/b/a/e/a/wp0;-><init>(ILjava/lang/String;)V

    throw v1
    :try_end_11
    .catch Lc/d/b/a/e/a/wp0; {:try_start_11 .. :try_end_11} :catch_4
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    :catch_4
    move-exception v0

    goto :goto_b

    :catchall_4
    move-exception v0

    move-object/from16 v11, p1

    goto :goto_d

    :catch_5
    move-exception v0

    move-object/from16 v11, p1

    goto :goto_b

    :catchall_5
    move-exception v0

    move-object v11, v13

    goto :goto_d

    :catch_6
    move-exception v0

    move-object v11, v13

    :goto_b
    :try_start_12
    sget-object v1, Lc/d/b/a/e/a/w2;->N4:Lc/d/b/a/e/a/o2;

    .line 33
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 34
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_12

    .line 35
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 36
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    sub-long v0, v0, v17

    iput-wide v0, v9, Lc/d/b/a/e/a/at0;->d:J
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_6

    :goto_c
    :try_start_13
    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_13
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_7

    return-object v9

    :cond_12
    :try_start_14
    throw v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    :catchall_6
    move-exception v0

    :goto_d
    :try_start_15
    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V

    throw v0

    :cond_13
    move v0, v15

    if-ne v9, v0, :cond_15

    .line 37
    iget-object v0, v5, Lc/d/b/a/e/a/ai;->a:Ljava/util/List;

    if-eqz v0, :cond_14

    const-string v1, ", "

    .line 38
    invoke-static {v1, v0}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->n1(Ljava/lang/String;)V

    :cond_14
    new-instance v0, Lc/d/b/a/e/a/wp0;

    const/4 v1, 0x2

    const-string v2, "Error building request URL."

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/wp0;-><init>(ILjava/lang/String;)V

    throw v0

    :cond_15
    new-instance v0, Lc/d/b/a/e/a/wp0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/wp0;-><init>(I)V

    throw v0
    :try_end_15
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_7

    :catch_7
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Error while connecting to ad server: "

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_16

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_e

    :cond_16
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_e
    invoke-static {v1}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance v2, Lc/d/b/a/e/a/wp0;

    invoke-direct {v2, v1, v0}, Lc/d/b/a/e/a/wp0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method
