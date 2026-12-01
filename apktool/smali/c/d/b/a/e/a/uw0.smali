.class public final synthetic Lc/d/b/a/e/a/uw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ww0;

.field public final b:Landroid/net/Uri;

.field public final c:Lc/d/b/a/e/a/hg1;

.field public final d:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ww0;Landroid/net/Uri;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/uw0;->a:Lc/d/b/a/e/a/ww0;

    iput-object p2, p0, Lc/d/b/a/e/a/uw0;->b:Landroid/net/Uri;

    iput-object p3, p0, Lc/d/b/a/e/a/uw0;->c:Lc/d/b/a/e/a/hg1;

    iput-object p4, p0, Lc/d/b/a/e/a/uw0;->d:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 17

    move-object/from16 v1, p0

    iget-object v0, v1, Lc/d/b/a/e/a/uw0;->a:Lc/d/b/a/e/a/ww0;

    iget-object v2, v1, Lc/d/b/a/e/a/uw0;->b:Landroid/net/Uri;

    iget-object v3, v1, Lc/d/b/a/e/a/uw0;->c:Lc/d/b/a/e/a/hg1;

    iget-object v4, v1, Lc/d/b/a/e/a/uw0;->d:Lc/d/b/a/e/a/wf1;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    :try_start_0
    new-instance v5, Landroid/content/Intent;

    const-string v6, "android.intent.action.VIEW"

    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/4 v6, 0x1

    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    const-string v8, "android.support.customtabs.extra.SESSION"

    const/4 v9, 0x0

    .line 3
    invoke-virtual {v7, v8, v9}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 4
    invoke-virtual {v5, v7}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    const-string v7, "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS"

    .line 5
    invoke-virtual {v5, v7, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 6
    invoke-virtual {v5, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    new-instance v11, Lc/d/b/a/a/v/a/f;

    invoke-direct {v11, v5, v9}, Lc/d/b/a/a/v/a/f;-><init>(Landroid/content/Intent;Lc/d/b/a/a/v/a/w;)V

    new-instance v2, Lc/d/b/a/e/a/dn;

    invoke-direct {v2}, Lc/d/b/a/e/a/dn;-><init>()V

    iget-object v5, v0, Lc/d/b/a/e/a/ww0;->b:Lc/d/b/a/e/a/dc0;

    new-instance v6, Lc/d/b/a/e/a/m10;

    invoke-direct {v6, v3, v4, v9}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v3, Lc/d/b/a/e/a/lb0;

    new-instance v4, Lc/d/b/a/e/a/vw0;

    invoke-direct {v4, v2}, Lc/d/b/a/e/a/vw0;-><init>(Lc/d/b/a/e/a/dn;)V

    invoke-direct {v3, v4, v9}, Lc/d/b/a/e/a/lb0;-><init>(Lc/d/b/a/e/a/lc0;Lc/d/b/a/e/a/ir;)V

    invoke-virtual {v5, v6, v3}, Lc/d/b/a/e/a/dc0;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/lb0;)Lc/d/b/a/e/a/ib0;

    move-result-object v3

    new-instance v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    invoke-virtual {v3}, Lc/d/b/a/e/a/ib0;->i()Lc/d/b/a/e/a/v60;

    move-result-object v13

    new-instance v15, Lc/d/b/a/e/a/tm;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v5, v15

    invoke-direct/range {v5 .. v10}, Lc/d/b/a/e/a/tm;-><init>(IIZZZ)V

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object v10, v4

    invoke-direct/range {v10 .. v16}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;-><init>(Lc/d/b/a/a/v/a/f;Lc/d/b/a/e/a/tr2;Lc/d/b/a/a/v/a/r;Lc/d/b/a/a/v/a/y;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/ir;)V

    invoke-virtual {v2, v4}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    iget-object v0, v0, Lc/d/b/a/e/a/ww0;->d:Lc/d/b/a/e/a/vf1;

    const/4 v2, 0x2

    const/4 v4, 0x3

    .line 7
    invoke-virtual {v0, v2, v4}, Lc/d/b/a/e/a/vf1;->b(II)V

    .line 8
    invoke-virtual {v3}, Lc/d/b/a/e/a/ib0;->h()Lc/d/b/a/e/a/hb0;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    const-string v2, "Error in CustomTabsAdRenderer"

    invoke-static {v2, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method
