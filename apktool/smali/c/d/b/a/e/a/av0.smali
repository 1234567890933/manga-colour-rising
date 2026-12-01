.class public final synthetic Lc/d/b/a/e/a/av0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field public final b:Lc/d/b/a/e/a/uu0;

.field public final c:Ljava/lang/String;

.field public final d:Lc/d/b/a/e/a/xm0;

.field public final e:Landroid/app/Activity;

.field public final f:Lc/d/b/a/e/a/mk1;

.field public final g:Lc/d/b/a/a/v/a/o;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uu0;Ljava/lang/String;Lc/d/b/a/e/a/xm0;Landroid/app/Activity;Lc/d/b/a/e/a/mk1;Lc/d/b/a/a/v/a/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/av0;->b:Lc/d/b/a/e/a/uu0;

    iput-object p2, p0, Lc/d/b/a/e/a/av0;->c:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/av0;->d:Lc/d/b/a/e/a/xm0;

    iput-object p4, p0, Lc/d/b/a/e/a/av0;->e:Landroid/app/Activity;

    iput-object p5, p0, Lc/d/b/a/e/a/av0;->f:Lc/d/b/a/e/a/mk1;

    iput-object p6, p0, Lc/d/b/a/e/a/av0;->g:Lc/d/b/a/a/v/a/o;

    return-void
.end method


# virtual methods
.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 8

    iget-object v3, p0, Lc/d/b/a/e/a/av0;->b:Lc/d/b/a/e/a/uu0;

    iget-object v4, p0, Lc/d/b/a/e/a/av0;->c:Ljava/lang/String;

    iget-object v1, p0, Lc/d/b/a/e/a/av0;->d:Lc/d/b/a/e/a/xm0;

    iget-object v0, p0, Lc/d/b/a/e/a/av0;->e:Landroid/app/Activity;

    iget-object v2, p0, Lc/d/b/a/e/a/av0;->f:Lc/d/b/a/e/a/mk1;

    iget-object p1, p0, Lc/d/b/a/e/a/av0;->g:Lc/d/b/a/a/v/a/o;

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/uu0;->c(Ljava/lang/String;)V

    if-eqz v1, :cond_0

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    const-string v5, "dialog_action"

    const-string v7, "dismiss"

    invoke-virtual {v6, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "dialog_click"

    invoke-static/range {v0 .. v6}, Lc/d/b/a/e/a/dv0;->F3(Landroid/content/Context;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/uu0;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lc/d/b/a/a/v/a/o;->a()V

    :cond_1
    return-void
.end method
