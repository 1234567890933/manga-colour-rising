.class public final Lc/d/b/a/e/a/al;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# instance fields
.field public final a:Ljava/lang/String;

.field public final synthetic b:Lc/d/b/a/e/a/cl;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cl;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/al;->b:Lc/d/b/a/e/a/cl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/al;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/al;->b:Lc/d/b/a/e/a/cl;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/al;->b:Lc/d/b/a/e/a/cl;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/cl;->b:Ljava/util/List;

    .line 2
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/bl;

    iget-object v3, p0, Lc/d/b/a/e/a/al;->a:Ljava/lang/String;

    invoke-interface {v2, p1, v3, p2}, Lc/d/b/a/e/a/bl;->a(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
