.class public final Lc/d/b/a/e/a/ro;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Z

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:Z

.field public final j:I

.field public final k:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v0, v1

    :catch_0
    :cond_0
    sget-object p1, Lc/d/b/a/e/a/w2;->A:Lc/d/b/a/e/a/o2;

    const-string v1, "aggressive_media_codec_release"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->a(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/ro;->a:Z

    sget-object p1, Lc/d/b/a/e/a/w2;->g:Lc/d/b/a/e/a/o2;

    const-string v1, "byte_buffer_precache_limit"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/ro;->b:I

    sget-object p1, Lc/d/b/a/e/a/w2;->p:Lc/d/b/a/e/a/o2;

    const-string v1, "exo_cache_buffer_size"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/ro;->c:I

    sget-object p1, Lc/d/b/a/e/a/w2;->c:Lc/d/b/a/e/a/o2;

    const-string v1, "exo_connect_timeout_millis"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/ro;->d:I

    sget-object p1, Lc/d/b/a/e/a/w2;->b:Lc/d/b/a/e/a/o2;

    const-string v1, "exo_player_version"

    if-eqz v0, :cond_1

    :try_start_1
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    .line 1
    :catch_1
    :cond_1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :goto_0
    sget-object p1, Lc/d/b/a/e/a/w2;->d:Lc/d/b/a/e/a/o2;

    const-string v1, "exo_read_timeout_millis"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/ro;->e:I

    sget-object p1, Lc/d/b/a/e/a/w2;->e:Lc/d/b/a/e/a/o2;

    const-string v1, "load_check_interval_bytes"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/ro;->f:I

    sget-object p1, Lc/d/b/a/e/a/w2;->f:Lc/d/b/a/e/a/o2;

    const-string v1, "player_precache_limit"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/ro;->g:I

    sget-object p1, Lc/d/b/a/e/a/w2;->h:Lc/d/b/a/e/a/o2;

    const-string v1, "socket_receive_buffer_size"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/ro;->h:I

    sget-object p1, Lc/d/b/a/e/a/w2;->e2:Lc/d/b/a/e/a/o2;

    const-string v1, "use_cache_data_source"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->a(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/ro;->i:Z

    sget-object p1, Lc/d/b/a/e/a/w2;->j:Lc/d/b/a/e/a/o2;

    const-string v1, "min_retry_count"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/ro;->j:I

    sget-object p1, Lc/d/b/a/e/a/w2;->m:Lc/d/b/a/e/a/o2;

    const-string v1, "treat_load_exception_as_non_fatal"

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/ro;->a(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/ro;->k:Z

    return-void
.end method

.method public static final a(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/o2<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p0, :cond_0

    :try_start_0
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result p2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return p2
.end method

.method public static final b(Lorg/json/JSONObject;Ljava/lang/String;Lc/d/b/a/e/a/o2;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/o2<",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    if-eqz p0, :cond_0

    :try_start_0
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    .line 1
    :catch_0
    :cond_0
    sget-object p0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p0, p0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0
.end method
