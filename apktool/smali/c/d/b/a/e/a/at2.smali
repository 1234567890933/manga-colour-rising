.class public final Lc/d/b/a/e/a/at2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/cs2;

.field public final b:Lc/d/b/a/e/a/bs2;

.field public final c:Lc/d/b/a/e/a/c7;

.field public final d:Lc/d/b/a/e/a/lg;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cs2;Lc/d/b/a/e/a/bs2;Lc/d/b/a/e/a/q1;Lc/d/b/a/e/a/c7;Lc/d/b/a/e/a/jj;Lc/d/b/a/e/a/lg;Lc/d/b/a/e/a/d7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/at2;->a:Lc/d/b/a/e/a/cs2;

    iput-object p2, p0, Lc/d/b/a/e/a/at2;->b:Lc/d/b/a/e/a/bs2;

    iput-object p4, p0, Lc/d/b/a/e/a/at2;->c:Lc/d/b/a/e/a/c7;

    iput-object p6, p0, Lc/d/b/a/e/a/at2;->d:Lc/d/b/a/e/a/lg;

    return-void
.end method

.method public static b(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "action"

    const-string v2, "no_ads_fallback"

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "flow"

    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1
    sget-object p1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, p1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/ct2;->g:Lc/d/b/a/e/a/tm;

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    .line 4
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lc/d/b/a/e/a/gm;

    invoke-direct {v1}, Lc/d/b/a/e/a/gm;-><init>()V

    const-string v2, "gmob-apps"

    invoke-static {p0, p1, v2, v0, v1}, Lc/d/b/a/e/a/im;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Lc/d/b/a/e/a/hm;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lc/d/b/a/e/a/xc;)Lc/d/b/a/e/a/bg;
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/us2;

    invoke-direct {v0, p1, p2}, Lc/d/b/a/e/a/us2;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/xc;)V

    const/4 p2, 0x0

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/bt2;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/bg;

    return-object p1
.end method
