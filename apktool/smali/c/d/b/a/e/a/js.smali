.class public final Lc/d/b/a/e/a/js;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x11
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<WebViewT::",
        "Lc/d/b/a/e/a/ks;",
        ":",
        "Lc/d/b/a/e/a/ps;",
        ":",
        "Lc/d/b/a/e/a/rs;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/gs;

.field public final b:Lc/d/b/a/e/a/ks;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TWebViewT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ks;Lc/d/b/a/e/a/gs;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TWebViewT;",
            "Lc/d/b/a/e/a/gs;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/js;->a:Lc/d/b/a/e/a/gs;

    iput-object p1, p0, Lc/d/b/a/e/a/js;->b:Lc/d/b/a/e/a/ks;

    return-void
.end method


# virtual methods
.method public getClickSignals(Ljava/lang/String;)Ljava/lang/String;
    .locals 4
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, ""

    if-eqz v0, :cond_0

    const-string p1, "Click string is empty, not proceeding."

    :goto_0
    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    return-object v1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/js;->b:Lc/d/b/a/e/a/ks;

    invoke-interface {v0}, Lc/d/b/a/e/a/ps;->D()Lc/d/b/a/e/a/ga2;

    move-result-object v0

    if-nez v0, :cond_1

    const-string p1, "Signal utils is empty, ignoring."

    goto :goto_0

    .line 1
    :cond_1
    iget-object v0, v0, Lc/d/b/a/e/a/ga2;->b:Lc/d/b/a/e/a/b82;

    if-nez v0, :cond_2

    const-string p1, "Signals object is empty, ignoring."

    goto :goto_0

    .line 2
    :cond_2
    iget-object v2, p0, Lc/d/b/a/e/a/js;->b:Lc/d/b/a/e/a/ks;

    invoke-interface {v2}, Lc/d/b/a/e/a/ks;->getContext()Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_3

    const-string p1, "Context is null, ignoring."

    goto :goto_0

    :cond_3
    iget-object v1, p0, Lc/d/b/a/e/a/js;->b:Lc/d/b/a/e/a/ks;

    invoke-interface {v1}, Lc/d/b/a/e/a/ks;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/js;->b:Lc/d/b/a/e/a/ks;

    invoke-interface {v2}, Lc/d/b/a/e/a/ks;->h()Landroid/app/Activity;

    move-result-object v3

    check-cast v2, Landroid/view/View;

    invoke-interface {v0, v1, p1, v2, v3}, Lc/d/b/a/e/a/b82;->b(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public notify(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "URL is empty, ignoring message"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v1, Lc/d/b/a/e/a/hs;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/a/hs;-><init>(Lc/d/b/a/e/a/js;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
