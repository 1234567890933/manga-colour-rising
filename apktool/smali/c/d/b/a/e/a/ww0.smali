.class public final Lc/d/b/a/e/a/ww0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hv0<",
        "Lc/d/b/a/e/a/hb0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/dc0;

.field public final c:Ljava/util/concurrent/Executor;

.field public final d:Lc/d/b/a/e/a/vf1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/dc0;Lc/d/b/a/e/a/vf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ww0;->a:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/ww0;->b:Lc/d/b/a/e/a/dc0;

    iput-object p2, p0, Lc/d/b/a/e/a/ww0;->c:Ljava/util/concurrent/Executor;

    iput-object p4, p0, Lc/d/b/a/e/a/ww0;->d:Lc/d/b/a/e/a/vf1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/ww0;->a:Landroid/content/Context;

    instance-of v0, p1, Landroid/app/Activity;

    if-eqz v0, :cond_0

    invoke-static {p1}, Lc/d/b/a/e/a/q3;->a(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 1
    :try_start_0
    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    const-string p2, "tab_url"

    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 p1, 0x0

    .line 2
    :goto_0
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
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/hb0;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iget-object v1, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    const-string v2, "tab_url"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_0

    .line 2
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    goto :goto_1

    :cond_0
    move-object v1, v0

    :goto_1
    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    new-instance v2, Lc/d/b/a/e/a/uw0;

    invoke-direct {v2, p0, v1, p1, p2}, Lc/d/b/a/e/a/uw0;-><init>(Lc/d/b/a/e/a/ww0;Landroid/net/Uri;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V

    iget-object p1, p0, Lc/d/b/a/e/a/ww0;->c:Ljava/util/concurrent/Executor;

    invoke-static {v0, v2, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
