.class public final synthetic Lc/d/b/a/e/a/yu0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final b:Lc/d/b/a/e/a/xm0;

.field public final c:Landroid/app/Activity;

.field public final d:Lc/d/b/a/e/a/mk1;

.field public final e:Lc/d/b/a/e/a/uu0;

.field public final f:Ljava/lang/String;

.field public final g:Lc/d/b/a/a/v/b/g0;

.field public final h:Ljava/lang/String;

.field public final i:Landroid/content/res/Resources;

.field public final j:Lc/d/b/a/a/v/a/o;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xm0;Landroid/app/Activity;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/uu0;Ljava/lang/String;Lc/d/b/a/a/v/b/g0;Ljava/lang/String;Landroid/content/res/Resources;Lc/d/b/a/a/v/a/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yu0;->b:Lc/d/b/a/e/a/xm0;

    iput-object p2, p0, Lc/d/b/a/e/a/yu0;->c:Landroid/app/Activity;

    iput-object p3, p0, Lc/d/b/a/e/a/yu0;->d:Lc/d/b/a/e/a/mk1;

    iput-object p4, p0, Lc/d/b/a/e/a/yu0;->e:Lc/d/b/a/e/a/uu0;

    iput-object p5, p0, Lc/d/b/a/e/a/yu0;->f:Ljava/lang/String;

    iput-object p6, p0, Lc/d/b/a/e/a/yu0;->g:Lc/d/b/a/a/v/b/g0;

    iput-object p7, p0, Lc/d/b/a/e/a/yu0;->h:Ljava/lang/String;

    iput-object p8, p0, Lc/d/b/a/e/a/yu0;->i:Landroid/content/res/Resources;

    iput-object p9, p0, Lc/d/b/a/e/a/yu0;->j:Lc/d/b/a/a/v/a/o;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 18

    move-object/from16 v1, p0

    iget-object v9, v1, Lc/d/b/a/e/a/yu0;->b:Lc/d/b/a/e/a/xm0;

    iget-object v10, v1, Lc/d/b/a/e/a/yu0;->c:Landroid/app/Activity;

    iget-object v11, v1, Lc/d/b/a/e/a/yu0;->d:Lc/d/b/a/e/a/mk1;

    iget-object v12, v1, Lc/d/b/a/e/a/yu0;->e:Lc/d/b/a/e/a/uu0;

    iget-object v13, v1, Lc/d/b/a/e/a/yu0;->f:Ljava/lang/String;

    iget-object v0, v1, Lc/d/b/a/e/a/yu0;->g:Lc/d/b/a/a/v/b/g0;

    iget-object v14, v1, Lc/d/b/a/e/a/yu0;->h:Ljava/lang/String;

    iget-object v15, v1, Lc/d/b/a/e/a/yu0;->i:Landroid/content/res/Resources;

    iget-object v8, v1, Lc/d/b/a/e/a/yu0;->j:Lc/d/b/a/a/v/a/o;

    if-eqz v9, :cond_0

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    const-string v2, "dialog_action"

    const-string v3, "confirm"

    invoke-virtual {v7, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v16, "dialog_click"

    move-object v2, v10

    move-object v3, v9

    move-object v4, v11

    move-object v5, v12

    move-object v6, v13

    move-object/from16 v17, v7

    move-object/from16 v7, v16

    move-object v1, v8

    move-object/from16 v8, v17

    invoke-static/range {v2 .. v8}, Lc/d/b/a/e/a/dv0;->F3(Landroid/content/Context;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/uu0;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    move-object v1, v8

    .line 1
    :goto_0
    :try_start_0
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, v10}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-interface {v0, v2, v14, v13}, Lc/d/b/a/a/v/b/g0;->zze(Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v0, :cond_1

    goto :goto_1

    :catch_0
    move-exception v0

    const-string v2, "Failed to schedule offline notification poster."

    invoke-static {v2, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    invoke-virtual {v12, v13}, Lc/d/b/a/e/a/uu0;->c(Ljava/lang/String;)V

    if-eqz v9, :cond_1

    const-string v7, "offline_notification_worker_not_scheduled"

    move-object v2, v10

    move-object v3, v9

    move-object v4, v11

    move-object v5, v12

    move-object v6, v13

    invoke-static/range {v2 .. v7}, Lc/d/b/a/e/a/dv0;->E3(Landroid/content/Context;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/uu0;Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    :cond_1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    iget-object v0, v0, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 5
    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-virtual {v0}, Lc/d/b/a/a/v/b/d;->m()I

    move-result v0

    invoke-direct {v2, v10, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;I)V

    if-nez v15, :cond_2

    const-string v0, "You\'ll get a notification with the link when you\'re back online"

    goto :goto_2

    :cond_2
    const v0, 0x7f1200a2

    invoke-virtual {v15, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    :goto_2
    invoke-virtual {v2, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v3, Lc/d/b/a/e/a/bv0;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/bv0;-><init>(Lc/d/b/a/a/v/a/o;)V

    invoke-virtual {v0, v3}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v2}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    new-instance v2, Ljava/util/Timer;

    invoke-direct {v2}, Ljava/util/Timer;-><init>()V

    new-instance v3, Lc/d/b/a/e/a/cv0;

    invoke-direct {v3, v0, v2, v1}, Lc/d/b/a/e/a/cv0;-><init>(Landroid/app/AlertDialog;Ljava/util/Timer;Lc/d/b/a/a/v/a/o;)V

    const-wide/16 v0, 0xbb8

    invoke-virtual {v2, v3, v0, v1}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    return-void
.end method
