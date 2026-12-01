.class public final synthetic Lc/d/b/a/a/v/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# static fields
.field public static final a:Lc/d/b/a/e/a/is1;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/a/v/f;

    invoke-direct {v0}, Lc/d/b/a/a/v/f;-><init>()V

    sput-object v0, Lc/d/b/a/a/v/f;->a:Lc/d/b/a/e/a/is1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 6

    check-cast p1, Lorg/json/JSONObject;

    const-string v0, "isSuccessful"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string v0, "appSettingsJson"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v1

    check-cast v1, Lc/d/b/a/a/v/b/y0;

    .line 3
    invoke-virtual {v1}, Lc/d/b/a/a/v/b/y0;->a()V

    iget-object v2, v1, Lc/d/b/a/a/v/b/y0;->a:Ljava/lang/Object;

    monitor-enter v2

    .line 4
    :try_start_0
    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 5
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    if-eqz p1, :cond_3

    iget-object v0, v1, Lc/d/b/a/a/v/b/y0;->l:Lc/d/b/a/e/a/wl;

    .line 6
    iget-object v0, v0, Lc/d/b/a/e/a/wl;->e:Ljava/lang/String;

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    new-instance v0, Lc/d/b/a/e/a/wl;

    invoke-direct {v0, p1, v3, v4}, Lc/d/b/a/e/a/wl;-><init>(Ljava/lang/String;J)V

    iput-object v0, v1, Lc/d/b/a/a/v/b/y0;->l:Lc/d/b/a/e/a/wl;

    iget-object v0, v1, Lc/d/b/a/a/v/b/y0;->g:Landroid/content/SharedPreferences$Editor;

    if-eqz v0, :cond_1

    const-string v5, "app_settings_json"

    invoke-interface {v0, v5, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    iget-object p1, v1, Lc/d/b/a/a/v/b/y0;->g:Landroid/content/SharedPreferences$Editor;

    const-string v0, "app_settings_last_update_ms"

    invoke-interface {p1, v0, v3, v4}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    iget-object p1, v1, Lc/d/b/a/a/v/b/y0;->g:Landroid/content/SharedPreferences$Editor;

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_1
    invoke-virtual {v1}, Lc/d/b/a/a/v/b/y0;->b()V

    iget-object p1, v1, Lc/d/b/a/a/v/b/y0;->c:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    goto :goto_0

    :cond_2
    :goto_1
    monitor-exit v2

    goto :goto_3

    :cond_3
    :goto_2
    iget-object p1, v1, Lc/d/b/a/a/v/b/y0;->l:Lc/d/b/a/e/a/wl;

    .line 8
    iput-wide v3, p1, Lc/d/b/a/e/a/wl;->f:J

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 9
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_4
    :goto_3
    const/4 p1, 0x0

    .line 10
    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
